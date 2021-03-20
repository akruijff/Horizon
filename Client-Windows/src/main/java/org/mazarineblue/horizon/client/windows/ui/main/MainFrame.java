package org.mazarineblue.horizon.client.windows.ui.main;

import org.mazarineblue.horizon.client.windows.application.ports.*;

import javax.swing.*;

public class MainFrame extends JFrame implements UserInterface {
    private final MainPanel content;
    private final JTabbedPane tabbedPane = new JTabbedPane();

    public MainFrame(MainConfig config) {
        super("Horizon");
        super.setPreferredSize(config.getPreferredSize());
        content = new MainPanel(config);
        tabbedPane.addTab("Home", content);
        add(tabbedPane);
    }

    @Override
    public void connect() {
        throw new UnsupportedOperationException();
        // content.connected(name, creationTime);
    }

    @Override
    public void disconnect() {
        throw new UnsupportedOperationException();
        // content.disconnected(name);
    }
}
