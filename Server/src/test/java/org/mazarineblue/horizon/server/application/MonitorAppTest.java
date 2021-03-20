package org.mazarineblue.horizon.server.application;

import org.junit.jupiter.api.*;
import org.mazarineblue.horizon.library.instruction.*;
import org.mazarineblue.horizon.library.plugins.*;
import org.mazarineblue.horizon.server.application.ports.*;
import org.mazarineblue.horizon.server.application.util.*;
import org.mazarineblue.horizon.server.plugins.*;

import java.awt.image.*;
import java.io.*;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName ("The MonitorApp command")
public class MonitorAppTest {
    @Nested
    @DisplayName ("passes any exceptions to the callback")
    public class PassesExceptions {
        @Test
        @DisplayName ("from the connection")
        public void exceptionsByConnection() {
            CallbackSpy callback = new CallbackSpy();
            Connection connection = new ConnectionThrowsExceptionStub();
            new MonitorApp(callback, connection, null, null).execute();

            assertFalse(callback.isDone());
            assertEquals(RuntimeException.class, callback.getException().getClass());
        }

        @Test
        @DisplayName ("from the registry")
        public void exceptionsByRegistry() {
            CallbackSpy callback = new CallbackSpy();
            Connection connection = new ConnectionMock();
            PluginRegistry registry = new PluginRegistryThrowsExceptionStub();
            new MonitorApp(callback, connection, registry, null).execute();

            assertFalse(callback.isDone());
            assertEquals(RuntimeException.class, callback.getException().getClass());
        }

        @Test
        @DisplayName ("from the plugin")
        public void exceptionsByPlugin() {
            CallbackSpy callback = new CallbackSpy();
            Connection connection = new ConnectionMock(new BufferedImage(1, 1, BufferedImage.TYPE_INT_ARGB));
            Plugin plugin = new PluginThrowsExceptionStub();
            PluginRegistry registry = new PluginRegistryStub(plugin);
            CanvasManager manager = new CanvasManagerStub(new CanvasDummy());
            new MonitorApp(callback, connection, registry, manager).execute();

            assertTrue(callback.isDone());
            assertEquals(RuntimeException.class, callback.getException().getClass());
        }
    }

    @Nested
    @DisplayName ("aborts when the connection is corrupt")
    public class CorruptConnection {
        @Test
        @DisplayName ("when receiving screenshot")
        public void whenReceivingScreenshot() {
            CallbackSpy callback = new CallbackSpy();
            Connection connection = new ConnectionMock();
            Plugin plugin = new PluginFake();
            PluginRegistry registry = new PluginRegistryStub(plugin);
            CanvasManager manager = new CanvasManagerStub(new CanvasDummy());
            new MonitorApp(callback, connection, registry, manager).execute();

            assertTrue(callback.isDone());
            assertEquals(IOException.class, callback.getException().getClass());
        }

        @Test
        @DisplayName ("when sending instructions")
        public void whenSendingInstruction() {
            CallbackSpy callback = new CallbackSpy();
            Connection connection = new ConnectionMock(new BufferedImage(1, 1, BufferedImage.TYPE_INT_ARGB));
            PluginFake plugin = new PluginFake(new Instruction[0]);
            PluginRegistry registry = new PluginRegistryStub(plugin);
            CanvasManager manager = new CanvasManagerStub(new CanvasDummy());
            new MonitorApp(callback, connection, registry, manager).execute();

            assertTrue(callback.isDone());
            assertEquals(IOException.class, callback.getException().getClass());
        }

        @Test
        @DisplayName ("after sending instructions")
        public void afterInstruction() {
            CallbackSpy callback = new CallbackSpy();
            Connection connection = new ConnectionMock(
                    new BufferedImage(1, 1, BufferedImage.TYPE_INT_ARGB),
                    Instruction.noop());
            Plugin plugin = new PluginFake(new Instruction[]{Instruction.noop()});
            PluginRegistry registry = new PluginRegistryStub(plugin);
            CanvasManager manager = new CanvasManagerStub(new CanvasDummy());
            new MonitorApp(callback, connection, registry, manager).execute();

            assertTrue(callback.isDone());
            assertEquals(IOException.class, callback.getException().getClass());
        }
    }

    @Nested
    @DisplayName ("when receiving a null screenshot")
    public class X {
        private CanvasSpy canvas;
        private MonitorApp monitorApp;

        @BeforeEach
        public void setup() {
            CallbackSpy callback = new CallbackSpy();
            Connection connection = new ConnectionMock(new BufferedImage[]{null});
            PluginFake plugin = new PluginFake(new Instruction[0]);
            PluginRegistry registry = new PluginRegistryStub(plugin);
            canvas = new CanvasSpy();
            CanvasManager manager = new CanvasManagerStub(canvas);
            monitorApp = new MonitorApp(callback, connection, registry, manager);
        }

        @AfterEach
        public void teardown() {
            canvas = null;
            monitorApp = null;
        }

        @Test
        @DisplayName ("then do not call draw")
        public void draw() {
            monitorApp.execute();
            assertEquals(0, canvas.drawCalledCount());
        }
    }

    @Nested
    @DisplayName ("when using any plugin other than MouseListenerPlugin)")
    public class UsingAnyOtherPlugin {
        private CanvasSpy canvas;
        private MonitorApp monitorApp;

        @BeforeEach
        public void setup() {
            CallbackSpy callback = new CallbackSpy();
            Connection connection = new ConnectionMock(
                    new BufferedImage(1, 1, BufferedImage.TYPE_INT_ARGB));
            PluginFake plugin = new PluginFake(new Instruction[0]);
            PluginRegistry registry = new PluginRegistryStub(plugin);
            canvas = new CanvasSpy();
            CanvasManager manager = new CanvasManagerStub(canvas);
            monitorApp = new MonitorApp(callback, connection, registry, manager);
        }

        @AfterEach
        public void teardown() {
            canvas = null;
            monitorApp = null;
        }

        @Test
        @DisplayName ("then do not call scalar and mouse listeners")
        public void mouseListeners() {
            monitorApp.execute();
            assertEquals(0, canvas.scalarCalledCount());
            assertEquals(0, canvas.addMouseListenerCalledCount());
            assertEquals(0, canvas.addMouseListenerCalledCount());
        }

        @Test
        @DisplayName ("then call draw")
        public void draw() {
            monitorApp.execute();
            assertEquals(1, canvas.drawCalledCount());
        }
    }

    @Nested
    @DisplayName ("when using the MouseListenerPlugin")
    public class UsingMouseListenerPlugin {
        private CanvasSpy canvas;
        private MonitorApp monitorApp;

        @BeforeEach
        public void setup() {
            CallbackSpy callback = new CallbackSpy();
            Connection connection = new ConnectionMock(
                    new BufferedImage(1, 1, BufferedImage.TYPE_INT_ARGB));
            Plugin plugin = new MouseListenerPlugin();
            PluginRegistry registry = new PluginRegistryStub(plugin);
            canvas = new CanvasSpy();
            CanvasManager manager = new CanvasManagerStub(canvas);
            monitorApp = new MonitorApp(callback, connection, registry, manager);
        }

        @AfterEach
        public void teardown() {
            canvas = null;
            monitorApp = null;
        }

        @Test
        @DisplayName ("then call scalar and mouse listeners")
        public void mouseListeners() {
            monitorApp.execute();
            assertEquals(1, canvas.scalarCalledCount());
            assertEquals(1, canvas.addMouseListenerCalledCount());
            assertEquals(1, canvas.addMouseListenerCalledCount());
        }

        @Test
        @DisplayName ("then call draw")
        public void draw() {
            monitorApp.execute();
            assertEquals(1, canvas.drawCalledCount());
        }
    }
}
