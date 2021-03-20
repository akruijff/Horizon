package org.mazarineblue.horizon.client.windows.ui.main;

import org.mazarineblue.horizon.library.swing.*;

import javax.swing.*;
import java.awt.*;

import static java.awt.GridBagConstraints.*;

class MainPanel extends JPanel {
    public MainPanel(MainConfig config) {
        super(new GridBagLayout());
        setup(config);
    }

    private void setup(MainConfig config) {
        ConstructorHelper helper = new ConstructorHelper.WithLabel(this);
        helper.addRow(HORIZONTAL, config.getHostLabel(), config.getHostTextField());
        helper.addRow(HORIZONTAL, config.getPortLabel(), config.getPortTextField());
        helper.addRow(HORIZONTAL, config.getShowOnCanvasLabel(), config.getShowOnCanvasPanel());
        helper.addRow(HORIZONTAL, config.getPluginLabel(), config.getPluginsComboBox());
        helper.addRow(HORIZONTAL, config.getTargetsLabel(), config.getTargetsComboBox());
        helper.addButton(config.getStartButton());
        helper.addButton(config.getPluginsButton());
        helper.addButton(config.getStopButton());
    }
}
