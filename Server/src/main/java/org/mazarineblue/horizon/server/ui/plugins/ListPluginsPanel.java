package org.mazarineblue.horizon.server.ui.plugins;

import org.mazarineblue.horizon.library.swing.*;

import javax.swing.*;
import java.awt.*;

import static java.awt.GridBagConstraints.*;

public class ListPluginsPanel extends JPanel {
    public ListPluginsPanel(ListPluginsConfig config) {
        super(new GridBagLayout());
        setup(config);
    }

    private void setup(ListPluginsConfig config) {
        ConstructorHelper helper = new ConstructorHelper.WithoutLabel(this);
        helper.addRow(BOTH, config.getPluginsLabel(), new JScrollPane(config.getPluginsTable()));
        helper.addButton(config.getCloseButton());
    }
}
