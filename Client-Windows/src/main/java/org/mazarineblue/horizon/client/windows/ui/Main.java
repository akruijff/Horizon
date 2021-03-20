package org.mazarineblue.horizon.client.windows.ui;

import org.awaitility.*;
import org.mazarineblue.horizon.client.windows.application.*;
import org.mazarineblue.horizon.client.windows.application.executor.*;
import org.mazarineblue.horizon.client.windows.screenshots.captor.*;
import org.mazarineblue.horizon.client.windows.ui.main.Container;
import org.mazarineblue.horizon.client.windows.ui.main.*;
import org.mazarineblue.horizon.library.client.application.*;
import org.mazarineblue.horizon.library.client.application.consoles.*;
import org.mazarineblue.horizon.library.client.application.entities.*;
import org.mazarineblue.horizon.library.client.application.ports.*;
import org.mazarineblue.horizon.library.client.application.scalars.*;
import org.mazarineblue.horizon.library.client.application.util.*;
import org.mazarineblue.horizon.library.client.connection.*;
import org.mazarineblue.horizon.library.swing.*;

import javax.swing.*;
import java.awt.*;
import java.time.*;
import java.util.*;

import static javax.swing.JOptionPane.ERROR_MESSAGE;
import static javax.swing.WindowConstants.*;

public class Main {

    public static final int TIMEOUT = 10_000;

    public static void main(String[] args) {
        new Main();
    }

    public Main() {
        MainConfig config = new MainConfig(this::fetchPluginNames, this::fetchTargetNames, this::start, this::stop)
                .setPreferredSize(getPreferredSize());
        MainFrame presenter = new MainFrame(config);
        JFrameUtil.show(presenter, EXIT_ON_CLOSE);
    }

    private Dimension getPreferredSize() {
        return new Dimension(400, 270);
    }

    private boolean fetchPluginNames(Container container) {
        String host = container.getString(Container.HOST);
        int port = container.getInt(Container.PORT);

        ValueCallback<String[]> callback = new ValueCallback<>(String[].class);
        Connection connection = new ConnectionToServer(host, port);
        new FetchPluginNames(callback, connection).execute();
        container.setResult(Awaitility.await()
                .timeout(Duration.ofMillis(TIMEOUT))
                .until(callback::get, Objects::nonNull));
        return true;
    }

    private boolean fetchTargetNames(Container container) {
        ValueCallback<String[]> callback = new ValueCallback<>(String[].class);
        new FetchTargetNames(callback).execute();
        container.setResult(Awaitility.await()
                .timeout(Duration.ofMillis(TIMEOUT))
                .until(callback::get, Objects::nonNull));
        return true;
    }

    BackgroundCommand command;

    private boolean start(Container container) {
        String host = container.getString(Container.HOST);
        int port = container.getInt(Container.PORT);
        String plugin = container.getString(Container.PLUGIN);
        String target = container.getString(Container.TARGET);
        boolean showOnCanvas = container.getBoolean(Container.SHOW_ON_CANVAS);

        Command.Callback<Void> callback = new ValueCallback<>(Void.class);
        try {
            PluginSettings settings = new PluginSettings()
                    .setPlugin(plugin)
                    .setShowOnCanvas(showOnCanvas);
            ScreenshotCaptor captor = new ScreenshotCaptorImpl(target);
            Connection connection = new ConnectionToServer(host, port);
            Executor executor = new WindowsExecutor();
            Scalar scalar = new DummyScalar();
            Console console = new DummyConsole();

            command = new MonitorTarget(callback, settings, connection, console, captor, scalar, executor);
            command.execute();
            return true;
        } catch(Exception e) {
            callback.exception(e);
            return false;
        }
    }

    private boolean stop(Container container) {
        command.interrupt();
        command = null;
        return true;
    }
}
