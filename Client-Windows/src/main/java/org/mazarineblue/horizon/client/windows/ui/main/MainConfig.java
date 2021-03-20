package org.mazarineblue.horizon.client.windows.ui.main;

import org.mazarineblue.horizon.library.swing.*;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;

public class MainConfig {
    private static final Color ERROR = Color.RED;
    private final Dimension preferredSize;
    private final MyAction getPlugins;
    private final MyAction getTargets;
    private final MyAction action;
    private final MyAction stop;
    private boolean started = false;

    private final JLabel hostLabel = new JLabel("Host");
    private final JTextField hostTextField = new JTextField("localhost");
    private final JLabel portLabel = new JLabel("Port");
    private final JTextField portTextField = new JTextField("4444");
    private final JLabel showOnCanvasLabel = new JLabel("Show on canvas");
    private final JRadioButton showOnCanvasYesRadioButton = new JRadioButton("Yes");
    private final JRadioButton showOnCanvasNoRadioButton = new JRadioButton("No", true);
    {
        ButtonGroup group = new ButtonGroup();
        group.add(showOnCanvasYesRadioButton);
        group.add(showOnCanvasNoRadioButton);
    }
    private final JLabel pluginLabel = new JLabel("Plugin");
    private final ExternalMutableComboBoxModel<String> pluginsModel = new ExternalMutableComboBoxModel<>();
    private final JComboBox<String> pluginsComboBox = new JComboBox<>(pluginsModel);
    private final JLabel targetsLabel = new JLabel("Target");
    private final ExternalMutableComboBoxModel<String> targetsModel = new ExternalMutableComboBoxModel<>();
    private final JComboBox<String> targetsComboBox = new JComboBox<>(targetsModel);

    private final JButton getPluginsButton = new JButton(new AbstractAction("Refresh") {
        @Override
        public void actionPerformed(ActionEvent e) {
            fetchPlugins();
        }
    });
    private final JButton startButton = new JButton(new AbstractAction("Start") {
        @Override
        public void actionPerformed(ActionEvent e) {
            Container container = new Container()
                    .set(Container.HOST, hostTextField.getText())
                    .set(Container.PORT, Integer.parseInt(portTextField.getText()))
                    .set(Container.PLUGIN, pluginsModel.getSelectedItem())
                    .set(Container.TARGET, targetsModel.getSelectedItem())
                    .set(Container.SHOW_ON_CANVAS, showOnCanvasYesRadioButton.isSelected());

            if (action.execute(container)) {
                started = true;
                startButton.setEnabled(false);
                stopButton.setEnabled(true);
            }
        }
    });
    private final JButton stopButton = new JButton(new AbstractAction("Stop") {
        @Override
        public void actionPerformed(ActionEvent e) {
            if (stop.execute(new Container())) {
                started = false;
                startButton.setEnabled(true);
                stopButton.setEnabled(false);
            }
        }
    });

    public MainConfig(MyAction getPlugins, MyAction getTargets, MyAction action, MyAction stop) {
        this(getPlugins, getTargets, action, stop, null);
    }

    private MainConfig(MyAction getPlugins, MyAction getTargets, MyAction action, MyAction stop, Dimension preferredSize) {
        this.getPlugins = getPlugins;
        this.getTargets = getTargets;
        this.action = action;
        this.stop = stop;
        this.preferredSize = preferredSize;
        init();
    }

    private void init() {
        ContentChanged.addToComponent(hostTextField, this::fetchPlugins);
        ContentChanged.addToComponent(portTextField, this::fetchPlugins);
        fetchPlugins();
        fetchTargets();
    }

    private void fetchPlugins() {
        Container container = new Container()
                .set(Container.HOST, hostTextField.getText())
                .set(Container.PORT, Integer.parseInt(portTextField.getText()));
        getPlugins.execute(container);

        String[] values = container.getResult(String[].class);
        pluginsModel.set(values);
        startButton.setEnabled(values.length != 0 && !started);
        stopButton.setEnabled(values.length != 0 && started);
    }

    private void fetchTargets() {
        Container container = new Container();
        getTargets.execute(container);

        String[] values = container.getResult(String[].class);
        targetsModel.set(values);
    }

    public MainConfig setPreferredSize(Dimension d) {
        return new MainConfig(getPlugins, getTargets, action, stop, d);
    }

    public Dimension getPreferredSize() {
        return preferredSize;
    }

    public JLabel getHostLabel() {
        return hostLabel;
    }

    public JTextField getHostTextField() {
        return hostTextField;
    }

    public JLabel getPortLabel() {
        return portLabel;
    }

    public JTextField getPortTextField() {
        return portTextField;
    }

    public JLabel getShowOnCanvasLabel() {
        return showOnCanvasLabel;
    }
    public JPanel getShowOnCanvasPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new FlowLayout(FlowLayout.LEFT));
        panel.setBorder(BorderFactory.createEtchedBorder(EtchedBorder.LOWERED));
        panel.add(showOnCanvasYesRadioButton);
        panel.add(showOnCanvasNoRadioButton);
        return panel;
    }

    public JLabel getPluginLabel() {
        return pluginLabel;
    }

    public JComboBox<String> getPluginsComboBox() {
        return pluginsComboBox;
    }

    public JLabel getTargetsLabel() {
        return targetsLabel;
    }

    public JComboBox<String> getTargetsComboBox() {
        return targetsComboBox;
    }

    public JButton getStartButton() {
        return startButton;
    }

    public JButton getPluginsButton() {
        return getPluginsButton;
    }

    public JButton getStopButton() {
        return stopButton;
    }
}
