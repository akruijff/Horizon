package org.mazarineblue.horizon.plugin.com.easybrain.nonogram.entities;

import org.junit.jupiter.api.*;
import org.mazarineblue.horizon.lib.grid.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mazarineblue.horizon.plugin.com.easybrain.nonogram.entities.NonogramCell.Type.*;

public class NonogramGridTest {
    public static final String NEWLINE = System.getProperty("line.separator");

    @Test
    public void test() {
        Grid<NonogramHeader, NonogramCell> grid = new NonogramGrid(5);
    }

    @Test
    @Disabled
    public void test1() {
        String expected = "" +
                "+---+-----+" + NEWLINE +
                "|   | 2 0 |" + NEWLINE +
                "+---+-----+" + NEWLINE +
                "| 1 |   - |" + NEWLINE +
                "| 1 | X   |" + NEWLINE +
                "+---+-----+" + NEWLINE;
        Grid<NonogramHeader, NonogramCell> grid = new NonogramGrid(2)
                .setColumnHeader(0, new NonogramHeader(2))
                .setColumnHeader(1, new NonogramHeader(0))
                .setRowHeader(0, new NonogramHeader(1))
                .setRowHeader(1, new NonogramHeader(1))
                .setCell(0, 1, new NonogramCell(BOX))
                .setCell(1, 0, new NonogramCell(NO_BOX));
        String actual = grid.toString();
        assertEquals(expected, actual);
    }

    @Test
    @Disabled
    public void test2() {
        String expected = "" +
                "+---+-----+" + NEWLINE +
                "|   | 2 0 |" + NEWLINE +
                "+---+-----+" + NEWLINE +
                "| 1 |   - |" + NEWLINE +
                "| 1 | X   |" + NEWLINE +
                "+---+-----+" + NEWLINE;
        Grid<NonogramHeader, NonogramCell> grid = new NonogramGrid(2)
                .setColumnHeaders(NonogramHeader.toHeader(new int[]{2}, new int[]{0}))
                .setRowHeaders(NonogramHeader.toHeader(new int[]{1}, new int[]{1}))
                .setCell(0, 1, new NonogramCell(BOX))
                .setCell(1, 0, new NonogramCell(NO_BOX));
        String actual = grid.toString();
        assertEquals(expected, actual);
    }

    @Test
    @Disabled
    public void test3() {
        String expected = "" +
                "+---+-----------+" + NEWLINE +
                "|   | 2 0 0 0 0 |" + NEWLINE +
                "|   | 2 0 0 0 0 |" + NEWLINE +
                "+---+-----------+" + NEWLINE +
                "| 1 | X         |" + NEWLINE +
                "| 1 | X         |" + NEWLINE +
                "| 1 |   - - - - |" + NEWLINE +
                "| 1 | X         |" + NEWLINE +
                "| 1 | X         |" + NEWLINE +
                "+---+-----------+" + NEWLINE;
        Grid<NonogramHeader, NonogramCell> grid = new NonogramGrid(5)
                .setColumnHeader(0, new NonogramHeader(2))
                .setColumnHeader(1, new NonogramHeader(0))
                .setRowHeader(0, new NonogramHeader(1))
                .setRowHeader(1, new NonogramHeader(1))
                .setCell(0, 1, new NonogramCell(BOX))
                .setCell(1, 0, new NonogramCell(NO_BOX));
        String actual = grid.toString();
        assertEquals(expected, actual);
    }
}
