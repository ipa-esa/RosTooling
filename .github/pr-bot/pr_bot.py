#!/usr/bin/env python3
"""PR bot: describes and reviews a pull request. It never pushes, approves or merges.

Runs from the BASE branch (pull_request_target) and never checks out or executes
PR code. The model has no tools; its output is validated before anything is
written. Everything from the PR, the diff and the linked issues is untrusted.

Two modes:
  review     PR from a feature branch: model-written summary + review notes,
             status:in-review on the linked issues.
  promotion  PR from the integration branch (devel) into the default branch:
             no model call; lists the merged PRs and the `Fixes #N` lines so the
             issues close when the promotion is merged.

Env: GH_TOKEN, GITHUB_REPOSITORY, GITHUB_EVENT_PATH, PR_NUMBER (manual runs),
     FHGENIE_API_TOKEN, FHGENIE_BASE_URL, FHGENIE_MODEL, FHGENIE_PR_REASONING (default max),
     FHGENIE_PR_TIMEOUT (seconds per attempt, default 300).
Flags: --dry-run, --model-response FILE, --pr N
"""
import argparse
import json
import os
import re
import subprocess
import sys
from pathlib import Path

HERE = Path(__file__).resolve().parent
sys.path.insert(0, str(HERE.parent / "triage"))
import triage as T  # noqa: E402  shared sanitising, model call, gh helper

BEGIN = "<!-- pr-bot:v1:begin -->"
END = "<!-- pr-bot:v1:end -->"
MARKER = "<!-- pr-bot:comment:v1 -->"
IN_REVIEW = "status:in-review"
DROP_ON_REVIEW = ("status:triaged", "status:reproduced")
MATCHES = ("yes", "partly", "no", "no_linked_issue")
MAX_DIFF = 60000
MAX_PATCH = 4000
SKIP_NAMES = ("package-lock.json", "yarn.lock", "pnpm-lock.yaml", "gradle.lockfile")
SKIP_DIRS = ("/generated/", "/xtend-gen/", "/src-gen/", "/node_modules/", "/out/")
SKIP_EXT = (".jar", ".png", ".jpg", ".gif", ".ico", ".svg", ".lock", ".min.js", ".zip", ".vsix")
CLOSE_RE = re.compile(r"(?i)\b(?:close[sd]?|fix(?:e[sd])?|resolve[sd]?)\b:?\s+((?:[\w.-]+/[\w.-]+)?)#(\d+)")
TRIAGE_RE = re.compile(r"<!-- triage:v1\s*(\{.*?\})\s*-->", re.S)


# ---------------------------------------------------------------- pure helpers
def strip_managed(body):
    return re.sub(re.escape(BEGIN) + r".*?" + re.escape(END), "", body or "", flags=re.S)


def replace_block(body, block):
    new = f"{BEGIN}\n{block}\n{END}"
    body = body or ""
    if BEGIN in body and END in body.split(BEGIN, 1)[1]:
        return re.sub(re.escape(BEGIN) + r".*?" + re.escape(END), lambda _m: new, body, count=1, flags=re.S)
    return (body.rstrip() + "\n\n" if body.strip() else "") + new + "\n"


def closing_refs(text, repo, limit=5):
    """Issue numbers closed by `Fixes #N` style keywords. Same repository only."""
    out = []
    for slug, num in CLOSE_RE.findall(strip_managed(text)):
        if slug and slug.lower() != repo.lower():
            continue
        if int(num) not in out:
            out.append(int(num))
    return out[:limit]


def should_review(pr, repo):
    if pr.get("state") != "open":
        return False, "PR is not open"
    if (pr.get("head", {}).get("repo") or {}).get("full_name") != repo:
        return False, "fork PR (head repository differs)"
    if pr.get("draft"):
        return False, "draft PR"
    if (pr.get("user") or {}).get("type") == "Bot":
        return False, "PR author is a bot"
    return True, "ok"


def mode_for(pr, default_branch, integration):
    if pr["base"]["ref"] == default_branch and pr["head"]["ref"] == integration:
        return "promotion"
    return "review"


def flagged(files, patterns):
    hits = []
    for f in files:
        n = f["filename"]
        for p in patterns:
            if (p.endswith("/") and n.startswith(p)) or (not p.endswith("/") and (n == p or os.path.basename(n) == p)):
                hits.append(n)
                break
    return hits


def touches_tests(files, markers):
    return any(m in "/" + f["filename"] for f in files for m in markers)


def build_diff(files, cap=MAX_DIFF, per_file=MAX_PATCH):
    out, used, omitted = [], 0, 0
    for f in files:
        name = f["filename"]
        head = f"### {name} ({f.get('status')}, +{f.get('additions', 0)}/-{f.get('deletions', 0)})"
        patch = f.get("patch")
        if name.endswith(SKIP_EXT) or os.path.basename(name) in SKIP_NAMES or any(d in "/" + name for d in SKIP_DIRS) or not patch:
            out.append(head + " [content omitted]")
            omitted += 1
            continue
        chunk = head + "\n" + patch[:per_file] + ("\n[truncated]" if len(patch) > per_file else "")
        if used + len(chunk) > cap:
            out.append(head + " [omitted: diff size limit]")
            omitted += 1
            continue
        used += len(chunk)
        out.append(chunk)
    return "\n".join(out), omitted


def triage_hints(comments, areas):
    """Validated machine block from the Actions bot's triage comment, never from a user."""
    c = T.find_bot_comment(comments)
    m = TRIAGE_RE.search((c or {}).get("body") or "")
    if not m:
        return None
    try:
        r = T.validate(json.loads(m.group(1)), areas)
    except (ValueError, TypeError):
        return None
    return {k: r[k] for k in ("type", "area", "severity", "repo_fit", "repro_hints", "missing_info", "suspected_files")}


def build_user_message(pr, files_text, issues, n_files, omitted):
    parts = [f"Title: {T.strip_hidden(pr.get('title'))[:300]}",
             f"Author: {(pr.get('user') or {}).get('login', '')}",
             f"Base: {pr['base']['ref']}  Head: {pr['head']['ref']}",
             "Description:", T.strip_hidden(strip_managed(pr.get("body")))[:4000]]
    if not issues:
        parts.append("Linked issues: none")
    for i in issues:
        parts += [f"--- linked issue #{i['number']} ---", f"Title: {T.strip_hidden(i['title'])[:300]}",
                  T.strip_hidden(i["body"])[:3000],
                  "Validated triage hints: " + (json.dumps(i["hints"]) if i["hints"] else "none")]
    parts += [f"--- changed files: {n_files} ({omitted} with content omitted) ---", files_text]
    return "<<<UNTRUSTED_PR\n" + "\n".join(parts).replace("UNTRUSTED_PR", "UNTRUSTED") + "\nUNTRUSTED_PR>>>"


def validate(obj):
    if not isinstance(obj, dict) or "summary" not in obj:
        raise ValueError("no summary in model output")
    match = obj.get("matches_issue", "no_linked_issue")
    if match not in MATCHES:
        raise ValueError(f"bad matches_issue: {match!r}")
    return {
        "summary": T.clean(obj.get("summary"), 500),
        "changes": T._str_list(obj.get("changes"), 8, 200),
        "matches_issue": match,
        "matches_issue_reason": T.clean(obj.get("matches_issue_reason"), 250),
        "risks": T._str_list(obj.get("risks")),
        "missing_tests": T._str_list(obj.get("missing_tests"), 5),
        "breaking_change": obj.get("breaking_change") is True,
    }


def extract(raw):
    dec = json.JSONDecoder()
    for i, ch in enumerate(raw or ""):
        if ch == "{":
            try:
                obj, _ = dec.raw_decode(raw[i:])
            except ValueError:
                continue
            if isinstance(obj, dict) and "summary" in obj:
                return obj
    raise ValueError("no JSON object with a 'summary' key in model output")


def facts_lines(pr, default_branch, integration, files, cfg, omitted, truncated_list):
    lines = []
    tests = touches_tests(files, cfg["test_markers"])
    lines.append(f"- Tests touched: {'yes' if tests else '**no**'}")
    hits = flagged(files, cfg["sensitive_paths"])
    if hits:
        shown = ", ".join(f"`{T.clean(h, 100)}`" for h in hits[:10]) + (f" and {len(hits) - 10} more" if len(hits) > 10 else "")
        lines.append(f"- ⚠ Build, pipeline or agent files changed: {shown}")
    if pr["base"]["ref"] == default_branch and pr["head"]["ref"] != integration:
        lines.append(f"- ⚠ Branch policy: changes reach `{default_branch}` through `{integration}`; "
                     f"this PR comes from `{T.clean(pr['head']['ref'], 80)}`.")
    if omitted or truncated_list:
        lines.append("- ⚠ The review saw a partial diff (large, generated or too many files).")
    return lines


def render_block(res):
    lines = ["#### Summary (automated)", "", res["summary"], ""]
    if res["changes"]:
        lines += [f"- {c}" for c in res["changes"]] + [""]
    lines.append("<sub>Generated by the PR bot; edit freely outside this block.</sub>")
    return "\n".join(lines)


def render_comment(res, issues, facts, model):
    lines = ["### PR review notes", ""]
    nums = ", ".join(f"#{i['number']}" for i in issues) or "none"
    reason = f" — {res['matches_issue_reason']}" if res["matches_issue_reason"] else ""
    lines += [f"**Matches linked issue ({nums}):** {res['matches_issue'].replace('_', ' ')}{reason}", ""]
    if res["breaking_change"]:
        lines += ["**Possible breaking change.**", ""]
    if res["risks"]:
        lines += ["**Risks to check**"] + [f"- {r}" for r in res["risks"]] + [""]
    if res["missing_tests"]:
        lines += ["**Tests that look missing**"] + [f"- {t}" for t in res["missing_tests"]] + [""]
    lines += ["**Checks**"] + facts + ["",
              f"<sub>Automated review ({T.clean(model, 80)}). Hints only: this bot never approves, requests changes or merges.</sub>",
              MARKER]
    return "\n".join(lines)


def render_promotion(prs, issues, default_branch, integration, truncated, unlinked=()):
    block = ["#### Included in this promotion (automated)", ""]
    block += [f"- #{p['number']} {T.clean(p['title'], 100)}" for p in prs] or ["- nothing merged into the integration branch"]
    if truncated:
        block += ["", "_Commit list truncated; check the history for anything missing._"]
    block += [""] + [f"Fixes #{i}" for i in issues] + ["", "<sub>Generated by the PR bot from the PRs merged into "
                                                         f"`{integration}`. Merging closes the issues above.</sub>"]
    comment = ["### Promotion check", "",
               f"`{integration}` into `{default_branch}`: {len(prs)} merged PR(s), {len(issues)} open issue(s) will close on merge.", ""]
    comment += [f"- Fixes #{i}" for i in issues] or ["- no linked open issues found"]
    if unlinked:
        comment += ["", "**Merged PRs without a `Fixes #N` line (their issues will not close):** "
                    + ", ".join(f"#{p['number']}" for p in unlinked)]
    comment += ["", "Merging requires the maintainer's go-ahead that testing is complete.", MARKER]
    return "\n".join(block), "\n".join(comment)


def find_comment(comments):
    for c in comments:
        if (c.get("user") or {}).get("login") == T.BOT_LOGIN and MARKER in (c.get("body") or ""):
            return c
    return None


# ---------------------------------------------------------------- GitHub
def try_gh(args, body=None):
    try:
        return T.gh(args, body)
    except subprocess.CalledProcessError:
        return None


def load_issue(repo, n, areas):
    i = try_gh([f"repos/{repo}/issues/{n}"])
    if not i or i.get("pull_request") or i.get("state") != "open":
        return None
    comments = try_gh([f"repos/{repo}/issues/{n}/comments?per_page=100"]) or []
    return {"number": n, "title": i.get("title") or "", "body": i.get("body") or "",
            "labels": [l["name"] for l in i.get("labels", [])], "hints": triage_hints(comments, areas)}


def update_labels(repo, issue, repo_labels, dry):
    add = [IN_REVIEW] if IN_REVIEW in repo_labels and IN_REVIEW not in issue["labels"] else []
    drop = [l for l in DROP_ON_REVIEW if l in issue["labels"]]
    if dry:
        print(f"--- issue #{issue['number']}: add {add} remove {drop}")
        return
    for l in drop:
        try_gh(["-X", "DELETE", f"repos/{repo}/issues/{issue['number']}/labels/{l.replace(':', '%3A')}"])
    if add:
        try_gh([f"repos/{repo}/issues/{issue['number']}/labels"], {"labels": add})


def promotion_data(repo, base, head, integration):
    cmp_ = try_gh([f"repos/{repo}/compare/{base}...{head}"]) or {}
    commits = cmp_.get("commits", [])
    prs = {}
    for c in commits[:100]:
        for p in try_gh([f"repos/{repo}/commits/{c['sha']}/pulls"]) or []:
            if p.get("merged_at") and p["base"]["ref"] == integration:
                prs[p["number"]] = p
    return sorted(prs.values(), key=lambda p: p["number"]), len(commits) > 100


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("--dry-run", action="store_true")
    ap.add_argument("--model-response")
    ap.add_argument("--pr", type=int)
    a = ap.parse_args()

    repo = os.environ["GITHUB_REPOSITORY"]
    cfg = json.loads((HERE.parent / "triage" / "config.json").read_text())
    integration = cfg["integration_branch"]
    number = a.pr or int(os.environ.get("PR_NUMBER") or 0)
    if not number:
        number = json.load(open(os.environ["GITHUB_EVENT_PATH"]))["pull_request"]["number"]

    pr = T.gh([f"repos/{repo}/pulls/{number}"])
    ok, why = should_review(pr, repo)
    print(f"PR #{number}: {'review' if ok else 'skip'} ({why})")
    if not ok:
        return 0
    default_branch = T.gh([f"repos/{repo}"])["default_branch"]
    if pr["base"]["ref"] not in (default_branch, integration):
        print("base branch is not the default or integration branch; skipping")
        return 0
    mode = mode_for(pr, default_branch, integration)
    comments = try_gh([f"repos/{repo}/issues/{number}/comments?per_page=100"]) or []
    model = os.environ.get("FHGENIE_MODEL") or "deepseek-ai/DeepSeek-V4.1-Flash"
    repo_labels = [l["name"] for l in (try_gh([f"repos/{repo}/labels?per_page=100"]) or [])]
    issues_to_label = []

    if mode == "promotion":
        prs, truncated = promotion_data(repo, default_branch, pr["head"]["ref"], integration)
        nums = []
        for p in prs:
            for n in closing_refs(p.get("body"), repo):
                if n not in nums:
                    nums.append(n)
        open_issues = [n for n in nums if load_issue(repo, n, cfg["areas"])]
        unlinked = [p for p in prs if not closing_refs(p.get("body"), repo)]
        block, comment = render_promotion(prs, open_issues, default_branch, integration, truncated, unlinked)
    else:
        files = try_gh([f"repos/{repo}/pulls/{number}/files?per_page=100"]) or []
        too_many = pr.get("changed_files", len(files)) > len(files)
        diff, omitted = build_diff(files)
        refs = closing_refs((pr.get("title") or "") + "\n" + (pr.get("body") or ""), repo)
        issues = [i for i in (load_issue(repo, n, cfg["areas"]) for n in refs) if i]
        issues_to_label = issues
        token = os.environ.get("FHGENIE_API_TOKEN", "")
        if not token and not a.model_response:
            print("::notice::FHGENIE_API_TOKEN is not set; skipping PR review")
            return 0
        system = (HERE / "prompt.md").read_text()
        for k, v in {"REPO": repo, "REPO_NAME": cfg["repo_name"], "REPO_DESCRIPTION": cfg["repo_description"]}.items():
            system = system.replace("{{" + k + "}}", v)
        user = build_user_message(pr, diff, issues, len(files), omitted)
        res, last = None, None
        for attempt in (1, 2):
            try:
                raw = open(a.model_response).read() if a.model_response else T.call_model(
                    system, user, os.environ.get("FHGENIE_BASE_URL") or "https://fhgenie.fraunhofer.de/v1", model,
                    token, os.environ.get("FHGENIE_PR_REASONING") or "max",
                    timeout=int(os.environ.get("FHGENIE_PR_TIMEOUT") or 300))
                res = validate(extract(raw))
                break
            except Exception as e:
                last = e
                print(f"::warning::attempt {attempt} failed: {type(e).__name__}: {e}")
        if res is None:
            print(f"::error::PR review failed, PR left untouched: {last}")
            return 1
        if not issues:
            res["matches_issue"], res["matches_issue_reason"] = "no_linked_issue", ""
        facts = facts_lines(pr, default_branch, integration, files, cfg, omitted, too_many)
        block, comment = render_block(res), render_comment(res, issues, facts, model)

    new_body = replace_block(pr.get("body"), block)
    prior = find_comment(comments)
    if a.dry_run:
        print("--- description block ---\n" + block + "\n--- comment ---\n" + comment)
        print(f"--- would {'edit' if prior else 'create'} comment; description {'changes' if new_body != (pr.get('body') or '') else 'unchanged'}")
    else:
        if new_body != (pr.get("body") or ""):
            T.gh(["-X", "PATCH", f"repos/{repo}/pulls/{number}"], {"body": new_body})
        if prior:
            T.gh(["-X", "PATCH", f"repos/{repo}/issues/comments/{prior['id']}"], {"body": comment})
        else:
            T.gh([f"repos/{repo}/issues/{number}/comments"], {"body": comment})
    for i in issues_to_label:
        update_labels(repo, i, repo_labels, a.dry_run)
    return 0


if __name__ == "__main__":
    sys.exit(main())
