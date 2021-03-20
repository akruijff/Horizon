package org.mazarineblue.horizon.plugin.com.easybrain.nonogram.application;

import org.mazarineblue.horizon.lib.grid.*;
import org.mazarineblue.horizon.plugin.com.easybrain.nonogram.entities.*;

import java.util.*;

import static org.mazarineblue.horizon.plugin.com.easybrain.nonogram.entities.NonogramCell.Type.*;

public class NonogramToolbox {
    public static Grid<NonogramHeader, NonogramCell> calculateHeaders(Grid<NonogramHeader, NonogramCell> grid) {
        NonogramHeader[] rowHeaders = Arrays.stream(grid.rows())
                .map(cells -> new NonogramHeader(calculateSizes(cells)))
                .toArray(NonogramHeader[]::new);
        NonogramHeader[] columnHeaders = Arrays.stream(grid.columns())
                .map(cells -> new NonogramHeader(calculateSizes(cells)))
                .toArray(NonogramHeader[]::new);
        return grid.setRowHeaders(rowHeaders).setColumnHeaders(columnHeaders);
    }

    private static int[] calculateSizes(NonogramCell[] cells) {
        List<Integer> list = new ArrayList<>();
        int count = 0;
        for (NonogramCell cell : cells)
            if (cell.matches(BOX))
                ++count;
            else if (cell.matches(NO_BOX) && count > 0) {
                list.add(count);
                count = 0;
            }
        if (count > 0)
            list.add(count);
        return list.stream().mapToInt(i -> i).toArray();
    }
}
