package org.mazarineblue.horizon.server.ui.plugins;

import org.mazarineblue.horizon.library.plugins.*;
import org.mazarineblue.horizon.library.swing.*;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;

public class ListPluginsConfig {
    private static final int CHAR_WIDTH = 8;

    private Dimension preferredSize;
    private final CloseAction closeAction;
    private final JLabel pluginsLabel = new JLabel("Plugins");
    private final StringsTableModel pluginsModel = new StringsTableModel("Name", "Description");
    private final JTable pluginsTable = new JTable(pluginsModel);
    private final JButton closeButton = new JButton(new AbstractAction("Close") {
        @Override
        public void actionPerformed(ActionEvent e) {
            closeAction.performAction();
        }
    });

    public ListPluginsConfig(CloseAction closeAction) {
        this.closeAction = closeAction;
    }

    public void setPreferredSize(Dimension d) {
        preferredSize = d;
    }

    public Dimension getPreferredSize() {
        return preferredSize;
    }

    public JLabel getPluginsLabel() {
        return pluginsLabel;
    }

    public void fillModel(Plugin[] plugins) {
        addRows(plugins);
        resizeTable();
    }

    private void addRows(Plugin[] plugins) {
        for (Plugin plugin : plugins)
            pluginsModel.addRow(plugin.name(), plugin.description());
    }

    private void resizeTable() {
        for (int i = 0, n = pluginsModel.getColumnCount() - 1; i < n; ++i)
            resizeColumn(i);
    }

    private void resizeColumn(int columnIndex) {
        setColumnWidth(columnIndex, getLargestCellWidth(columnIndex));
    }

    private int getLargestCellWidth(int columnIndex) {
        int width = 0;
        for (int i = 0, n = pluginsModel.getRowCount(); i < n; ++i)
            width = Math.max(width, CHAR_WIDTH * ((String) pluginsModel.getValueAt(i, columnIndex)).length());
        return width;
    }

    private void setColumnWidth(int columnIndex, int width) {
        TableColumn column = pluginsTable.getColumn(pluginsModel.getColumnName(columnIndex));
        column.setMinWidth(width);
        column.setMaxWidth(width);
    }

    public StringsTableModel getPluginsModel() {
        return pluginsModel;
    }

    public JTable getPluginsTable() {
        return pluginsTable;
    }

    public JButton getCloseButton() {
        return closeButton;
    }
}
