package org.mazarineblue.horizon.client.android.application;

import org.junit.*;
import org.junit.runner.*;
import org.mazarineblue.horizon.client.android.screenshots.captor.*;
import org.mazarineblue.horizon.library.client.application.*;
import org.mazarineblue.horizon.library.client.application.consoles.*;
import org.mazarineblue.horizon.library.client.application.entities.*;
import org.mazarineblue.horizon.library.client.application.exceptions.*;
import org.mazarineblue.horizon.library.client.application.ports.*;
import org.mazarineblue.horizon.library.client.application.scalars.DummyScalar;
import org.mazarineblue.horizon.library.client.application.util.*;
import org.mazarineblue.horizon.library.core.*;
import org.mazarineblue.horizon.library.instruction.*;
import org.robolectric.*;

import java.util.*;

import static java.util.Arrays.*;
import static java.util.Collections.*;
import static org.awaitility.Awaitility.*;
import static org.junit.Assert.*;

// https://pspdfkit.com/blog/2018/rendering-tests-using-robolectric/

@RunWith (RobolectricTestRunner.class)
public class MonitorAppTest {
    private CallbackSpy<Void> callback;
    private PluginSettings settings;
    private ScreenshotCaptor captor;
    private Scalar scalar;
    private ExecutorSpy executor;
    private Console console;

    @Before
    public void setup() {
        callback = new CallbackSpy<>();
        settings = new PluginSettings().setPlugin("plugin");
        captor = new ScreenshotCaptorStub(new BitmapScreenshot(4, 6));
        scalar = new DummyScalar();
        executor = new ExecutorSpy();
        console = new DummyConsole();
    }

    @After
    public void teardown() {
        callback = null;
        settings = null;
        scalar = null;
        executor = null;
    }

    private static void assertNoExceptionIsThrown(CallbackSpy<Void> callback, BackgroundCommand cmd) {
        cmd.interrupt();
        await().until(callback::isDone);
        assertNull(callback.getThrowable());
    }

    private static void assertExceptionThrownIs(CallbackSpy<Void> callback, Class<? extends Exception> exceptionThrown) {
        assertFalse(callback.isDone());
        assertEquals(exceptionThrown, callback.getThrowable().getClass());
    }

    @Test
    public void A_screenshot_is_send_to_the_connection_as_bytes() {
        ConnectionSpy connection = new ConnectionSpy();
        BackgroundCommand cmd = new MonitorApp(callback, settings, captor, connection, null, scalar, console);
        cmd.execute();

        await().until(() -> connection.getAnalyseScreenshot() != null);
        assertNoExceptionIsThrown(callback, cmd);
    }

    @Test
    public void An_unsupported_instruction_causes_an_exception() {
        Connection connection = new ConnectionStub(new String[]{"Unsupported instruction"});
        BackgroundCommand cmd = new MonitorApp(callback, settings, captor, connection, executor, scalar, console);
        cmd.execute();

        await().until(() -> callback.getThrowable() != null);
        assertExceptionThrownIs(callback, UnsupportedInstruction.class);
    }

    @Test
    public void An_thrown_exception_by_an_instruction_is_caught_by_the_callback() {
        Connection connection = new ConnectionStub(new String[]{"noop"});
        Executor executor = new ExceptionThrowingExecutor(UnsupportedOperationException::new);
        BackgroundCommand cmd = new MonitorApp(callback, settings, captor, connection, executor, scalar, console);
        cmd.execute();

        await().until(() -> callback.getThrowable() != null);
        assertExceptionThrownIs(callback, UnsupportedOperationException.class);
    }

    @Test
    public void The_noop_instruction_exists() {
        Connection connection = new ConnectionStub(new String[]{"noop"});
        BackgroundCommand cmd = new MonitorApp(callback, settings, captor, connection, executor, scalar, console);
        cmd.execute();

        await().until(executor::isNoop);
        assertNoExceptionIsThrown(callback, cmd);
    }

    @Test
    public void The_tap_instruction_requires_two_arguments() {
        Connection connection = new ConnectionStub(new String[]{"tap, 1"});
        BackgroundCommand cmd = new MonitorApp(callback, settings, captor, connection, executor, scalar, console);
        cmd.execute();

        await().until(() -> callback.getThrowable() != null);
        assertExceptionThrownIs(callback, TooFewArguments.class);
    }

    @Test
    public void The_tap_instruction_exists() {
        Connection connection = new ConnectionStub(new String[]{"tap, 1, 2"});
        BackgroundCommand cmd = new MonitorApp(callback, settings, captor, connection, executor, scalar, console);
        cmd.execute();

        await().until(() -> executor.getPoint() != null);
        assertEquals(new Point(1,2), executor.getPoint());
        assertNoExceptionIsThrown(callback, cmd);
    }

    @Test
    public void The_long_press_instruction_requires_two_arguments() {
        Connection connection = new ConnectionStub(new String[]{"long press, 1"});
        BackgroundCommand cmd = new MonitorApp(callback, settings, captor, connection, executor, scalar, console);
        cmd.execute();

        await().until(() -> callback.getThrowable() != null);
        assertExceptionThrownIs(callback, TooFewArguments.class);
    }

    @Test
    public void The_long_press_instruction_exists() {
        Connection connection = new ConnectionStub(new String[]{"long press, 1, 2"});
        BackgroundCommand cmd = new MonitorApp(callback, settings, captor, connection, executor, scalar, console);
        cmd.execute();

        await().until(() -> executor.getPoint() != null);
        assertEquals(new Point(1,2), executor.getPoint());
        assertNoExceptionIsThrown(callback, cmd);
    }

    @Test
    public void The_swipe_instruction_requires_four_arguments() {
        Connection connection = new ConnectionStub(new String[]{"swipe, 1, 2, 3"});
        BackgroundCommand cmd = new MonitorApp(callback, settings, captor, connection, executor, scalar, console);
        cmd.execute();

        await().until(() -> callback.getThrowable() != null);
        assertExceptionThrownIs(callback, TooFewArguments.class);
    }

    @Test
    public void The_swipe_instruction_exists() {
        Connection connection = new ConnectionStub(new String[]{"swipe, 1, 2, 3, 4"});
        BackgroundCommand cmd = new MonitorApp(callback, settings, captor, connection, executor, scalar, console);
        cmd.execute();

        await().until(() -> executor.getSwipe() != null);
        assertEquals(new Swipe(new Point(1,2), new Point(3, 4)), executor.getSwipe());
        assertNoExceptionIsThrown(callback, cmd);
    }

    @Test
    public void The_pinch_instruction_requires_eight_arguments() {
        Connection connection = new ConnectionStub(new String[]{"pinch, 1, 2, 3, 4, 5, 6, 7"});
        BackgroundCommand cmd = new MonitorApp(callback, settings, captor, connection, executor, scalar, console);
        cmd.execute();

        await().until(() -> callback.getThrowable() != null);
        assertExceptionThrownIs(callback, TooFewArguments.class);
    }

    @Test
    public void The_pinch_instruction_exists() {
        Connection connection = new ConnectionStub(new String[]{"pinch, 1, 2, 3, 4, 5, 6, 7, 8"});
        BackgroundCommand cmd = new MonitorApp(callback, settings, captor, connection, executor, scalar, console);
        cmd.execute();

        await().until(() -> executor.getSwipe() != null);
        await().until(() -> executor.getSwipe2() != null);
        assertEquals(new Swipe(new Point(1,2), new Point(3, 4)), executor.getSwipe());
        assertEquals(new Swipe(new Point(5,6), new Point(7, 8)), executor.getSwipe2());
        assertNoExceptionIsThrown(callback, cmd);
    }

    @Test
    public void The_draw_noop_instruction_exists() {
        Connection connection = new ConnectionStub(new String[]{"draw", "noop", "done"});
        BackgroundCommand cmd = new MonitorApp(callback, settings, captor, connection, executor, scalar, console);
        cmd.execute();

        await().until(executor::isNoop);
        assertNoExceptionIsThrown(callback, cmd);
    }

    @Test
    public void The_draw_rectangle_instruction_called_once_results_in_draw_being_called_with_one_figure() {
        Connection connection = new ConnectionStub(new String[]{"draw", "rectangle, 1, 2, 3, 4, 5, 6", "done"});
        BackgroundCommand cmd = new MonitorApp(callback, settings, captor, connection, executor, scalar, console);
        cmd.execute();

        await().until(() -> executor.getFigures() != null);
        Rectangle rectangle = new Rectangle(new Point(1, 2), new Size(3, 4));
        List<Figure> expected = singletonList(new RectangleFigure(rectangle, 5, 6));
        assertEquals(expected, executor.getFigures());
        assertNoExceptionIsThrown(callback, cmd);
    }

    @Test
    public void The_draw_rectangle_instruction_called_twice_results_in_draw_being_called_with_two_figures() {
        Connection connection = new ConnectionStub(new String[]{
                "draw",
                "rectangle, 1, 2, 3, 4, 5, 6",
                "rectangle, 7, 8, 9, 10, 11, 12",
                "done"});
        BackgroundCommand cmd = new MonitorApp(callback, settings, captor, connection, executor, scalar, console);
        cmd.execute();

        await().until(() -> executor.getFigures() != null);
        Rectangle r1 = new Rectangle(new Point(1, 2), new Size(3, 4));
        Rectangle r2 = new Rectangle(new Point(7, 8), new Size(9, 10));
        List<Figure> expected = asList(
                new RectangleFigure(r1, 5, 6),
                new RectangleFigure(r2, 11, 12));
        assertEquals(expected, executor.getFigures());
        assertNoExceptionIsThrown(callback, cmd);
    }

    @Test
    public void The_clear_instruction_exists() {
        Connection connection = new ConnectionStub(new String[]{"clear"});
        BackgroundCommand cmd = new MonitorApp(callback, settings, captor, connection, executor, scalar, console);
        cmd.execute();

        await().until(executor::isClear);
        assertTrue(executor.isClear());
        assertNoExceptionIsThrown(callback, cmd);
    }
}
