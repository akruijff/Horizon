package org.mazarineblue.horizon.server.ui.plugins;

import javax.swing.*;
import java.awt.*;

public class ListPluginsFrame extends JFrame {
    public ListPluginsFrame(ListPluginsConfig config) throws HeadlessException {
        super("Plugins");
        super.setPreferredSize(config.getPreferredSize());
        add(new ListPluginsPanel(config));
    }
}
