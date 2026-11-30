package de.fraunhofer.ipa.ros.glsp.model;

import de.fraunhofer.ipa.ros.glsp.handlers.EditRosPropertyOperationHandler;
import java.util.Set;
import de.fraunhofer.ipa.ros.plugin.model.PluginBases;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EClassifier;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EReference;
import org.eclipse.emf.ecore.EStructuralFeature;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.eclipse.xtext.nodemodel.ICompositeNode;
import org.eclipse.xtext.nodemodel.INode;
import org.eclipse.xtext.nodemodel.util.NodeModelUtils;
import primitives.AbstractType;
import primitives.PrimitivesFactory;
import primitives.PrimitivesPackage;
import primitives.SizedArray;
import ros.ActionClient;
import ros.ActionServer;
import ros.ActionSpec;
import ros.ArrayTopicSpecMsgRef;
import ros.InterfaceType;
import ros.Parameter;
import ros.ParameterArrayType;
import ros.ParameterSequence;
import ros.ParameterBase64Type;
import ros.ParameterBoolean;
import ros.ParameterBooleanType;
import ros.ParameterDouble;
import ros.ParameterDoubleType;
import ros.ParameterInteger;
import ros.ParameterIntegerType;
import ros.ParameterListType;
import ros.ParameterString;
import ros.ParameterStringType;
import ros.ParameterStructType;
import ros.ParameterType;
import ros.ParameterValue;
import ros.Publisher;
import ros.RosFactory;
import ros.ServiceClient;
import ros.ServiceServer;
import ros.ServiceSpec;
import ros.SpecBase;
import ros.Subscriber;
import ros.TopicSpec;
import ros.TopicSpecMsgRef;

/**
 * Canonical DSL text helpers shared by the GLSP operation handlers, the GModel factory and the
 * surgical serializer. This is NOT a parser: it only renders/creates the small token sequences
 * (type keywords, spec references, parameter literals) that the Xtext grammar defines, so the
 * Java server stays the single authority over .ros / .ros2 syntax.
 */
public final class RosDslText {

    private RosDslText() {}

    // ---------------------------------------------------------------------------------------
    // Interface kinds
    // ---------------------------------------------------------------------------------------

    /** Short kind code used by the webview/MCP (pub, sub, ss, sc, as, ac) or "param". */
    public static String kindCode(final EObject iface) {
        if (iface instanceof Publisher) return "pub";
        if (iface instanceof Subscriber) return "sub";
        if (iface instanceof ServiceServer) return "ss";
        if (iface instanceof ServiceClient) return "sc";
        if (iface instanceof ActionServer) return "as";
        if (iface instanceof ActionClient) return "ac";
        if (iface instanceof Parameter) return "param";
        return "";
    }

    /** The grammar section keyword that holds elements of the given kind. */
    public static String sectionKeyword(final EObject element) {
        if (element instanceof Publisher) return "publishers:";
        if (element instanceof Subscriber) return "subscribers:";
        if (element instanceof ServiceServer) return "serviceservers:";
        if (element instanceof ServiceClient) return "serviceclients:";
        if (element instanceof ActionServer) return "actionservers:";
        if (element instanceof ActionClient) return "actionclients:";
        if (element instanceof Parameter) return "parameters:";
        if (element instanceof ros.Artifact) return "artifacts:";
        if (element instanceof ros.PluginBase) return "pluginbases:";
        if (element instanceof ros.PluginSlot) return "pluginslots:";
        if (element instanceof ros.Plugin) return "plugins:";
        if (element instanceof TopicSpec) return "msgs:";
        if (element instanceof ServiceSpec) return "srvs:";
        if (element instanceof ActionSpec) return "actions:";
        return null;
    }

    public static InterfaceType createInterface(final String kind) {
        switch (kind == null ? "" : kind.trim().toLowerCase()) {
            case "pub": case "publisher": return RosFactory.eINSTANCE.createPublisher();
            case "sub": case "subscriber": return RosFactory.eINSTANCE.createSubscriber();
            case "ss": case "serviceserver": return RosFactory.eINSTANCE.createServiceServer();
            case "sc": case "serviceclient": return RosFactory.eINSTANCE.createServiceClient();
            case "as": case "actionserver": return RosFactory.eINSTANCE.createActionServer();
            case "ac": case "actionclient": return RosFactory.eINSTANCE.createActionClient();
            default: return null;
        }
    }

    /** The cross-reference feature carrying an interface's spec ({@code type:} in the DSL). */
    public static EReference specFeature(final EObject iface) {
        if (iface == null) {
            return null;
        }
        for (String name : new String[] {"message", "service", "action"}) {
            EStructuralFeature f = iface.eClass().getEStructuralFeature(name);
            if (f instanceof EReference ref && !ref.isContainment()) {
                return ref;
            }
        }
        return null;
    }

    // ---------------------------------------------------------------------------------------
    // Spec references
    // ---------------------------------------------------------------------------------------

    public static String specCategory(final SpecBase spec) {
        if (spec instanceof ServiceSpec) return "srv";
        if (spec instanceof ActionSpec) return "action";
        return "msg";
    }

    public static String specFullName(final SpecBase spec) {
        if (spec == null || spec.eIsProxy()) {
            return "";
        }
        // Canonical ROS 2 form used by .ros2 'type:' references: <pkg>/<msg|srv|action>/<Name>.
        String pkg = spec.eContainer() instanceof ros.Package p ? p.getName() : null;
        if (pkg != null && spec.getName() != null) {
            return pkg + "/" + specCategory(spec) + "/" + spec.getName();
        }
        String full = spec.getFullname();
        return full != null && !full.isEmpty() ? full : nullToEmpty(spec.getName());
    }

    /**
     * Text of a (possibly unresolved or freshly created) cross-reference, unquoted:
     * hint -> resolved target name -> original source token text.
     */
    public static String refText(final RosModelState state, final EObject holder, final EReference feature) {
        String hint = state != null ? state.getRefTextHint(holder) : null;
        if (hint != null) {
            return hint;
        }
        if (holder == null || feature == null) {
            return "";
        }
        Object val = holder.eGet(feature, false);
        if (val instanceof EObject target && !target.eIsProxy()) {
            if (target instanceof SpecBase spec) {
                return specFullName(spec);
            }
            if (target instanceof ros.PluginBase base) {
                return PluginBases.qualifiedName(base);
            }
            if (target instanceof ros.Plugin plugin) {
                return PluginBases.qualifiedName(plugin);
            }
        }
        List<INode> nodes = NodeModelUtils.findNodesForFeature(holder, feature);
        if (!nodes.isEmpty()) {
            return unquote(NodeModelUtils.getTokenText(nodes.get(0)).trim());
        }
        if (val instanceof EObject target && target instanceof SpecBase spec) {
            return specFullName(spec);
        }
        return "";
    }

    /** Looks up a spec in every loaded resource by full name ("pkg/msg/Name") or simple name. */
    public static Optional<SpecBase> findSpec(final ResourceSet rs, final String name, final Class<? extends SpecBase> kind) {
        if (rs == null || name == null || name.isBlank()) {
            return Optional.empty();
        }
        String wanted = unquote(name.trim());
        String simple = wanted.contains("/") ? wanted.substring(wanted.lastIndexOf('/') + 1) : wanted;
        SpecBase simpleMatch = null;
        for (Resource res : new ArrayList<>(rs.getResources())) {
            for (EObject root : res.getContents()) {
                var it = root.eAllContents();
                while (it.hasNext()) {
                    EObject obj = it.next();
                    if (obj instanceof SpecBase spec && (kind == null || kind.isInstance(spec))) {
                        if (wanted.equals(specFullName(spec))) {
                            return Optional.of(spec);
                        }
                        if (simpleMatch == null && simple.equals(spec.getName())
                                && (!wanted.contains("/") || wanted.startsWith(packageName(spec) + "/"))) {
                            simpleMatch = spec;
                        }
                    }
                }
            }
        }
        return Optional.ofNullable(simpleMatch);
    }

    public static Class<? extends SpecBase> specClassFor(final EObject iface) {
        if (iface instanceof Publisher || iface instanceof Subscriber) return TopicSpec.class;
        if (iface instanceof ServiceServer || iface instanceof ServiceClient) return ServiceSpec.class;
        if (iface instanceof ActionServer || iface instanceof ActionClient) return ActionSpec.class;
        return SpecBase.class;
    }

    private static String packageName(final SpecBase spec) {
        return spec.eContainer() instanceof ros.Package p ? nullToEmpty(p.getName()) : "";
    }

    // ---------------------------------------------------------------------------------------
    // Parameter types & values
    // ---------------------------------------------------------------------------------------

    /** DSL keyword for a parameter type (String, Integer, Double, Boolean, Base64, Array, List, Struct, Any). */
    public static String parameterTypeKeyword(final ParameterType pt) {
        if (pt == null) return "";
        if (pt instanceof ParameterStringType) return "String";
        if (pt instanceof ParameterIntegerType) return "Integer";
        if (pt instanceof ParameterDoubleType) return "Double";
        if (pt instanceof ParameterBooleanType) return "Boolean";
        if (pt instanceof ParameterBase64Type) return "Base64";
        if (pt instanceof ParameterArrayType) return "Array";
        if (pt instanceof ParameterListType) return "List";
        if (pt instanceof ParameterStructType) return "Struct";
        return pt.eClass().getName().replace("Parameter", "").replace("Type", "");
    }

    /** The {@code default:} value of a simple parameter type, or null. */
    public static ParameterValue parameterTypeDefault(final ParameterType pt) {
        if (pt == null) return null;
        EStructuralFeature f = pt.eClass().getEStructuralFeature("default");
        if (f == null) return null;
        Object v = pt.eGet(f);
        return v instanceof ParameterValue pv ? pv : null;
    }

    /**
     * Creates a simple parameter type with an optional default. Returns null for types that
     * cannot be created without further structure (Struct, List) or for unknown keywords.
     */
    public static ParameterType createParameterType(final String keyword, final String defaultRaw) {
        String kw = keyword == null ? "" : keyword.trim();
        String def = defaultRaw == null ? null : defaultRaw.trim();
        boolean hasDefault = def != null && !def.isEmpty();
        Matcher array = ARRAY_PARAMETER.matcher(kw);
        if (array.matches()) {
            return createArrayParameterType(array.group(1), hasDefault ? def : null);
        }
        switch (kw.toLowerCase()) {
            case "string": {
                ParameterStringType t = RosFactory.eINSTANCE.createParameterStringType();
                if (hasDefault) {
                    ParameterString v = RosFactory.eINSTANCE.createParameterString();
                    v.setValue(unquote(defaultRaw.trim()));
                    t.setDefault(v);
                }
                return t;
            }
            case "integer": case "int": {
                ParameterIntegerType t = RosFactory.eINSTANCE.createParameterIntegerType();
                if (hasDefault) {
                    try {
                        ParameterInteger v = RosFactory.eINSTANCE.createParameterInteger();
                        v.setValue((int) Math.round(Double.parseDouble(def)));
                        t.setDefault(v);
                    } catch (NumberFormatException ignored) {
                        // keep without default
                    }
                }
                return t;
            }
            case "double": case "float": {
                ParameterDoubleType t = RosFactory.eINSTANCE.createParameterDoubleType();
                if (hasDefault) {
                    try {
                        ParameterDouble v = RosFactory.eINSTANCE.createParameterDouble();
                        v.setValue(Double.parseDouble(def));
                        t.setDefault(v);
                    } catch (NumberFormatException ignored) {
                        // keep without default
                    }
                }
                return t;
            }
            case "boolean": case "bool": {
                ParameterBooleanType t = RosFactory.eINSTANCE.createParameterBooleanType();
                if (hasDefault) {
                    ParameterBoolean v = RosFactory.eINSTANCE.createParameterBoolean();
                    v.setValue(Boolean.parseBoolean(def));
                    t.setDefault(v);
                }
                return t;
            }
            case "base64": case "byte":
                return RosFactory.eINSTANCE.createParameterBase64Type();
            default:
                return null;
        }
    }

    /** {@code Array} or {@code Array[Element]}; group 1 is the element type, if written. */
    private static final Pattern ARRAY_PARAMETER =
            Pattern.compile("(?i)^array\\s*(?:\\[\\s*(.+?)\\s*\\])?$");

    /**
     * An array parameter type. Without an element type it is taken from the default's items, and is
     * String when there is no default. Null when the default is not a list of the element type.
     */
    private static ParameterType createArrayParameterType(final String elementKeyword, final String defaultRaw) {
        List<String> items = null;
        if (defaultRaw != null) {
            items = EditRosPropertyOperationHandler.splitList(defaultRaw);
            // The grammar has no empty list
            if (items == null || items.isEmpty()) {
                return null;
            }
        }
        String keyword = elementKeyword != null ? elementKeyword : inferElementKeyword(items);
        ParameterType element = createParameterType(keyword, null);
        if (element == null) {
            return null;
        }
        ParameterArrayType type = RosFactory.eINSTANCE.createParameterArrayType();
        type.setType(element);
        if (items != null) {
            for (String item : items) {
                if (!isLiteralOf(element, item)) {
                    return null;
                }
            }
            ParameterValue value = EditRosPropertyOperationHandler.createTypedParameterValue(defaultRaw, "array", type);
            if (!(value instanceof ParameterSequence sequence)) {
                return null;
            }
            type.setDefault(sequence);
        }
        return type;
    }

    private static String inferElementKeyword(final List<String> items) {
        if (items == null) {
            return "String";
        }
        if (items.stream().allMatch(i -> i.matches("-?\\d+"))) {
            return "Integer";
        }
        if (items.stream().allMatch(i -> i.matches("-?\\d+(\\.\\d+)?([eE][+-]?\\d+)?"))) {
            return "Double";
        }
        if (items.stream().allMatch(i -> i.equalsIgnoreCase("true") || i.equalsIgnoreCase("false"))) {
            return "Boolean";
        }
        // A nested list: the element is itself an array
        if (items.stream().allMatch(i -> i.startsWith("["))) {
            return "Array[" + inferElementKeyword(EditRosPropertyOperationHandler.splitList(items.get(0))) + "]";
        }
        return "String";
    }

    private static boolean isLiteralOf(final ParameterType type, final String item) {
        String literal = unquote(item);
        if (type instanceof ParameterStringType) {
            return !item.startsWith("[");
        }
        if (type instanceof ParameterIntegerType) {
            try {
                Integer.parseInt(literal);
                return true;
            } catch (NumberFormatException e) {
                return false;
            }
        }
        if (type instanceof ParameterDoubleType) {
            return literal.matches("-?\\d+(\\.\\d+)?([eE][+-]?\\d+)?");
        }
        if (type instanceof ParameterBooleanType) {
            return literal.equalsIgnoreCase("true") || literal.equalsIgnoreCase("false");
        }
        if (type instanceof ParameterArrayType nested) {
            List<String> inner = EditRosPropertyOperationHandler.splitList(item);
            return inner != null && !inner.isEmpty()
                    && inner.stream().allMatch(i -> isLiteralOf(nested.getType(), i));
        }
        return false;
    }

    /** The type as {@link #createParameterType} takes it, with the element type of an array. */
    public static String parameterTypeText(final ParameterType pt) {
        if (pt instanceof ParameterArrayType array) {
            return "Array[" + parameterTypeText(array.getType()) + "]";
        }
        return parameterTypeKeyword(pt);
    }

    /**
     * Renders a parameter type the way the grammar expects it. Multi-line output uses
     * {@code continuationIndent} for the {@code default:} line (same column as {@code type:}).
     * Returns null when the type is too complex to render (caller keeps the source text).
     */
    public static String renderParameterType(final ParameterType pt, final String continuationIndent) {
        if (pt == null) return null;
        if (pt instanceof ParameterStructType || pt instanceof ParameterListType) {
            return null;
        }
        if (pt instanceof ParameterArrayType arr) {
            String inner = renderParameterType(arr.getType(), continuationIndent);
            if (inner == null || inner.contains("\n")) return null;
            String array = "Array [ " + inner + " ]";
            return arr.getDefault() == null ? array : array + "\n" + continuationIndent + "default: "
                    + RosAstNodeModelSerializer.formatDslParameterValue(arr.getDefault());
        }
        String kw = parameterTypeKeyword(pt);
        ParameterValue def = parameterTypeDefault(pt);
        if (def == null) {
            return kw;
        }
        return kw + "\n" + continuationIndent + "default: " + RosAstNodeModelSerializer.formatDslParameterValue(def);
    }

    // ---------------------------------------------------------------------------------------
    // Message field types (.ros MessagePart)
    // ---------------------------------------------------------------------------------------

    /** DSL text for a message field type: int32, string[], Header, 'pkg/msg/Pose', 'pkg/msg/Pose'[]. */
    public static String messagePartTypeText(final RosModelState state, final AbstractType type) {
        if (type == null) return "";
        String hint = state != null ? state.getRefTextHint(type) : null;
        if (hint != null) {
            return hint;
        }
        ICompositeNode node = NodeModelUtils.findActualNodeFor(type);
        if (node != null) {
            String raw = NodeModelUtils.getTokenText(node).trim();
            if (!raw.isEmpty()) {
                return raw;
            }
        }
        if (type instanceof SizedArray sized) {
            String element = sized.getElement() == null ? "" : messagePartTypeText(state, sized.getElement());
            return element.isEmpty() ? "" : element + "[" + (sized.isBounded() ? "<=" : "") + sized.getSize() + "]";
        }
        if (type instanceof TopicSpecMsgRef ref) {
            return "'" + specFullName(ref.getReference()) + "'";
        }
        if (type instanceof ArrayTopicSpecMsgRef ref) {
            return "'" + specFullName(ref.getReference()) + "'[]";
        }
        String cls = type.eClass().getName();
        switch (cls) {
            case "char0": return "char";
            case "Byte": return "byte";
            case "ByteArray": return "byte[]";
            case "Header": return "Header";
            default:
                return cls.endsWith("Array") ? cls.substring(0, cls.length() - "Array".length()) + "[]" : cls;
        }
    }

    /** {@code T[N]} or {@code T[<=N]}: element text, optional bound marker, size. */
    private static final Pattern SIZED_ARRAY = Pattern.compile("^(.+?)\\s*\\[\\s*(<=)?\\s*(\\d{1,9})\\s*\\]$");

    /** Creates the EMF type object for a message field type string; unknown names become spec refs. */
    public static AbstractType createMessagePartType(final RosModelState state, final ResourceSet rs, final String typeText) {
        String raw = typeText == null ? "" : typeText.trim();
        Matcher sizedMatch = SIZED_ARRAY.matcher(raw);
        if (sizedMatch.matches() && !sizedMatch.group(1).trim().endsWith("]")) {
            SizedArray sized = PrimitivesFactory.eINSTANCE.createSizedArray();
            sized.setBounded(sizedMatch.group(2) != null);
            sized.setSize(Integer.parseInt(sizedMatch.group(3)));
            sized.setElement(createMessagePartType(state, rs, sizedMatch.group(1)));
            return sized;
        }
        boolean isArray = raw.endsWith("[]");
        String base = unquote(isArray ? raw.substring(0, raw.length() - 2).trim() : raw);
        String clsName;
        switch (base) {
            case "char": clsName = isArray ? "charArray" : "char0"; break;
            case "byte": clsName = isArray ? "ByteArray" : "Byte"; break;
            case "Header": clsName = isArray ? null : "Header"; break;
            default: clsName = isArray ? base + "Array" : base;
        }
        if (clsName != null && !base.contains("/")) {
            EClassifier cls = PrimitivesPackage.eINSTANCE.getEClassifier(clsName);
            if (cls instanceof EClass ec && !ec.isAbstract()
                    && PrimitivesPackage.Literals.ABSTRACT_TYPE.isSuperTypeOf(ec)) {
                return (AbstractType) EcoreUtil.create(ec);
            }
        }
        Optional<SpecBase> spec = findSpec(rs, base, TopicSpec.class);
        AbstractType created;
        if (isArray) {
            ArrayTopicSpecMsgRef ref = RosFactory.eINSTANCE.createArrayTopicSpecMsgRef();
            spec.ifPresent(s -> ref.setReference((TopicSpec) s));
            created = ref;
        } else {
            TopicSpecMsgRef ref = RosFactory.eINSTANCE.createTopicSpecMsgRef();
            spec.ifPresent(s -> ref.setReference((TopicSpec) s));
            created = ref;
        }
        if (state != null) {
            String refName = spec.map(RosDslText::specFullName).filter(n -> !n.isEmpty()).orElse(base);
            state.setRefTextHint(created, "'" + refName + "'" + (isArray ? "[]" : ""));
        }
        return created;
    }

    // ---------------------------------------------------------------------------------------
    // Namespaces (InterfaceType.namespace: Global/Relative/PrivateNamespace with GraphName parts)
    // ---------------------------------------------------------------------------------------

    /** DSL text of a namespace, e.g. {@code GlobalNamespace} or {@code RelativeNamespace [ GraphName ]}. */
    public static String renderNamespace(final ros.Namespace ns) {
        if (ns == null) {
            return "";
        }
        String kind = ns instanceof ros.GlobalNamespace ? "GlobalNamespace"
                : ns instanceof ros.PrivateNamespace ? "PrivateNamespace" : "RelativeNamespace";
        return ns.getParts().isEmpty() ? kind : kind + " [ " + String.join(" , ", ns.getParts()) + " ]";
    }

    /**
     * Creates the namespace EObject for a kind (Global/Relative/Private, case-insensitive, with or
     * without the "Namespace" suffix); keeps the parts of {@code previous}. Returns null to clear.
     */
    public static ros.Namespace createNamespace(final String kind, final ros.Namespace previous) {
        String k = kind == null ? "" : kind.trim().toLowerCase().replace("namespace", "");
        ros.Namespace ns;
        switch (k) {
            case "global": ns = RosFactory.eINSTANCE.createGlobalNamespace(); break;
            case "relative": ns = RosFactory.eINSTANCE.createRelativeNamespace(); break;
            case "private": ns = RosFactory.eINSTANCE.createPrivateNamespace(); break;
            default: return null;
        }
        if (previous != null) {
            ns.getParts().addAll(previous.getParts());
        }
        return ns;
    }

    // ---------------------------------------------------------------------------------------
    // Misc
    // ---------------------------------------------------------------------------------------

    public static String unquote(final String raw) {
        if (raw == null) return "";
        if (raw.length() >= 2
                && ((raw.startsWith("\"") && raw.endsWith("\"")) || (raw.startsWith("'") && raw.endsWith("'")))) {
            return raw.substring(1, raw.length() - 1);
        }
        return raw;
    }

    public static String nullToEmpty(final String s) {
        return s == null ? "" : s;
    }

    /** A plugin base or plugin reference as written: bare if it is a dotted name, quoted otherwise. */
    public static String qualifiedRefLiteral(final String ref) {
        String r = nullToEmpty(ref);
        return r.matches("[A-Za-z_][A-Za-z0-9_]*(\\.[A-Za-z_][A-Za-z0-9_]*)*") ? r : quote(r);
    }

    private static final Pattern PLAIN_NAME = Pattern.compile("[A-Za-z_][A-Za-z0-9_]*");

    /**
     * Identifiers that do not parse unquoted as a name: literals the lexer reads as a boolean or a
     * number, and the keywords that fuse with the following colon and are not accepted as names.
     */
    private static final Set<String> RESERVED_NAMES = Set.of(
            "true", "false", "e", "E",
            "action", "actions", "actionclients", "actionservers", "artifacts", "connections", "default",
            "dependencies", "durability", "fromFile", "fromGitRepo", "from", "history", "interfaces",
            "message", "msgs", "namespace", "node", "nodes", "ns", "parameters", "processes",
            "publishers", "qos", "request", "response", "serviceclients", "serviceservers", "srvs",
            "subSystems", "subscribers", "threads", "type", "value");

    /**
     * A name as written in a model: unchanged when it is a plain identifier, quoted otherwise
     * ({@code /topic}, {@code ~/action}, {@code a.b}).
     */
    public static String nameLiteral(final String name) {
        if (name != null && PLAIN_NAME.matcher(name).matches() && !RESERVED_NAMES.contains(name)) {
            return name;
        }
        return quote(name);
    }

    /** Quotes a DSL string literal with double quotes, escaping embedded quotes. */
    public static String quote(final String s) {
        return "\"" + nullToEmpty(s).replace("\\", "\\\\").replace("\"", "\\\"") + "\"";
    }
}
