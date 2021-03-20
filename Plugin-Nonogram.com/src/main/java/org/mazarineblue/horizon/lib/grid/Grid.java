package org.mazarineblue.horizon.lib.grid;

/**
 * A grid is an matrix of cells and two arrays of headers. The grid has a size of {@code width} x {@code height}.
 *
 * The default implementation of the grid is immutable and returns a new instance with the altered data.
 *
 * @param <H> The header type
 * @param <C> The cell type
 */
public interface Grid<H, C> {
     static <H extends Header, C> Grid<H, C> newInstance(int width, int height, H initialHeader, C initialCell) {
          return new GridImpl<H, C>(width, height, initialHeader, initialCell);
     }
     int width();
     int height();
     H[] columnHeaders();
     H[] rowHeaders();
     H columnHeader(int columnIndex);
     H rowHeader(int rowIndex);
     C[][] columns();
     C[][] rows();
     C[] column(int columnIndex);
     C[] row(int rowIndex);
     C cell(int columnIndex, int rowIndex);
     Grid<H, C> setColumnHeaders(H[] values);
     Grid<H, C> setRowHeaders(H[] values);
     Grid<H, C> setColumnHeader(int columnIndex, H value);
     Grid<H, C> setRowHeader(int rowIndex, H value);
     Grid<H, C> setCells(C[] values);
     Grid<H, C> setColumn(int columnIndex, C[] values);
     Grid<H, C> setRow(int rowIndex, C[] values);
     Grid<H, C> setCell(int columnIndex, int rowIndex, C value);
}
