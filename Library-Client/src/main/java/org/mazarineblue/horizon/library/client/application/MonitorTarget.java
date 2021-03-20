package org.mazarineblue.horizon.library.client.application;

import org.mazarineblue.horizon.library.client.application.entities.*;
import org.mazarineblue.horizon.library.client.application.exceptions.*;
import org.mazarineblue.horizon.library.client.application.ports.*;
import org.mazarineblue.horizon.library.client.application.util.*;
import org.mazarineblue.horizon.library.screenshot.*;

import java.util.*;
import java.util.function.*;

public class MonitorTarget extends BackgroundCommand implements Command {
    private final Callback<Void> callback;
    private final PluginSettings settings;
    private final Connection connection;
    private final Console console;
    private final ScreenshotCaptor captor;
    private final Scalar scalar;
    private final Executor executor;
    private final List<Figure> figures = new ArrayList<>();
    private Map<String, Consumer<Instruction>> map;
    private int taskNr = 0;

    public MonitorTarget(
            Callback<Void> callback,
            PluginSettings settings,
            Connection connection,
            Console console,
            ScreenshotCaptor captor,
            Scalar scalar,
            Executor executor) {
        this.connection = connection;
        this.callback = callback;
        this.settings = settings;
        this.console = console;
        this.captor = captor;
        this.scalar = scalar;
        this.executor = executor;
        connection.check();
        settings.check();
        captor.check();
        createToMainInstructionSet();
    }

    @Override
    protected void doInBackground() {
        try {
            connection.connect();
            try {
                doTask();
                connection.disconnect();
                callback.done(null);
            } catch (CommunicationFailed e) {
                connection.disconnect();
                throw e;
            }
        } catch (Exception e) {
            callback.exception(e);
        }
    }

    private void doTask() throws CommunicationFailed {
        try {
            connection.monitor();
            connection.settings(settings);
            while (!Thread.interrupted())
                monitorApp();
        } catch (Exception e) {
            throw new CommunicationFailed(e);
        }
    }

    private void monitorApp() throws Exception {
        try {
            console.info(Integer.toString(++taskNr));
            Screenshot original = captor.takeScreenshot();
            Screenshot scaled = scalar.scale(original);
            int[] pixels = scaled.allPixels();
            for (String instr : connection.analyseScreenshot(pixels))
                execute(new Instruction(scalar, instr));
        } catch (Exception e) {
            console.error(e.getMessage());
            throw e;
        }
    }

    void execute(Instruction instruction) throws UnsupportedInstruction, TooFewArguments {
        Consumer<Instruction> consumer = map.get(instruction.keyword());
        if (consumer == null)
            throw new UnsupportedInstruction(instruction);
        try {
            consumer.accept(instruction);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw new TooFewArguments(e);
        }
    }

    private void switchToMainInstructionSet() {
        if (!figures.isEmpty()) {
            executor.draw(figures);
            figures.clear();
        }
        createToMainInstructionSet();
    }

    private void createToMainInstructionSet() {
        map = new HashMap<>();
        map.put("noop", instruction -> executor.noop());
        map.put("tap", instruction -> executor.tap(instruction.point(0)));
        map.put("long press", instruction -> executor.longPress(instruction.point(0)));
        map.put("swipe", instruction -> executor.swipe(instruction.swipe(0)));
        map.put("pinch", instruction -> executor.pinch(instruction.swipe(0), instruction.swipe(4)));
        map.put("clear", instruction -> executor.clear());
        map.put("draw", instruction -> switchToDrawingInstructionSet());
    }

    private void switchToDrawingInstructionSet() {
        map = new HashMap<>();
        map.put("noop", instruction -> executor.noop());
        map.put("rectangle", instruction -> figures.add(instruction.rectangle(0)));
        map.put("filled rectangle", instruction -> figures.add(instruction.filledRectangle(0)));
        map.put("done", instruction -> switchToMainInstructionSet());
    }
}
