#!/usr/bin/env bash
# Create or update the issue-pipeline labels for RosTooling and RosTooling_Extension.
#
# Usage:
#   scripts/create-labels.sh [--dry-run] <owner/repo> [rostooling|extension]
#
# The profile defaults to "extension" when the repo name ends in "_Extension",
# otherwise "rostooling". Safe to re-run: `gh label create --force` updates
# colour and description of existing labels and never deletes anything.
# Needs: gh (authenticated, with write access to the target repo).
set -euo pipefail

DRY_RUN=0
if [[ "${1:-}" == "--dry-run" ]]; then DRY_RUN=1; shift; fi

REPO="${1:-}"
[[ -n "$REPO" ]] || { echo "usage: $0 [--dry-run] <owner/repo> [rostooling|extension]" >&2; exit 2; }

PROFILE="${2:-}"
if [[ -z "$PROFILE" ]]; then
  case "$REPO" in
    *_Extension) PROFILE=extension ;;
    *)           PROFILE=rostooling ;;
  esac
fi
[[ "$PROFILE" == rostooling || "$PROFILE" == extension ]] || { echo "unknown profile: $PROFILE" >&2; exit 2; }

label() { # name color description
  if (( DRY_RUN )); then
    printf '%-26s #%s  %s\n' "$1" "$2" "$3"
  else
    gh label create "$1" --repo "$REPO" --color "$2" --description "$3" --force >/dev/null
    echo "ok  $1"
  fi
}

# --- type (set by triage) -------------------------------------------------
label "type:bug"     d73a4a "Something is broken"
label "type:feature" a2eeef "New feature or enhancement"

# --- status (state machine; see docs/AGENT_PIPELINE.md) -------------------
label "status:triaged"          0e8a16 "Triaged; ready for the maintainer to pick up (set by triage bot)"
label "status:needs-info"       fbca04 "Reporter must clarify before work can start (set by triage bot)"
label "status:wrong-repo"       b60205 "Belongs in the sibling repo; maintainer to transfer (set by triage bot)"
label "status:reproduced"       5319e7 "Failing test or script exists (set by local agents)"
label "status:cannot-reproduce" e99695 "Could not reproduce; needs a human (set by local agents)"
label "status:in-review"        1d76db "Pull request open (set by PR bot)"

# --- area (one per issue; pick the best fit) ------------------------------
case "$PROFILE" in
  rostooling)
    label "area:metamodel" c5def5 "Ecore metamodels: ros, rossystem, edit/editor plugins"
    label "area:xtext"     c5def5 "Xtext grammars, scoping, validation, formatting"
    label "area:lsp"       c5def5 "Language server output: completion, hover, diagnostics text"
    label "area:generator" c5def5 "Code generation (roscode.generator, wrappers, launch files)"
    label "area:glsp"      c5def5 "GLSP diagram server (de.fraunhofer.ipa.ros.glsp)"
    label "area:sirius"    c5def5 "Sirius diagrams and viewpoints"
    label "area:plugin"    c5def5 "Plugin architecture and plugin examples (bt, docker, ...)"
    label "area:distro"    c5def5 "ROS 2 distro support and the distro matrix"
    label "area:build-ci"  c5def5 "Maven/Tycho build, CI workflows, release tooling"
    label "area:docs"      c5def5 "Documentation, README, changelog"
    ;;
  extension)
    label "area:studio-gui"      bfd4f2 "RosTooling Studio webview: system/component/communication views"
    label "area:glsp-bridge"     bfd4f2 "GLSP client bridge and diagram rendering in VS Code"
    label "area:lsp-client"      bfd4f2 "Language-server integration and the bundled server jar"
    label "area:mcp"             bfd4f2 "MCP server and its tools (package, system, plugin tools)"
    label "area:agent-skills"    bfd4f2 "Agent skill installer and agent-facing instructions"
    label "area:catalogue"       bfd4f2 "Model catalogue indexing and read-only core models"
    label "area:plugin-manager"  bfd4f2 "Plugin tree view, trust store and plugin paths"
    label "area:codegen-build"   bfd4f2 "ROS 2 package generation and colcon build commands"
    label "area:packaging"       bfd4f2 "Gradle build, vsix packaging, Open VSX publishing"
    label "area:build-ci"        bfd4f2 "CI workflows and release tooling"
    label "area:docs"            bfd4f2 "Documentation, README, changelog"
    ;;
esac

(( DRY_RUN )) && echo "(dry run: nothing was changed)" || echo "done: labels ensured on $REPO ($PROFILE profile)"
