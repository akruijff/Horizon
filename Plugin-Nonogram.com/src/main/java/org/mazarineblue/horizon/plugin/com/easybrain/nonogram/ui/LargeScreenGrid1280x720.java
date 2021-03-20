package org.mazarineblue.horizon.plugin.com.easybrain.nonogram.ui;

import org.mazarineblue.horizon.lib.core.*;
import org.mazarineblue.horizon.lib.grid.*;
import org.mazarineblue.horizon.lib.instruction.*;
import org.mazarineblue.horizon.lib.screenshot.*;
import org.mazarineblue.horizon.plugin.com.easybrain.nonogram.entities.*;

import java.util.*;

public class LargeScreenGrid1280x720 implements ScreenGrid {
    private final Screenshot screenshot;
    private Screenshot[][] numberSet;

    public LargeScreenGrid1280x720(Screenshot screenshot) {
        this.screenshot = screenshot;
    }

    @Override
    public int gridSize() {
        return 15;
    }

    @Override
    public int[][] gridColumnHeaders() { // 20 x 15
        int[][] columnsStartEnd = {{140, 160}, {170, 190}, {217, 237}, {255, 275}, {}, {}, {}, {}, {}, {}, {}, {}, {}, {}, {}};
        int[][][] rowsStartEnds = {
                {{339, 354}, {312, 327}, {385, 300}, {259, 274}},
                {{342, 355}, {319, 332}, {296, 309}, {273, 286}, {250, 263}}
        };
        return getColumnsValues(columnsStartEnd, rowsStartEnds);
    }

    private int[][] getColumnsValues(int[][] columnsStartEnd, int[][][] rowsStartEnds) {
        return Arrays.stream(columnsStartEnd)
                .map(columns -> getColumnValues(columns, rowsStartEnds))
                .toArray(int[][]::new);
    }

    private int[] getColumnValues(int[] columnStartEnd, int[][][] rowsStartEnds) {
        return Arrays.stream(rowsStartEnds)
                .map(rows -> getColumnValues(columnStartEnd, rows))
                .filter(arr -> arr.length != 0)
                .findFirst().orElse(new int[0]);
    }

    private int[] getColumnValues(int[] x, int[][] rowsStartEnd) {
        return Arrays.stream(rowsStartEnd)
                .map(y -> new Rectangle(new Point(x[0], y[0]), new Point(x[1], y[1])))
                .map(rect -> getNumber(rect))
                .filter(Objects::nonNull)
                .mapToInt(value -> value)
                .toArray();
    }

    @Override
    public int[][] gridRowHeaders() {
        int[][][] columnsStartEnd  = {
                {{1, 2}, {3, 4}},
                {{3, 4}, {5, 6}}
        };
        int[][] rowsStartEnds = {{1, 2}, {3, 4}};
        return getRowsValues(columnsStartEnd, rowsStartEnds);
    }

    private int[][] getRowsValues(int[][][] columnsStartEnd, int[][] rowsStartEnds) {
        return Arrays.stream(rowsStartEnds)
                .map(rows -> getRowValues(columnsStartEnd, rows))
                .toArray(int[][]::new);
    }

    private int[] getRowValues(int[][][] columnStartEnds, int[] rowStartEnd) {
        return Arrays.stream(columnStartEnds)
                .map(columns -> getColumnValues(columns, rowStartEnd))
                .filter(arr -> arr.length != 0)
                .findFirst().orElse(new int[0]);
    }

    private int[] getColumnValues(int[][] columnsStartEnd, int[] y) {
        return Arrays.stream(columnsStartEnd)
                .map(x -> new Rectangle(new Point(x[0], y[0]), new Point(x[1], y[1])))
                .map(this::getNumber)
                .filter(Objects::nonNull)
                .mapToInt(value -> value)
                .toArray();
    }

    private Integer getNumber(Rectangle rect) {
        Screenshot clip = screenshot.clip(rect);
        for (Screenshot[] set : numberSet)
            for (int i = 0, n = set.length; i < n; ++i)
                if (!clip.find(set[i]).isEmpty())
                    return i + 1;
        return null;
    }

    @Override
    public Instruction[] instructionsFor(Grid<NonogramHeader, NonogramCell> grid) {
        throw new UnsupportedOperationException();
    }
}
