package de.fraunhofer.ipa.ros.tests.golden;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.eclipse.xtext.diagnostics.Severity;
import org.eclipse.xtext.generator.InMemoryFileSystemAccess;
import org.eclipse.xtext.resource.XtextResourceSet;
import org.eclipse.xtext.util.CancelIndicator;
import org.eclipse.xtext.validation.CheckMode;
import org.eclipse.xtext.validation.IResourceValidator;
import org.eclipse.xtext.validation.Issue;
import org.junit.Before;
import org.junit.Test;

import com.google.inject.Guice;
import com.google.inject.Injector;

import de.fraunhofer.ipa.ros.plugin.spi.PluginRegistry;
import de.fraunhofer.ipa.ros.tests.Ros2InjectorProvider;
import de.fraunhofer.ipa.rossystem.RosSystemRuntimeModule;
import de.fraunhofer.ipa.rossystem.RosSystemStandaloneSetup;
import de.fraunhofer.ipa.rossystem.generator.RosSystemGenerator;

/** {@code launchArguments:} of a {@code fromFile:} system, passed to its launch file by including systems. */
public class LaunchArgumentsTest {

    private static final String PACKAGE = """
            pkg:
              artifacts:
                server:
                  node: server
                  parameters:
                    monitor:
                      type: String
            """;

    private static final String INCLUDED = """
            included:
              fromFile: "pkg/launch/server.launch.py"
              launchArguments:
                - "xacro_args": "end_effector:=dex3 table:=false"
                - namespace: "robot"
                - "config": "$(find-pkg-share pkg)/config/x.yaml"
                - "monitor": "child_default"
              nodes:
                server:
                  from: "pkg.server"
            """;

    private Injector injector;

    @Before
    public void setUp() {
        PluginRegistry.INSTANCE.clearRegistered();
        new Ros2InjectorProvider().getInjector();
        injector = new RosSystemStandaloneSetup() {
            @Override
            public Injector createInjector() {
                return Guice.createInjector(new RosSystemRuntimeModule() {
                    @Override
                    public ClassLoader bindClassLoaderToInstance() {
                        return LaunchArgumentsTest.class.getClassLoader();
                    }
                });
            }
        }.createInjectorAndDoEMFRegistration();
    }

    @Test
    public void argumentsParseWithoutErrors() throws Exception {
        XtextResourceSet rs = injector.getInstance(XtextResourceSet.class);
        load(rs, "inmemory:/pkg.ros2", PACKAGE);
        Resource res = load(rs, "inmemory:/included.rossystem", INCLUDED);
        EcoreUtil.resolveAll(rs);

        assertTrue(res.getErrors().toString(), res.getErrors().isEmpty());
        assertTrue(errors(res).toString(), errors(res).isEmpty());
        system.System sys = (system.System) res.getContents().get(0);
        assertEquals(List.of("xacro_args", "namespace", "config", "monitor"),
                sys.getLaunchArguments().stream().map(a -> a.getName()).collect(Collectors.toList()));
        assertEquals("robot", sys.getLaunchArguments().get(1).getValue());
    }

    @Test
    public void includingSystemPassesTheArguments() throws Exception {
        String launch = launchOf("""
                parent:
                  subSystems:
                    included
                """);

        assertTrue(launch, launch.contains("'xacro_args': \"end_effector:=dex3 table:=false\","));
        assertTrue(launch, launch.contains("'namespace': \"robot\","));
        assertTrue(launch, launch.contains("'config': parse_substitution(\"$(find-pkg-share pkg)/config/x.yaml\"),"));
        assertTrue(launch, launch.contains("'monitor': \"child_default\","));
        assertTrue(launch, launch.contains("from launch.frontend.parse_substitution import parse_substitution"));
        assertTrue(launch, launch.contains("from launch.actions import GroupAction, IncludeLaunchDescription"));
        assertTrue(launch, launch.contains("actions=[include_included],"));
        assertTrue(launch, launch.contains("scoped=True"));
        assertTrue(launch, launch.contains("ld.add_action(include_included)"));
    }

    @Test
    public void aParameterOfTheIncludingSystemWinsOverTheArgument() throws Exception {
        String launch = launchOf("""
                parent:
                  subSystems:
                    included
                  parameters:
                    monitor:
                      type: String
                      value: "parent_value"
                """);

        assertTrue(launch, launch.contains("'monitor': LaunchConfiguration('monitor'),"));
        assertFalse(launch, launch.contains("child_default"));
        assertTrue(launch, launch.contains("'namespace': \"robot\","));
    }

    @Test
    public void repeatedNamesAndBadSubstitutionsAreErrors() throws Exception {
        XtextResourceSet rs = injector.getInstance(XtextResourceSet.class);
        Resource res = load(rs, "inmemory:/bad.rossystem", """
                bad:
                  fromFile: "pkg/launch/server.launch.py"
                  launchArguments:
                    - "a": "1"
                    - "a": "2"
                    - "b": "$(nonsense x)"
                    - "c": "$(env HOME"
                """);

        String messages = errors(res).stream().map(Issue::getMessage).collect(Collectors.joining("\n"));
        assertTrue(messages, messages.contains("Launch argument 'a' is given more than once."));
        assertTrue(messages, messages.contains("Unknown launch substitution 'nonsense' in launch argument 'b'."));
        assertTrue(messages, messages.contains("launch argument 'c' has unbalanced parentheses."));
    }

    @Test
    public void launchArgumentsNeedFromFile() throws Exception {
        XtextResourceSet rs = injector.getInstance(XtextResourceSet.class);
        Resource res = load(rs, "inmemory:/nofile.rossystem", """
                nofile:
                  launchArguments:
                    - "a": "1"
                """);

        assertFalse(res.getErrors().isEmpty());
    }

    @Test
    public void theKeywordStaysUsableAsAName() throws Exception {
        XtextResourceSet rs = injector.getInstance(XtextResourceSet.class);
        load(rs, "inmemory:/pkg.ros2", PACKAGE);
        Resource res = load(rs, "inmemory:/launchArguments.rossystem", """
                launchArguments:
                  nodes:
                    launchArguments:
                      from: "pkg.server"
                """);
        EcoreUtil.resolveAll(rs);

        assertTrue(res.getErrors().toString(), res.getErrors().isEmpty());
        system.System sys = (system.System) res.getContents().get(0);
        assertEquals("launchArguments", sys.getName());
        assertEquals("launchArguments", ((system.RosNode) sys.getComponents().get(0)).getName());
    }

    private String launchOf(final String parent) throws Exception {
        XtextResourceSet rs = injector.getInstance(XtextResourceSet.class);
        load(rs, "inmemory:/pkg.ros2", PACKAGE);
        load(rs, "inmemory:/included.rossystem", INCLUDED);
        Resource res = load(rs, "inmemory:/parent.rossystem", parent);
        EcoreUtil.resolveAll(rs);
        assertTrue(errors(res).toString(), errors(res).isEmpty());

        InMemoryFileSystemAccess fsa = new InMemoryFileSystemAccess();
        injector.getInstance(RosSystemGenerator.class).generateSystemTargeted(res, fsa, List.of());
        Map<String, String> files = GoldenFiles.textFiles(fsa);
        String launch = files.get("parent/launch/parent.launch.py");
        assertNotNull("no launch file in " + files.keySet(), launch);
        String dump = System.getenv("LAUNCH_DUMP");
        if (dump != null) {
            java.nio.file.Files.writeString(java.nio.file.Path.of(dump), launch);
        }
        return launch;
    }

    private List<Issue> errors(final Resource res) {
        return injector.getInstance(IResourceValidator.class)
                .validate(res, CheckMode.ALL, CancelIndicator.NullImpl).stream()
                .filter(issue -> issue.getSeverity() == Severity.ERROR)
                .collect(Collectors.toList());
    }

    private static Resource load(final XtextResourceSet rs, final String uri, final String content) throws Exception {
        Resource res = rs.createResource(URI.createURI(uri));
        res.load(new ByteArrayInputStream(content.getBytes(StandardCharsets.UTF_8)), null);
        return res;
    }
}
