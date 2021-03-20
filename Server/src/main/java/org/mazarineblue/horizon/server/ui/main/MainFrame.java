package org.mazarineblue.horizon.server.ui.main;

import org.mazarineblue.horizon.server.application.ports.*;

import javax.swing.*;
import java.time.*;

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
    public void connected(String name, LocalDateTime creationTime) {
        content.connected(name, creationTime);
    }

    @Override
    public void disconnected(String name) {
        content.disconnected(name);
    }

    @Override
    public Canvas setup(String name) {
        var panel = new CanvasPanel();
        tabbedPane.addTab(name, panel);
        return panel;
    }

    @Override
    public void teardown(String name) {
        int index = tabbedPane.indexOfTab(name);
        if (index >= 0)
            tabbedPane.removeTabAt(index);
    }
}
