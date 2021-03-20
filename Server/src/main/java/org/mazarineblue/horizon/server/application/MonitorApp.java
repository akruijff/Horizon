package org.mazarineblue.horizon.server.application;

import org.mazarineblue.horizon.library.instruction.*;
import org.mazarineblue.horizon.library.plugins.*;
import org.mazarineblue.horizon.library.screenshot.*;
import org.mazarineblue.horizon.library.server.*;
import org.mazarineblue.horizon.server.application.ports.*;
import org.mazarineblue.horizon.server.application.util.*;
import org.mazarineblue.horizon.server.plugins.*;

import java.awt.event.*;
import java.awt.image.*;
import java.io.*;

public class MonitorApp implements Command {
    private final Callback callback;
    private final Connection connection;
    private final PluginRegistry registry;
    private final CanvasManager manager;

    public MonitorApp(Callback callback, Connection connection, PluginRegistry registry, CanvasManager manager) {
        this.callback = callback;
        this.connection = connection;
        this.registry = registry;
        this.manager = manager;
    }

    @Override
    public void execute() {
        try {
            Task task = new Task();
            Task.Settings settings = task.receiveSettings();
            task.setup(settings);
            try {
                while (true) {
                    BufferedImage screenshot = task.receiveScreenshot();
                    if (screenshot == null)
                        break;
                    task.drawOnCanvas(screenshot);
                    Instruction[] instructions = task.convertScreenshotToInstructions(screenshot);
                    task.sendInstructions(instructions);
                }
            } finally {
                task.teardown();
                callback.done();
            }
        } catch (Exception e) {
            callback.exception(e);
        }
    }

    private class Task {
        private final Receive receive;
        private final Send send;
        private String clientName;
        private Plugin plugin;
        private Canvas canvas;

        public Task() {
            receive = new Receive(connection);
            send = new Send(connection);
        }

        public Settings receiveSettings() throws IOException {
            return new Settings();
        }

        public void setup(Settings settings) {
            clientName = connection.clientName();
            plugin = registry.findPlugin(settings.plugin);
            plugin.init(new ServerConfig());
            if (settings.showOnCanvas) {
                canvas = manager.setup(clientName);
                if (plugin instanceof MouseListenerPlugin) {
                    canvas.addMouseListener(new ScalarMouseListener((MouseListener) plugin, canvas.scalar()));
                    canvas.addMouseWheelListener((MouseWheelListener) plugin);
                }
            } else
                canvas = new CanvasDummy();
        }

        public BufferedImage receiveScreenshot() throws IOException {
            return receive.screenshot();
        }

        public void drawOnCanvas(BufferedImage screenshot) {
            canvas.draw(screenshot);
        }

        public Instruction[] convertScreenshotToInstructions(BufferedImage screenshot) {
            return plugin.analyse(Screenshot.create(
                    new BufferedImageScreenshotSource(screenshot)));
        }

        public void sendInstructions(Instruction[] instructions) throws IOException {
            send.instructions(instructions);
        }

        public void teardown() {
            manager.teardown(clientName);
        }

        private class Settings {
            private final String plugin = receive.pluginName();
            private final boolean showOnCanvas = receive.ShowOnCanvas();

            private Settings() throws IOException {
            }
        }
    }
}
