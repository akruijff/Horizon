package org.mazarineblue.horizon.lib.grid;

import java.lang.reflect.*;
import java.util.*;

public class GridImpl<H extends Header, C> implements Grid<H, C> {
    public static final String NEWLINE = System.getProperty("line.separator");
    private final int width;
    private final int height;
    private final H[] columnHeaders;
    private final H[] rowHeaders;
    private final C[] cells;

    protected GridImpl(int width, int height, H initialHeaderValue, C initialCellValue) {
        if (width <= 0 || height <= 0)
            throw new IllegalArgumentException();
        this.width = width;
        this.height = height;
        this.columnHeaders = createHeader(width, initialHeaderValue);
        this.rowHeaders = createHeader(height, initialHeaderValue);
        this.cells = createGrid(width, height, initialCellValue);
    }

    private GridImpl(int width, int height, H[] columnHeaders, H[] rowHeaders, C[] cells) {
        this.width = width;
        this.height = height;
        this.columnHeaders = columnHeaders;
        this.rowHeaders = rowHeaders;
        this.cells = cells;
    }

    private H[] createHeader(int size, H value) {
        H[] arr = (H[]) Array.newInstance(value.getClass(), size);
        Arrays.fill(arr, value);
        return arr;
    }

    private C[] createGrid(int width, int height, C value) {
        C[] arr = (C[]) Array.newInstance(value.getClass(), width * height);
        Arrays.fill(arr, value);
        return arr;
    }

    @Override
    public int width() {
        return width;
    }

    @Override
    public int height() {
        return height;
    }

    @Override
    public Grid<H, C> setColumnHeader(int column, H value) {
        if (column < 0 || column >= width || value == null)
            throw new IllegalArgumentException();
        H[] columnHeaders = Arrays.copyOf(this.columnHeaders, width);
        columnHeaders[column] = value;
        return new GridImpl<>(width, height, columnHeaders, rowHeaders, cells);
    }

    @Override
    public H columnHeader(int column) {
        if (column < 0 || column >= width)
            throw new IllegalArgumentException();
        return columnHeaders[column];
    }

    @Override
    public Grid<H, C> setRowHeader(int row, H value) {
        if (row < 0 || row >= height || value == null)
            throw new IllegalArgumentException();
        H[] rowHeaders = Arrays.copyOf(this.rowHeaders, height);
        rowHeaders[row] = value;
        return new GridImpl<>(width, height, columnHeaders, rowHeaders, cells);
    }

    @Override
    public H rowHeader(int row) {
        if (row < 0 || row >= height)
            throw new IllegalArgumentException();
        return rowHeaders[row];
    }

    @Override
    public Grid<H, C> setCell(int column, int row, C value) {
        if (column < 0 || column >= width || row < 0 || row >= height || value == null)
            throw new IllegalArgumentException();
        C[] cells = Arrays.copyOf(this.cells, width * height);
        cells[row * width + column] = value;
        return new GridImpl<>(width, height, columnHeaders, rowHeaders, cells);
    }

    @Override
    public C cell(int column, int row) {
        if (column < 0 || column >= width || row < 0 || row >= height)
            throw new IllegalArgumentException();
        return cells[width * row + column];
    }

    @Override
    public Grid<H, C> setColumnHeaders(H[] values) {
        if (values == null || values.length != width)
            throw new IllegalArgumentException();
        H[] columnHeaders = Arrays.copyOf(values, width);
        return new GridImpl<>(width, height, columnHeaders, rowHeaders, cells);
    }

    @Override
    public H[] columnHeaders() {
        return Arrays.copyOf(columnHeaders, width);
    }

    @Override
    public Grid<H, C> setRowHeaders(H[] values) {
        if (values == null || values.length != height)
            throw new IllegalArgumentException();
        H[] rowHeaders = Arrays.copyOf(values, height);
        return new GridImpl<>(width, height, columnHeaders, rowHeaders, cells);
    }

    @Override
    public H[] rowHeaders() {
        return Arrays.copyOf(rowHeaders, height);
    }

    @Override
    public Grid<H, C> setColumn(int column, C[] values) {
        if (column < 0 || column >= width || values == null || values.length != height)
            throw new IllegalArgumentException();
        C[] cells = Arrays.copyOf(this.cells, width * height);
        for (int row = 0; row < height; ++row)
            cells[row * width + column] = values[row];
        return new GridImpl<>(width, height, columnHeaders, rowHeaders, cells);
    }

    @Override
    public final C[] column(int column) {
        if (column < 0 || column >= width)
            throw new IllegalArgumentException();
        C[] arr = (C[]) Array.newInstance(cells[0].getClass(), height);
        Arrays.setAll(arr, i -> cells[i * width + column]);
        return arr;
    }

    @Override
    public Grid<H, C> setRow(int row, C[] values) {
        if (row < 0 || row >= height || values == null || values.length != width)
            throw new IllegalArgumentException();
        C[] cells = Arrays.copyOf(this.cells, width * height);
        for (int column = 0; column < width; ++column)
            cells[row * width + column] = values[column];
        return new GridImpl<>(width, height, columnHeaders, rowHeaders, cells);
    }

    @Override
    public final C[] row(int row) {
        if (row < 0 || row >= height)
            throw new IllegalArgumentException();
        C[] arr = (C[]) Array.newInstance(cells[0].getClass(), width);
        Arrays.setAll(arr, i -> cells[row * width + i]);
        return arr;
    }

    @Override
    public Grid<H, C> setCells(C[] values) {
        if (values == null || values.length != width * height)
            throw new IllegalArgumentException();
        C[] cells = Arrays.copyOf(values, width * height);
        return new GridImpl<>(width, height, columnHeaders, rowHeaders, cells);
    }

    @Override
    public C[][] columns() {
        C[][] matrix = (C[][]) Array.newInstance(cells.getClass(), width);
        for (int column = 0; column < width; ++column)
            matrix[column] = column(column);
        return matrix;
    }

    @Override
    public C[][] rows() {
        C[][] matrix = (C[][]) Array.newInstance(cells.getClass(), height);
        for (int row = 0; row < height; ++row)
            matrix[row] = row(row);
        return matrix;
    }

    @Override
    public boolean equals(Object obj) {
        return this == obj || obj != null && getClass() == obj.getClass() && equals((GridImpl<?, ?>) obj);
    }

    private boolean equals(GridImpl<?, ?> other) {
        return this.width == other.width && height == other.height &&
                Arrays.equals(this.columnHeaders, other.columnHeaders) &&
                Arrays.equals(this.rowHeaders, other.rowHeaders) &&
                Arrays.equals(this.cells, other.cells);
    }

    @Override
    public int hashCode() {
        int result = Objects.hash(width, height);
        result = 31 * result + Arrays.hashCode(columnHeaders);
        result = 31 * result + Arrays.hashCode(rowHeaders);
        result = 31 * result + Arrays.hashCode(cells);
        return result;
    }

    @Override
    public String toString() {
        return new ToStringHelper().toString();
    }

    private class ToStringHelper {
        private StringBuilder builder = new StringBuilder();

        @Override
        public String toString() {
            // +----+-------+
            // |    | ? ? ? |
            // +----+-------+
            // |  ? | ? ? ? |
            // |  ? | ? ? ? |
            // +----+-------+
            appendSeparationLine();
            appendHeaders();
            appendSeparationLine();
            appendBody();
            appendSeparationLine();
            return builder.toString();
        }

        private void appendSeparationLine() {
            // +----+-------+
            builder.append("+-");
            appendSeparationForRowHeaders();
            builder.append("+-");
            appendSeparationForCellHeaders();
            builder.append("+");
            builder.append(NEWLINE);
        }

        private void appendSeparationForRowHeaders() {
            append(maxRowHeadersLength(), "", "-");
        }

        private void appendSeparationForCellHeaders() {
            for (int column = 0; column < width; ++column)
                append(maxColumnHeadersLength(column), "", "-");
        }

        private void appendHeaders() {
            // |    | ? ? ? |
            int max = maxColumnHeadersRows();
            for (int row = 0, n = max; row < n; ++row) {
                builder.append("| ");
                appendEmptySpace();
                builder.append("| ");
                appendColumnHeaders(row);
                builder.append("|");
                builder.append(NEWLINE);
            }
        }

        private void appendEmptySpace() {
            append(maxRowHeadersLength(), "", " ");
        }

        private void appendColumnHeaders(int row) {
            int max = maxColumnHeadersRows();
            for (int column = 0; column < width; ++column) {
                int offset = max - columnHeaders[column].length();
                append(maxColumnHeadersLength(column), columnHeaders[column].toString(row - offset), " ");
            }
        }

        private void appendBody() {
            // |  ? | ? ? ? |
            // |  ? | ? ? ? |
            for (int row = 0; row < height; ++row) {
                builder.append("| ");
                appendRowHeader(row);
                builder.append("| ");
                appendCells(row);
                builder.append("|");
                builder.append(NEWLINE);
            }
        }

        private void appendRowHeader(int row) {
            append(maxRowHeadersLength(), rowHeaders[row].toString(), " ");
        }

        private void appendCells(int row) {
            for (int column = 0; column < width; ++column)
                append(maxColumnHeadersLength(column), cells[row * width + column].toString(), " ");
        }

        private void append(int n, String str, String filling) {
            for (int i = str.length(); i < n; ++i)
                builder.append(filling);
            builder.append(str);
            builder.append(filling);
        }
    }

    private int maxColumnHeadersRows() {
        int max = 0;
        for (int column = 0; column < width; ++column)
            max = Math.max(max, columnHeaders[column].length());
        return max;
    }

    private int maxRowHeadersLength() {
        int max = 0;
        for (int i = 0; i < height; ++i)
            max = Math.max(max, rowHeaders[i].toString().length());
        return max;
    }

    private int maxColumnHeadersLength(int column) {
        int max = 0;
        for (int i = 0, n = columnHeaders[column].length(); i < n; ++i)
            max = Math.max(max, columnHeaders[column].toString(i).length());
        for (int row = 0; row < height; ++row)
            max = Math.max(max, cells[row * width + column].toString().length());
        return max;
    }
}
