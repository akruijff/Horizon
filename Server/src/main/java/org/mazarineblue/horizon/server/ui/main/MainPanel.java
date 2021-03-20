package org.mazarineblue.horizon.server.ui.main;

import org.mazarineblue.horizon.library.swing.*;

import javax.swing.*;
import java.awt.*;
import java.time.*;
import java.time.format.*;

import static java.awt.GridBagConstraints.*;

class MainPanel extends JPanel {
    private final StringsTableModel connections;

    public MainPanel(MainConfig config) {
        super(new GridBagLayout());
        setup(config);
        connections = config.getConnectionsModel();
    }

    private void setup(MainConfig config) {
        ConstructorHelper helper = new ConstructorHelper.WithLabel(this);
        helper.addRow(HORIZONTAL, config.getPortLabel(), config.getPortTextField());
        helper.addRow(BOTH, config.getConnectionsLabel(), new JScrollPane(config.getConnectionsTable()));
        helper.addButton(config.getStartButton());
        helper.addButton(config.getListPluginsButton());
        helper.addButton(config.getStopButton());
    }

    public void connected(String identifier, LocalDateTime creationTime) {
        int i = connections.rows() - 1;
        connections.addRow(identifier, creationTime.format(DateTimeFormatter.ofLocalizedDateTime(FormatStyle.MEDIUM)));
        connections.fireTableRowsInserted(i, i);
    }

    public void disconnected(String identifier) {
        int i = connections.indexOf(identifier);
        connections.removeRow(identifier);
        connections.fireTableRowsDeleted(i, i);
    }
}
