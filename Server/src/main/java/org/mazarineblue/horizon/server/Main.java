package org.mazarineblue.horizon.server;

import org.mazarineblue.horizon.library.plugins.*;
import org.mazarineblue.horizon.library.swing.*;
import org.mazarineblue.horizon.server.application.*;
import org.mazarineblue.horizon.server.application.ports.*;
import org.mazarineblue.horizon.server.connection.*;
import org.mazarineblue.horizon.server.plugins.registry.*;
import org.mazarineblue.horizon.server.ui.main.*;

import javax.swing.*;
import java.awt.*;

import static javax.swing.WindowConstants.*;

public class Main {
    public static void main(String[] args) {
        new Main();
    }

    private final Server server;

    public Main() {
        MainConfig config = new MainConfig(this::startServer, this::stopServer, this::listPlugins)
                .setPreferredSize(getPreferredSize());
        MainFrame presenter = new MainFrame(config);
        server = createServer(presenter);
        JFrameUtil.show(presenter, EXIT_ON_CLOSE);
    }

    private Dimension getPreferredSize() {
        Toolkit toolkit = Toolkit.getDefaultToolkit();
        int height = toolkit.getScreenSize().height - 100;
        return new Dimension(height * 720 / 1280, height);
    }

    private Server createServer(UserInterface userInterface) {
        PluginRegistry registry = new PluginRegistryImpl();
        return new ServerHandler(new ConnectionProtocolRunnable(AlertCallback.singleton(), userInterface, registry));
    }

    private boolean startServer(int port) {
        new StartServer(AlertCallback.singleton(), server, port).execute();
        return true;
    }

    private boolean stopServer() {
        new StopServer(AlertCallback.singleton(), server).execute();
        return true;
    }

    private Plugin[] listPlugins() {
        return new PluginRegistryImpl().listPlugins();
    }

    private static class AlertCallback implements Command.Callback {
        private static AlertCallback singleton;

        static Command.Callback singleton() {
            if (singleton == null)
                singleton = new AlertCallback();
            return singleton;
        }

        @Override
        public void done() {
        }

        @Override
        public void exception(Throwable e) {
            String msg = "Exception '" + e.getClass() + "' thrown with message: " + e.getMessage();
            JOptionPane.showMessageDialog(null, msg);
        }
    }
}
