package org.mazarineblue.horizon.plugin.com.easybrain.nonogram.application;

import org.junit.jupiter.api.*;
import org.mazarineblue.horizon.lib.grid.*;
import org.mazarineblue.horizon.plugin.com.easybrain.nonogram.entities.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mazarineblue.horizon.plugin.com.easybrain.nonogram.entities.NonogramCell.Type.*;

public class NonogramSolverTest {
    @Test
    public void When_the_header_indicates_an_entire_column_is_a_box_then_all_cells_are_marked_as_an_box() {
        // +---+-----+
        // |   | 2 0 |
        // +---+-----+
        // | 1 | X - |
        // | 1 | X - |
        // +---+-----+
        Grid<NonogramHeader, NonogramCell> grid = new NonogramGrid(2)
                .setColumnHeader(0, new NonogramHeader(2))
                .setColumnHeader(1, new NonogramHeader(0))
                .setRowHeader(0, new NonogramHeader(1))
                .setRowHeader(1, new NonogramHeader(1));
        Grid<NonogramHeader, NonogramCell> expected = grid
                .setCell(0, 0, new NonogramCell(BOX))
                .setCell(0, 1, new NonogramCell(BOX))
                .setCell(1, 0, new NonogramCell(NO_BOX))
                .setCell(1, 1, new NonogramCell(NO_BOX));
        assertEquals(expected, new NonogramSolver(grid).solve());
    }

    @Test
    public void When_the_header_indicates_an_entire_row_is_a_box_then_all_cells_are_marked_as_an_box() {
        // +---+-----+
        // |   | 1 1 |
        // +---+-----+
        // | 2 | X X |
        // | 0 | - - |
        // +---+-----+
        Grid<NonogramHeader, NonogramCell> grid = new NonogramGrid(2)
                .setColumnHeader(0, new NonogramHeader(1))
                .setColumnHeader(1, new NonogramHeader(1))
                .setRowHeader(0, new NonogramHeader(2))
                .setRowHeader(1, new NonogramHeader(0));
        Grid<NonogramHeader, NonogramCell> expected = grid
                .setCell(0, 0, new NonogramCell(BOX))
                .setCell(1, 0, new NonogramCell(BOX))
                .setCell(0, 1, new NonogramCell(NO_BOX))
                .setCell(1, 1, new NonogramCell(NO_BOX));
        assertEquals(expected, new NonogramSolver(grid).solve());
    }

    @Test
    public void When_the_header_indicates_an_over_half_of_a_column_is_a_box_then_some_cells_are_marked_as_an_box() {
        // +---+-------+
        // |   | 2 0 1 |
        // +---+-------+
        // | 1 | ? - ? |
        // | 1 | X - - |
        // | 1 | ? - ? |
        // +---+-------+
        Grid<NonogramHeader, NonogramCell> grid = new NonogramGrid(3)
                .setColumnHeaders(NonogramHeader.toHeader(new int[]{2}, new int[]{0}, new int[]{1}))
                .setRowHeaders(NonogramHeader.toHeader(new int[]{1}, new int[]{1}, new int[]{1}));
        Grid<NonogramHeader, NonogramCell> expected = grid
                .setCell(0, 1, new NonogramCell(BOX))
                .setCell(2, 1, new NonogramCell(NO_BOX))
                .setColumn(1, NonogramCell.toCells("---"));
        assertEquals(expected, new NonogramSolver(grid).solve());
    }

    @Test
    public void When_the_header_indicates_an_over_half_of_a_row_is_a_box_then_some_cells_are_marked_as_an_box() {
        // +---+-------+
        // |   | 1 1 1 |
        // +---+-------+
        // | 2 | ? X ? |
        // | 0 | - - - |
        // | 1 | ? - ? |
        // +---+-------+
        Grid<NonogramHeader, NonogramCell> grid = new NonogramGrid(3)
                .setColumnHeaders(NonogramHeader.toHeader(new int[]{1}, new int[]{1}, new int[]{1}))
                .setRowHeaders(NonogramHeader.toHeader(new int[]{2}, new int[]{0}, new int[]{1}));
        Grid<NonogramHeader, NonogramCell> expected = grid
                .setCell(1, 0, new NonogramCell(BOX))
                .setCell(1, 2, new NonogramCell(NO_BOX))
                .setRow(1, NonogramCell.toCells("---"));
        assertEquals(expected, new NonogramSolver(grid).solve());
    }

    @Test
    public void When_a_line_on_a_column_is_stared_then_it_can_be_finished() {
        // +---+---------+
        // |   | 4 1 0 0 |
        // +---+---------+
        // | 2 | X X - - |
        // | 1 | X - - - |
        // | 1 | X - - - |
        // | 1 | X - - - |
        // +---+---------+
        Grid<NonogramHeader, NonogramCell> grid = new NonogramGrid(4)
                .setColumnHeaders(NonogramHeader.toHeader(new int[]{4}, new int[]{1}, new int[]{0}, new int[]{0}))
                .setRowHeaders(NonogramHeader.toHeader(new int[]{2}, new int[]{1}, new int[]{1}, new int[]{1}))
                .setColumn(0, NonogramCell.toCells("XXXX"))
                .setColumn(2, NonogramCell.toCells("----"))
                .setColumn(3, NonogramCell.toCells("----"));
        Grid<NonogramHeader, NonogramCell> expected = grid
                .setColumn(1, NonogramCell.toCells("----"))
                .setCell(1, 0, new NonogramCell(BOX));
        assertEquals(expected, new NonogramSolver(grid).solve());
    }

    @Test
    public void When_a_line_on_a_row_is_stared_then_it_can_be_finished() {
        // +---+---------+
        // |   | 2 1 1 1 |
        // +---+---------+
        // | 4 | X X X X |
        // | 1 | X - - - |
        // | 0 | - - - - |
        // | 0 | - - - - |
        // +---+---------+
        Grid<NonogramHeader, NonogramCell> grid = new NonogramGrid(4)
                .setColumnHeaders(NonogramHeader.toHeader(new int[]{2}, new int[]{1}, new int[]{1}, new int[]{1}))
                .setRowHeaders(NonogramHeader.toHeader(new int[]{4}, new int[]{1}, new int[]{0}, new int[]{0}))
                .setRow(0, NonogramCell.toCells("XXXX"))
                .setRow(2, NonogramCell.toCells("----"))
                .setRow(3, NonogramCell.toCells("----"));
        Grid<NonogramHeader, NonogramCell> expected = grid
                .setRow(1, NonogramCell.toCells("----"))
                .setCell(0, 1, new NonogramCell(BOX));
        assertEquals(expected, new NonogramSolver(grid).solve());
    }

    @Test
    public void testBear() {
        Grid<NonogramHeader, NonogramCell> grid = new NonogramGrid(15)
                .setColumnHeaders(NonogramHeader.toHeader(
                        new int[]{4, 4}, new int[]{1, 2, 3, 2}, new int[]{13, 1}, new int[]{13}, new int[]{4, 2, 2},
                        new int[]{7, 1, 1}, new int[]{1, 4, 1, 2}, new int[]{1, 3, 3}, new int[]{1, 4, 1, 2}, new int[]{7, 1},
                        new int[]{4, 2, 1}, new int[]{13}, new int[]{8, 3, 2}, new int[]{1, 6, 2}, new int[]{4, 4}))
                .setRowHeaders(NonogramHeader.toHeader(
                        new int[]{3, 3}, new int[]{1, 1, 5, 1, 1}, new int[]{1, 4, 4, 1}, new int[]{6, 6}, new int[]{13},
                        new int[]{12}, new int[]{3, 5, 3}, new int[]{6, 6}, new int[]{5, 2, 2}, new int[]{1, 2, 3, 2, 1},
                        new int[]{1, 2, 1, 2, 1}, new int[]{1, 2, 3, 2, 1}, new int[]{3, 2, 2, 1, 1}, new int[]{1, 2, 3}, new int[]{4, 3}));
        Grid<NonogramHeader, NonogramCell> expected = grid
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
        assertEquals(expected, new NonogramSolver(grid).solve());
    }
}
