package de.fraunhofer.ipa.ros.glsp;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.google.inject.Guice;
import com.google.inject.Injector;
import de.fraunhofer.ipa.ros.glsp.model.RosAstNodeModelSerializer;
import de.fraunhofer.ipa.ros.glsp.model.RosModelState;
import de.fraunhofer.ipa.ros.glsp.operations.ApplyRosAutoConnectOperation;
import de.fraunhofer.ipa.ros.glsp.operations.EditRosPropertyOperation;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import org.eclipse.glsp.server.di.ServerModule;
import org.eclipse.glsp.server.features.core.model.GModelFactory;
import org.eclipse.glsp.server.features.core.model.RequestModelAction;
import org.eclipse.glsp.server.features.core.model.SourceModelStorage;
import org.eclipse.glsp.server.operations.Operation;
import org.eclipse.glsp.server.operations.OperationHandler;
import org.eclipse.glsp.server.operations.OperationHandlerRegistry;
import org.eclipse.glsp.server.protocol.InitializeClientSessionParameters;
import org.eclipse.glsp.server.session.ClientSessionManager;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

/**
 * Names that are not plain identifiers ({@code /topic}, {@code ~/action}, {@code a.b}) are written
 * quoted, so that the text a model edit leaves behind parses again.
 */
class RosGlspNameQuotingTest {

    @TempDir
    Path tempDir;

    private Injector injector;
    private RosModelState state;

    private static final String MSGS = """
            demo_msgs:
              msgs:
                Scan
                  message
                    float32[] ranges
            """;

    private static final String SLASH_PKG = """
            p:
              artifacts:
                cam:
                  node: cam
                  subscribers:
                    "/arm/cmd":
                      type: "demo_msgs/msg/Scan"
                  publishers:
                    "~/state":
                      type: "demo_msgs/msg/Scan"
                  parameters:
                    "align_depth.enable":
                      type: Boolean
                orch:
                  node: orch
                  publishers:
                    "/arm/cmd":
                      type: "demo_msgs/msg/Scan"
                  subscribers:
                    "/arm/state":
                      type: "demo_msgs/msg/Scan"
                  pluginslots:
                    leaves:
                      base: p.Leaf
                      multiple: true
              pluginbases:
                Leaf:
                  class: "p::Leaf"
                  header: "p/leaf.hpp"
                  loader: pluginlib
            """;

    private void open(final Path file) {
        Injector serverInjector = Guice.createInjector(
                new ServerModule().configureDiagramModule(new RosGlspModule()));
        injector = serverInjector.getInstance(ClientSessionManager.class).getOrCreateClientSession(
                new InitializeClientSessionParameters("quoting", RosModelTypes.DIAGRAM_TYPE, Collections.emptyList()))
                .getInjector();
        state = injector.getInstance(RosModelState.class);
        injector.getInstance(SourceModelStorage.class)
                .loadSourceModel(new RequestModelAction(Map.of("sourceUri", file.toUri().toString())));
        injector.getInstance(GModelFactory.class).createGModel();
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    private void exec(final Operation op) {
        OperationHandler handler = injector.getInstance(OperationHandlerRegistry.class)
                .getOperationHandler(op).orElseThrow();
        state.execute(((java.util.Optional<org.eclipse.emf.common.command.Command>) handler.createCommand(op))
                .orElseThrow(() -> new AssertionError("Empty command")));
    }

    private String commit() throws Exception {
        String text = RosAstNodeModelSerializer.computeAndCommit(state).newText;
        assertFalse(state.getXtextResource().orElseThrow().getParseResult().hasSyntaxErrors(), text);
        return text;
    }

    private Path write(final String name, final String text) throws Exception {
        Path file = tempDir.resolve(name);
        Files.writeString(file, text);
        return file;
    }

    @Test
    void newInterfacesAndParametersAreQuotedWhenNeeded() throws Exception {
        write("demo_msgs.ros", MSGS);
        open(write("sl.ros2", "sl:\n  artifacts:\n    drv:\n      node: drv\n"));

        exec(new EditRosPropertyOperation("drv", "addInterface", "/hand/cmd", "demo_msgs/msg/Scan", "pub"));
        commit();
        exec(new EditRosPropertyOperation("drv", "addInterface", "~/state", "demo_msgs/msg/Scan", "pub"));
        commit();
        exec(new EditRosPropertyOperation("drv", "addInterface", "'/pre/quoted'", "demo_msgs/msg/Scan", "pub"));
        commit();
        exec(new EditRosPropertyOperation("drv", "addInterface", "plain_name", "demo_msgs/msg/Scan", "pub"));
        commit();
        for (String param : List.of("align_depth.enable", "type", "e", "true")) {
            exec(new EditRosPropertyOperation("drv", "addParameter", param, "", "Boolean"));
            commit();
        }
        String text = commit();

        assertTrue(text.contains("\"/hand/cmd\":"), text);
        assertTrue(text.contains("\"~/state\":"), text);
        assertTrue(text.contains("\"/pre/quoted\":"), text);
        assertTrue(text.contains(" plain_name:"), text);
        for (String param : List.of("align_depth.enable", "type", "e", "true")) {
            assertTrue(text.contains("\"" + param + "\":"), text);
        }
    }

    @Test
    void membersWithSlashesAndDotsAreFoundByReference() throws Exception {
        write("demo_msgs.ros", MSGS);
        open(write("sl.ros2", "sl:\n  artifacts:\n    drv:\n      node: drv\n"));
        exec(new EditRosPropertyOperation("drv", "addInterface", "/hand/cmd", "demo_msgs/msg/Scan", "pub"));
        exec(new EditRosPropertyOperation("drv", "addParameter", "a.b", "", "Integer"));
        commit();

        exec(new EditRosPropertyOperation("drv./hand/cmd", "qos", "depth", "5", null));
        exec(new EditRosPropertyOperation("drv.a.b", "value", "3"));
        String text = commit();

        assertTrue(text.contains("depth: 5"), text);
        assertTrue(text.contains("value: 3"), text);
    }

    @Test
    void interfaceIsAddedWhenPackageAndArtifactShareAName() throws Exception {
        write("demo_msgs.ros", MSGS);
        open(write("same.ros2", "same:\n  artifacts:\n    same:\n      node: same\n"));

        exec(new EditRosPropertyOperation("same", "addInterface", "status", "demo_msgs/msg/Scan", "pub"));
        exec(new EditRosPropertyOperation("same", "addParameter", "rate", "", "Integer"));
        String text = commit();

        assertTrue(text.contains("status:"), text);
        assertTrue(text.contains("rate:"), text);
    }

    @Test
    void autoConnectWritesQuotedInterfacesAfterTheSlots() throws Exception {
        write("demo_msgs.ros", MSGS);
        write("p.ros2", SLASH_PKG);
        open(write("s.rossystem", """
                s:
                  nodes:
                    left:
                      from: "p.cam"
                    orch:
                      from: "p.orch"
                      slots:
                        leaves: []
                """));

        exec(new ApplyRosAutoConnectOperation(
                List.of("orch::/arm/cmd->left::/arm/cmd", "left::~/state->orch::/arm/state")));
        String text = commit();

        assertTrue(text.contains("- \"/arm/cmd\": "), text);
        assertTrue(text.contains("- \"~/state\": "), text);
        assertTrue(text.indexOf("slots:") < text.lastIndexOf("interfaces:"), text);
        assertEquals(2, state.getRosSystem().orElseThrow().getConnections().size(), text);
    }

    @Test
    void newDottedSystemParameterIsQuoted() throws Exception {
        write("demo_msgs.ros", MSGS);
        write("p.ros2", SLASH_PKG);
        open(write("s.rossystem", "s:\n  nodes:\n    left:\n      from: \"p.cam\"\n"));

        exec(new EditRosPropertyOperation("left", "parameter", "align_depth.enable", "true", "boolean"));
        String text = commit();

        assertTrue(text.contains("- \"align_depth.enable\": "), text);
    }
}
