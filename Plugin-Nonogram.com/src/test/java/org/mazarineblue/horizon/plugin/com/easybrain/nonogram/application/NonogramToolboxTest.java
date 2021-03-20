package org.mazarineblue.horizon.plugin.com.easybrain.nonogram.application;

import org.junit.jupiter.api.*;
import org.mazarineblue.horizon.lib.grid.*;
import org.mazarineblue.horizon.plugin.com.easybrain.nonogram.entities.*;

import static org.junit.jupiter.api.Assertions.*;

public class NonogramToolboxTest {
    @Test
    public void testSimple() {
        // +---+-----+
        // |   | 1 1 |
        // +---+-----+
        // | 2 | X X |
        // | 0 | - - |
        // +---+-----+
        Grid<NonogramHeader, NonogramCell> grid = new NonogramGrid(2)
                .setCells(NonogramCell.toCells("" +
                        "XX" +
                        "--"));
        Grid<NonogramHeader, NonogramCell> expected = grid
                .setColumnHeaders(NonogramHeader.toHeader(new int[]{1}, new int[]{1}))
                .setRowHeaders(NonogramHeader.toHeader(new int[]{2}, new int[]{}));
        assertEquals(expected, NonogramToolbox.calculateHeaders(grid));
    }

    @Test
    public void testBear() {
        Grid<NonogramHeader, NonogramCell> grid = new NonogramGrid(15)
                .setCells(NonogramCell.toCells("" +
                        "XXX---------XXX" +
                        "X-X--XXXXX--X-X" +
                        "X-XXXX---XXXX-X" +
                        "XXXXXX---XXXXXX" +
                        "-XXXXXXXXXXXXX-" +
                        "--XXXXXXXXXXXX-" +
                        "-XXX-XXXXX-XXX-" +
                        "-XXXXXX-XXXXXX-" +
                        "XXXXX-----XX-XX" +
                        "X-XX--XXX--XX-X" +
                        "X-XX---X---XX-X" +
                        "X-XX--XXX--XX-X" +
                        "-XXX-XX-XX-X-X-" +
                        "-X-XX------XXX-" +
                        "--XXXX----XXX--"));
        Grid<NonogramHeader, NonogramCell> expected = grid
                .setColumnHeaders(NonogramHeader.toHeader(
                        new int[]{4, 4}, new int[]{1, 2, 3, 2}, new int[]{13, 1}, new int[]{13}, new int[]{4, 2, 2},
                        new int[]{7, 1, 1}, new int[]{1, 4, 1, 2}, new int[]{1, 3, 3}, new int[]{1, 4, 1, 2}, new int[]{7, 1},
                        new int[]{4, 2, 1}, new int[]{13}, new int[]{8, 3, 2}, new int[]{1, 6, 2}, new int[]{4, 4}))
                .setRowHeaders(NonogramHeader.toHeader(
                        new int[]{3, 3}, new int[]{1, 1, 5, 1, 1}, new int[]{1, 4, 4, 1}, new int[]{6, 6}, new int[]{13},
                        new int[]{12}, new int[]{3, 5, 3}, new int[]{6, 6}, new int[]{5, 2, 2}, new int[]{1, 2, 3, 2, 1},
                        new int[]{1, 2, 1, 2, 1}, new int[]{1, 2, 3, 2, 1}, new int[]{3, 2, 2, 1, 1}, new int[]{1, 2, 3}, new int[]{4, 3}));
        assertEquals(expected, NonogramToolbox.calculateHeaders(grid));
    }

}
