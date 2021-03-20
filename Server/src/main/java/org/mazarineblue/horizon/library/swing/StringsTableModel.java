package org.mazarineblue.horizon.library.swing;

import javax.swing.table.*;
import java.util.*;

public class StringsTableModel extends AbstractTableModel {
    private final String[] headers;
    private final List<Row> list = new ArrayList<>();

    public StringsTableModel(String... headers) {
        this.headers = headers;
    }

    @Override
    public String getColumnName(int column) {
        return column < headers.length
                ? headers[column]
                : super.getColumnName(column);
    }

    @Override
    public int getRowCount() {
        return list.size();
    }

    @Override
    public int getColumnCount() {
        return headers.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        return list.get(rowIndex).get(columnIndex);
    }

    public void addRow(String identifier, String... arr) {
        list.add(new Row(identifier, arr));
    }

    public void removeRow(String identifier) {
        list.remove(new Row(identifier));
    }

    public int indexOf(String identifier) {
        return list.indexOf(new Row(identifier));
    }

    public int rows() {
        return list.size();
    }

    private static class Row {
        private final String identifier;
        private final String[] data;

        public Row(String identifier, String... arr) {
            data = new String[arr.length + 1];
            data[0] = this.identifier = identifier;
            for (int i = 0, n = arr.length; i < n; ++i)
                data[i + 1] = arr[i];
        }

        public Object get(int columnIndex) {
            return data[columnIndex];
        }

        @Override
        public boolean equals(Object obj) {
            return this == obj || obj != null && getClass() == obj.getClass()
                    && Objects.equals(identifier, ((Row) obj).identifier);
        }

        @Override
        public int hashCode() {
            return Objects.hash(identifier);
        }
    }
}
