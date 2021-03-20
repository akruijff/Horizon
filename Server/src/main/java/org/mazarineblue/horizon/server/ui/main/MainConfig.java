package org.mazarineblue.horizon.server.ui.main;

import org.mazarineblue.horizon.library.plugins.*;
import org.mazarineblue.horizon.library.swing.*;
import org.mazarineblue.horizon.library.swing.validators.*;
import org.mazarineblue.horizon.server.ui.plugins.*;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.util.function.*;

import static javax.swing.WindowConstants.*;

public class MainConfig {
    private static final Color ERROR = Color.RED;
    private final Dimension preferredSize;
    private final ServerStarter starter;
    private final ServerStopper stopper;
    private final Supplier<Plugin[]> listPlugins;
    private final JLabel portLabel = new JLabel("Port");
    private final JTextField portTextField = new JTextField("4444");
    private final JLabel connectionsLabel = new JLabel("Connections");
    private final StringsTableModel connectionsModel = new StringsTableModel("Connection", "Time");
    private final JTable connectionsTable = new JTable(connectionsModel);
    private final JButton startButton = new JButton(new AbstractAction("Start") {
        @Override
        public void actionPerformed(ActionEvent e) {
            int port = Integer.parseInt(portTextField.getText());
            if (starter.startServer(port)) {
                startButton.setEnabled(false);
                stopButton.setEnabled(true);
            }
        }
    });
    private final JButton stopButton = new JButton(new AbstractAction("Stop") {
        @Override
        public void actionPerformed(ActionEvent e) {
            if (stopper.stopServer()) {
                startButton.setEnabled(true);
                stopButton.setEnabled(false);
            }
        }
    });
    private final JButton listPluginsButton = new JButton(new AbstractAction("List plugins") {
        private JFrame frame;

        @Override
        public void actionPerformed(ActionEvent e) {
            ListPluginsConfig config = new ListPluginsConfig(() -> frame.dispose());
            config.setPreferredSize(new Dimension(600, 400));
            config.fillModel(listPlugins.get());

            frame = new ListPluginsFrame(config);
            JFrameUtil.show(frame, DISPOSE_ON_CLOSE);
        }
    });

    public MainConfig(ServerStarter starter, ServerStopper stopper, Supplier<Plugin[]> listPlugins) {
        this.starter = starter;
        this.stopper = stopper;
        this.listPlugins = listPlugins;
        this.preferredSize = null;
        portTextField.setInputVerifier(new NumberInputVerifier(ERROR));
        connectionsTable.setModel(connectionsModel);
        startButton.setEnabled(true);
        listPluginsButton.setEnabled(true);
        stopButton.setEnabled(false);
    }

    private MainConfig(ServerStarter starter, ServerStopper stopper, Supplier<Plugin[]> listPlugins, Dimension preferredSize) {
        this.starter = starter;
        this.stopper = stopper;
        this.listPlugins = listPlugins;
        this.preferredSize = preferredSize;
        portTextField.setInputVerifier(new NumberInputVerifier(ERROR));
        connectionsTable.setModel(connectionsModel);
        startButton.setEnabled(true);
        listPluginsButton.setEnabled(true);
        stopButton.setEnabled(false);
    }

    public MainConfig setPreferredSize(Dimension d) {
        return new MainConfig(starter, stopper, listPlugins, d);
    }

    public Dimension getPreferredSize() {
        return preferredSize;
    }

    public JLabel getPortLabel() {
        return portLabel;
    }

    public JTextField getPortTextField() {
        return portTextField;
    }

    public JLabel getConnectionsLabel() {
        return connectionsLabel;
    }

    public StringsTableModel getConnectionsModel() {
        return connectionsModel;
    }

    public JTable getConnectionsTable() {
        TableColumnModel columnModel = connectionsTable.getColumnModel();
        columnModel.getColumn(0).setPreferredWidth(80);
        columnModel.getColumn(1).setPreferredWidth(150);
        columnModel.getColumn(1).setMaxWidth(150);
        return connectionsTable;
    }

    public JButton getStartButton() {
        return startButton;
    }

    public JButton getListPluginsButton() {
        return listPluginsButton;
    }

    public JButton getStopButton() {
        return stopButton;
    }
}
