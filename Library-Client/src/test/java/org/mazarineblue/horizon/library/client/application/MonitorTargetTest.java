package org.mazarineblue.horizon.library.client.application;

import org.awaitility.*;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.*;
import org.junit.jupiter.params.provider.*;
import org.mazarineblue.horizon.library.client.application.entities.*;
import org.mazarineblue.horizon.library.client.application.exceptions.*;
import org.mazarineblue.horizon.library.client.application.ports.*;
import org.mazarineblue.horizon.library.client.application.scalars.*;
import org.mazarineblue.horizon.library.client.application.util.*;
import org.mazarineblue.horizon.library.core.*;
import org.mazarineblue.horizon.library.screenshot.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mazarineblue.horizon.library.client.application.util.ConnectionX.*;

@DisplayName("A MonitorTarget")
public class MonitorTargetTest {
    @Test
    @Disabled
    public void xxx() {
        CallbackSpy<Void> callback = new CallbackSpy<>();
        PluginSettings settings = new PluginSettings().setPlugin("plugin");
        Console console = new ConsoleSpy();
        Screenshot screenshot = new AbstractScreenshot(new InMemoryScreenshotSource(new Size(4, 6), i -> i));
        ScreenshotCaptor captor = new ScreenshotCaptorStub(screenshot);
        Scalar scalar = new DummyScalar();
        Connection connection = new ConnectionX(actual -> {
            fail();
            return new String[]{"noop"};
        });
        ExecutorSpy executor = new ExecutorSpy();

        MonitorTarget m = new MonitorTarget(callback, settings, connection, console, captor, scalar, executor);
        m.execute();
        Awaitility.await().until(executor::isInstructionExecuted);
        m.interrupt();
        assertTrue(executor.isInstructionExecuted());
    }

    @Test
    @DisplayName("throws an exception if plugin is not set")
    public void creation_noPlugin() {
        assertThrows(PluginRequired.class, () -> {
            CallbackSpy<Void> callback = new CallbackSpy<>();
            PluginSettings settings = new PluginSettings();
            Console console = new ConsoleSpy();
            Screenshot screenshot = new AbstractScreenshot(new InMemoryScreenshotSource(new Size(4, 6), i -> i));
            ScreenshotCaptor captor = new ScreenshotCaptorStub(screenshot);
            Scalar scalar = new DummyScalar();
            Connection connection = new ConnectionX(THROW_CONNECTION_FAILED, bytes -> new String[]{"unknown"});
            ExecutorSpy executor = new ExecutorSpy();

            new MonitorTarget(callback, settings, connection, console, captor, scalar, executor);
        });
    }

    @Test
    public void execution_connection_failed() {
        CallbackSpy<Void> callback = new CallbackSpy<>();
        PluginSettings settings = new PluginSettings().setPlugin("plugin");
        ConsoleSpy console = new ConsoleSpy();
        Screenshot screenshot = new AbstractScreenshot(new InMemoryScreenshotSource(new Size(4, 6), i -> i));
        ScreenshotCaptor captor = new ScreenshotCaptorStub(screenshot);
        Scalar scalar = new DummyScalar();
        Connection connection = new ConnectionX(THROW_CONNECTION_FAILED, bytes -> new String[]{"unknown"});
        ExecutorSpy executor = new ExecutorSpy();

        MonitorTarget m = new MonitorTarget(callback, settings, connection, console, captor, scalar, executor);
        m.execute();
        Awaitility.await().until(() -> callback.getThrowable() != null);
        m.interrupt();
    }

    @Test
    @DisplayName ("the exception is passed to the callback when a exception is thrown while disconnecting")
    public void execution_disconnected_failed() {
        CallbackSpy<Void> callback = new CallbackSpy<>();
        PluginSettings settings = new PluginSettings().setPlugin("plugin");
        ConsoleSpy console = new ConsoleSpy();
        Screenshot screenshot = new AbstractScreenshot(new InMemoryScreenshotSource(new Size(4, 6), i -> i));
        ScreenshotCaptor captor = new ScreenshotCaptorStub(screenshot);
        Scalar scalar = new DummyScalar();
        Connection connection = new ConnectionX(THROW_DISCONNECTED_FAILED, bytes -> new String[]{"unknown"});
        ExecutorSpy executor = new ExecutorSpy();

        MonitorTarget m = new MonitorTarget(callback, settings, connection, console, captor, scalar, executor);
        m.execute();
        Awaitility.await().until(() -> callback.getThrowable() != null);
        m.interrupt();
    }

    @Test
    public void execution_writing_failed1() {
        CallbackSpy<Void> callback = new CallbackSpy<>();
        PluginSettings settings = new PluginSettings().setPlugin("plugin");
        ConsoleSpy console = new ConsoleSpy();
        Screenshot screenshot = new AbstractScreenshot(new InMemoryScreenshotSource(new Size(4, 6), i -> i));
        ScreenshotCaptor captor = new ScreenshotCaptorStub(screenshot);
        Scalar scalar = new DummyScalar();
        Connection connection = new ConnectionX(bytes -> new String[]{"unknown"});
        ExecutorSpy executor = new ExecutorSpy();

        MonitorTarget m = new MonitorTarget(callback, settings, connection, console, captor, scalar, executor);
        m.execute();
        Awaitility.await().until(() -> console.errors().size() == 1);
        m.interrupt();
        assertTrue(console.errors().size() >= 1);
    }

    @Test
    public void execution_writing_failed2() {
        CallbackSpy<Void> callback = new CallbackSpy<>();
        PluginSettings settings = new PluginSettings().setPlugin("plugin");
        ConsoleSpy console = new ConsoleSpy();
        Screenshot screenshot = new AbstractScreenshot(new InMemoryScreenshotSource(new Size(4, 6), i -> i));
        ScreenshotCaptor captor = new ScreenshotCaptorStub(screenshot);
        Scalar scalar = new DummyScalar();
        Connection connection = new ConnectionX(bytes -> new String[]{"unknown"});
        ExecutorSpy executor = new ExecutorSpy();

        MonitorTarget m = new MonitorTarget(callback, settings, connection, console, captor, scalar, executor);
        m.execute();
        Awaitility.await().until(() -> console.errors().size() == 1);
        m.interrupt();
        assertTrue(console.errors().size() >= 1);
    }

    @Test
    public void execution_writing_failed3() {
        CallbackSpy<Void> callback = new CallbackSpy<>();
        PluginSettings settings = new PluginSettings().setPlugin("plugin");
        ConsoleSpy console = new ConsoleSpy();
        Screenshot screenshot = new AbstractScreenshot(new InMemoryScreenshotSource(new Size(4, 6), i -> i));
        ScreenshotCaptor captor = new ScreenshotCaptorStub(screenshot);
        Scalar scalar = new DummyScalar();
        Connection connection = new ConnectionX(bytes -> new String[]{"unknown"});
        ExecutorSpy executor = new ExecutorSpy();

        MonitorTarget m = new MonitorTarget(callback, settings, connection, console, captor, scalar, executor);
        m.execute();
        Awaitility.await().until(() -> console.errors().size() == 1);
        m.interrupt();
        assertTrue(console.errors().size() >= 1);
    }

    @Test
    public void execution_writing_failed4() {
        CallbackSpy<Void> callback = new CallbackSpy<>();
        PluginSettings settings = new PluginSettings().setPlugin("plugin");
        ConsoleSpy console = new ConsoleSpy();
        Screenshot screenshot = new AbstractScreenshot(new InMemoryScreenshotSource(new Size(4, 6), i -> i));
        ScreenshotCaptor captor = new ScreenshotCaptorStub(screenshot);
        Scalar scalar = new DummyScalar();
        Connection connection = new ConnectionX(bytes -> new String[]{"unknown"});
        ExecutorSpy executor = new ExecutorSpy();

        MonitorTarget m = new MonitorTarget(callback, settings, connection, console, captor, scalar, executor);
        m.execute();
        Awaitility.await().until(() -> console.errors().size() == 1);
        m.interrupt();
        assertTrue(console.errors().size() >= 1);
    }

    @ParameterizedTest
    @CsvSource (delimiter = ';', value = {
            "tap, 10",
            "long press, 10",
            "swipe, 10, 20, 30",
            "pinch, 10, 20, 30, 40, 50, 60, 70",
    })
    public void instructions_too_few_arguments(String instruction) {
        CallbackSpy<Void> callback = new CallbackSpy<>();
        PluginSettings settings = new PluginSettings().setPlugin("plugin");
        ConsoleSpy console = new ConsoleSpy();
        Screenshot screenshot = new AbstractScreenshot(new InMemoryScreenshotSource(new Size(4, 6), i -> i));
        ScreenshotCaptor captor = new ScreenshotCaptorStub(screenshot);
        Scalar scalar = new DummyScalar();
        Connection connection = new ConnectionX(bytes -> new String[]{instruction});
        ExecutorSpy executor = new ExecutorSpy();

        MonitorTarget m = new MonitorTarget(callback, settings, connection, console, captor, scalar, executor);
        m.execute();
        Awaitility.await().until(() -> console.errors().size() == 1);
        m.interrupt();
        assertTrue(console.errors().size() >= 1);
    }

    @ParameterizedTest
    @CsvSource (delimiter = ';', value = {
            "noop",
            "clear",
            "tap, 10, 20",
            "long press, 10, 20",
            "swipe, 10, 20, 30, 40",
            "pinch, 10, 20, 30, 40, 50, 60, 70, 80",
    })
    public void instructions(String instruction) {
        CallbackSpy<Void> callback = new CallbackSpy<>();
        PluginSettings settings = new PluginSettings().setPlugin("plugin");
        Console console = new ConsoleSpy();
        Screenshot screenshot = new AbstractScreenshot(new InMemoryScreenshotSource(new Size(4, 6), i -> i));
        ScreenshotCaptor captor = new ScreenshotCaptorStub(screenshot);
        Scalar scalar = new DummyScalar();
        Connection connection = new ConnectionX(bytes -> new String[]{instruction});
        ExecutorSpy executor = new ExecutorSpy();

        MonitorTarget m = new MonitorTarget(callback, settings, connection, console, captor, scalar, executor);
        m.execute();
        Awaitility.await().until(executor::isInstructionExecuted);
        m.interrupt();
        assertTrue(executor.isInstructionExecuted());
    }

    @ParameterizedTest
    @CsvSource (delimiter = ';', value = {
            "noop",
            "rectangle, 10, 20, 30, 40, 1, 2, 3",
            "filled rectangle, 10, 20, 30, 40, 1, 2, 3, 4",
    })
    public void drawingInstructions(String instruction) {
        CallbackSpy<Void> callback = new CallbackSpy<>();
        PluginSettings settings = new PluginSettings().setPlugin("plugin");
        Console console = new ConsoleSpy();
        Screenshot screenshot = new AbstractScreenshot(new InMemoryScreenshotSource(new Size(4, 6), i -> i));
        ScreenshotCaptor captor = new ScreenshotCaptorStub(screenshot);
        Scalar scalar = new DummyScalar();
        Connection connection = new ConnectionX(bytes -> new String[]{"draw", instruction, "done"});
        ExecutorSpy executor = new ExecutorSpy();

        MonitorTarget m = new MonitorTarget(callback, settings, connection, console, captor, scalar, executor);
        m.execute();
        Awaitility.await().until(executor::isInstructionExecuted);
        m.interrupt();
        assertTrue(executor.isInstructionExecuted());
    }
}
