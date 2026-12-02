package de.fraunhofer.ipa.ros.tests;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;

import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.eclipse.xtext.diagnostics.Severity;
import org.eclipse.xtext.resource.XtextResourceSet;
import org.eclipse.xtext.util.CancelIndicator;
import org.eclipse.xtext.validation.CheckMode;
import org.eclipse.xtext.validation.IResourceValidator;
import org.eclipse.xtext.validation.Issue;
import org.junit.Before;
import org.junit.Test;

import com.google.inject.Injector;

import de.fraunhofer.ipa.ros.plugin.spi.PluginRegistry;
import de.fraunhofer.ipa.ros2.Ros2StandaloneSetup;
import de.fraunhofer.ipa.ros2.validation.Ros2Validator;
import de.fraunhofer.ipa.rossystem.RosSystemStandaloneSetup;
import de.fraunhofer.ipa.rossystem.validation.RosSystemValidator;

/**
 * Connection types are compared by name when each side resolves to its own definition of a type,
 * and a qos block that leaves durability to the model default is warned about.
 */
public class ConnectionTypeAndQosValidationTest {

    private static final String PKG = """
            probe_pkg:
              artifacts:
                talker:
                  node: talker
                  publishers:
                    chatter:
                      type: "demo_msgs/msg/Sample"
                listener:
                  node: listener
                  subscribers:
                    chatter:
                      type: "other_msgs/msg/Sample"
            """;

    private static final String SYSTEM = """
            probe_sys:
              nodes:
                talker:
                  from: "probe_pkg.talker"
                  interfaces:
                    - "out": pub-> "talker::chatter"
                listener:
                  from: "probe_pkg.listener"
                  interfaces:
                    - "in": sub-> "listener::chatter"
              connections:
                - [ out, in ]
            """;

    private static final String HEADER = """
            std_msgs:
              msgs:
                Header
                  message
                    uint32 seq
            """;

    private Injector ros2Injector;
    private Injector rosSystemInjector;

    @Before
    public void setUp() {
        PluginRegistry.INSTANCE.clearRegistered();
        ros2Injector = new Ros2StandaloneSetup().createInjectorAndDoEMFRegistration();
        rosSystemInjector = new RosSystemStandaloneSetup().createInjectorAndDoEMFRegistration();
    }

    private static String msgs(final String pkg, final String fields) {
        return pkg + ":\n  msgs:\n    Sample\n      message\n        " + fields + "\n";
    }

    private static Resource load(final XtextResourceSet rs, final String uri, final String text) throws Exception {
        Resource res = rs.createResource(URI.createURI(uri));
        res.load(new ByteArrayInputStream(text.getBytes(StandardCharsets.UTF_8)), null);
        return res;
    }

    /**
     * Validates the system with the subscriber bound to the second definition, as happens when the
     * two sides of a connection resolve a doubly defined type differently. The second definition
     * is made under another package name and then renamed, so that the binding is deterministic.
     */
    private List<Issue> connect(final String first, final String second, final boolean sameName) throws Exception {
        XtextResourceSet rs = rosSystemInjector.getInstance(XtextResourceSet.class);
        load(rs, "inmemory:/std_msgs.ros", HEADER);
        load(rs, "inmemory:/demo_msgs.ros", msgs("demo_msgs", first));
        Resource other = load(rs, "inmemory:/other_msgs.ros", msgs("other_msgs", second));
        load(rs, "inmemory:/probe_pkg.ros2", PKG);
        Resource res = load(rs, "inmemory:/probe_sys.rossystem", SYSTEM);
        EcoreUtil.resolveAll(rs);
        assertTrue(res.getErrors().toString(), res.getErrors().isEmpty());
        if (sameName) {
            ((ros.PackageSet) other.getContents().get(0)).getPackage().get(0).setName("demo_msgs");
        }
        return rosSystemInjector.getInstance(IResourceValidator.class)
                .validate(res, CheckMode.ALL, CancelIndicator.NullImpl);
    }

    private static List<Issue> withCode(final List<Issue> issues, final String code) {
        return issues.stream().filter(i -> code.equals(i.getCode())).toList();
    }

    @Test
    public void equalDefinitionsOfOneTypeConnect() throws Exception {
        List<Issue> issues = connect("Header header\n        uint8 MODE=1\n        float32[] values",
                "'std_msgs/msg/Header' header\n        uint8 MODE=2\n        float32[] values", true);
        assertTrue(issues.toString(), issues.stream().noneMatch(i -> i.getSeverity() != Severity.INFO));
    }

    @Test
    public void differentDefinitionsOfOneTypeAreAWarning() throws Exception {
        for (String second : List.of("float64[] values", "float32 values", "float32[3] values",
                "float32[] other", "float32[] values\n        bool extra")) {
            List<Issue> issues = connect("float32[] values", second, true);
            assertTrue(second + issues, issues.stream().noneMatch(i -> i.getSeverity() == Severity.ERROR));
            List<Issue> differs = withCode(issues, RosSystemValidator.TYPE_DEFINITION_DIFFERS);
            assertEquals(second + issues, 1, differs.size());
            String message = differs.get(0).getMessage();
            assertTrue(message, message.contains("demo_msgs/Sample"));
            assertTrue(message, message.contains("demo_msgs.ros") && message.contains("other_msgs.ros"));
        }
    }

    @Test
    public void differentTypesAreStillAnError() throws Exception {
        List<Issue> issues = connect("float32[] values", "float32[] values", false);
        assertEquals(issues.toString(), 1, withCode(issues, RosSystemValidator.TYPE_NOT_MATCH).size());
    }

    private List<Issue> qos(final String kind, final String qos) throws Exception {
        XtextResourceSet rs = ros2Injector.getInstance(XtextResourceSet.class);
        load(rs, "inmemory:/demo_msgs.ros", msgs("demo_msgs", "bool data") );
        String spec = kind.startsWith("service") ? "demo_srvs/srv/Reset" : "demo_msgs/msg/Sample";
        load(rs, "inmemory:/demo_srvs.ros", "demo_srvs:\n  srvs:\n    Reset\n      request\n      response\n");
        Resource res = load(rs, "inmemory:/q.ros2", "q:\n  artifacts:\n    n:\n      node: n\n      " + kind
                + ":\n        io:\n          type: \"" + spec + "\"\n" + qos);
        EcoreUtil.resolveAll(rs);
        assertTrue(res.getErrors().toString(), res.getErrors().isEmpty());
        return withCode(ros2Injector.getInstance(IResourceValidator.class)
                .validate(res, CheckMode.ALL, CancelIndicator.NullImpl), Ros2Validator.QOS_WITHOUT_DURABILITY);
    }

    private static String block(final String... lines) {
        return "          qos:\n            " + String.join("\n            ", lines) + "\n";
    }

    @Test
    public void qosWithoutDurabilityIsAWarning() throws Exception {
        for (String kind : List.of("publishers", "subscribers")) {
            for (String qos : List.of(block("depth: 5"), block("profile: default_qos", "depth: 5"))) {
                List<Issue> issues = qos(kind, qos);
                assertEquals(kind + qos + issues, 1, issues.size());
                assertEquals(Severity.WARNING, issues.get(0).getSeverity());
            }
        }
    }

    @Test
    public void writtenDurabilityPresetsAndUnusedQosAreNotWarned() throws Exception {
        for (String qos : List.of("", block("durability: volatile"), block("durability: transient_local"),
                block("profile: sensor_qos"), block("profile: services_qos"), block("profile: parameter_qos"))) {
            assertTrue(qos, qos("subscribers", qos).isEmpty());
        }
        assertTrue(qos("serviceservers", block("depth: 5")).isEmpty());
    }
}
