package org.mazarineblue.horizon.plugin.com.easybrain.nonogram.application;

import org.mazarineblue.horizon.lib.grid.*;
import org.mazarineblue.horizon.plugin.com.easybrain.nonogram.entities.*;

public class NonogramSolver {
    private final int width;
    private final int height;
    private final NonogramHeader[] rowHeaders;
    private final NonogramHeader[] columnHeaders;
    private final CellCreator<NonogramCell, NonogramCell.Type> cellCreator;
    Grid<NonogramHeader, NonogramCell> previous = new NonogramGrid(1);
    Grid<NonogramHeader, NonogramCell> current;

    public NonogramSolver(Grid<NonogramHeader, NonogramCell> grid) {
        this(grid, NonogramCell::create);
    }

    public NonogramSolver(
            Grid<NonogramHeader, NonogramCell> grid,
            CellCreator<NonogramCell, NonogramCell.Type>  cellCreator) {
        this.current = grid;
        this.cellCreator = cellCreator;
        width = grid.width();
        height = grid.height();
        rowHeaders = grid.rowHeaders();
        columnHeaders = grid.columnHeaders();
    }

    public Grid<NonogramHeader, NonogramCell> solve() {
        return solve(Integer.MAX_VALUE);
    }

    public Grid<NonogramHeader, NonogramCell> solve(int maxIterators) {
        while(!previous.equals(current) && --maxIterators >= 0) {
            previous = current;
            for (int row = 0; row < width; ++row)
                current = solveForRow(current, row);
            for (int column = 0; column < height; ++column)
                current = solveForColumn(current, column);
        }
        return current;
    }

    private Grid<NonogramHeader, NonogramCell> solveForRow(Grid<NonogramHeader, NonogramCell> grid, int row) {
        NonogramCell[] cells = grid.row(row);
        Mask mask = createMask(cells, rowHeaders[row], width);
        return grid.setRow(row, mask.cells(cellCreator));
    }

    private Grid<NonogramHeader, NonogramCell> solveForColumn(Grid<NonogramHeader, NonogramCell> grid, int column) {
        NonogramCell[] cells = grid.column(column);
        Mask mask = createMask(cells, columnHeaders[column], height);
        return grid.setColumn(column, mask.cells(cellCreator));
    }

    private static Mask createMask(NonogramCell[] cells, NonogramHeader header, int length) {
        return new MaskGenerator(length, header.sizes()).generate().stream()
                .filter(m -> m.matches(cells))
                .reduce(new Mask(length, '*'), Mask::merge);
    }
}
