package org.mazarineblue.horizon.lib.grid;

import org.junit.jupiter.api.*;
import org.mazarineblue.horizon.lib.grid.util.*;

import static org.junit.jupiter.api.Assertions.*;

public class GridTest {
    public static final String NEWLINE = System.getProperty("line.separator");

    //<editor-fold desc="Width and height">
    @Test
    public void A_grid_must_have_a_positive_width() {
        assertThrows(IllegalArgumentException.class, () -> {
            Grid.newInstance(0, 1, new TestHeader(), new TestCell());
        });
    }

    @Test
    public void A_grid_must_have_a_positive_height() {
        assertThrows(IllegalArgumentException.class, () -> {
            Grid.newInstance(1, 0, new TestHeader(), new TestCell());
        });
    }

    @Test
    public void The_method_width_returns_the_set_width() {
        assertEquals(15973, Grid.newInstance(15973, 1, new TestHeader(), new TestCell()).width());
    }

    @Test
    public void The_method_height_returns_the_set_height() {
        assertEquals(15973, Grid.newInstance(1, 15973, new TestHeader(), new TestCell()).height());
    }
    //</editor-fold>

    //<editor-fold desc="Column header">
    @Test
    public void When_a_column_header_is_added_with_a_negative_index_then_an_exception_is_thrown() {
        assertThrows(IllegalArgumentException.class, () -> {
            Grid.newInstance(1, 1, new TestHeader(), new TestCell())
                    .setColumnHeader(-1, new TestHeader());
        });
    }

    @Test
    public void When_a_column_header_is_added_with_an_out_of_range_index_then_an_exception_is_thrown() {
        assertThrows(IllegalArgumentException.class, () -> {
            Grid.newInstance(1, 1, new TestHeader(), new TestCell())
                    .setColumnHeader(1, new TestHeader());
        });
    }

    @Test
    public void When_a_column_header_is_added_with_an_null_value_then_an_exception_is_thrown() {
        assertThrows(IllegalArgumentException.class, () -> {
            Grid.newInstance(1, 1, new TestHeader(), new TestCell())
                    .setColumnHeader(0, null);
        });
    }

    @Test
    public void When_a_column_header_is_requested_using_a_negative_index_then_an_exception_is_thrown() {
        assertThrows(IllegalArgumentException.class, () -> {
            Grid.newInstance(1, 1, new TestHeader(), new TestCell()).columnHeader(-1);
        });
    }

    @Test
    public void When_a_column_header_is_requested_using_a_out_of_range_index_then_an_exception_is_thrown() {
        assertThrows(IllegalArgumentException.class, () -> {
            Grid.newInstance(1, 1, new TestHeader(), new TestCell()).columnHeader(1);
        });
    }

    @Test
    public void When_a_column_header_is_requested_then_the_earlier_entered_header_is_returned() {
        TestHeader expected = new TestHeader("Identifier");
        TestHeader unexpected = new TestHeader();
        TestHeader actual = Grid.newInstance(1, 1, unexpected, new TestCell())
                .setColumnHeader(0, new TestHeader("Identifier"))
                .columnHeader(0);
        assertNotEquals(unexpected, actual);
        assertEquals(expected, actual);
    }
    //</editor-fold>

    //<editor-fold desc="Row header">
    @Test
    public void When_a_row_header_is_added_with_a_negative_index_then_an_exception_is_thrown() {
        assertThrows(IllegalArgumentException.class, () -> {
            Grid.newInstance(1, 1, new TestHeader(), new TestCell())
                    .setRowHeader(-1, new TestHeader());
        });
    }

    @Test
    public void When_a_row_header_is_added_with_an_out_of_range_index_then_an_exception_is_thrown() {
        assertThrows(IllegalArgumentException.class, () -> {
            Grid.newInstance(1, 1, new TestHeader(), new TestCell())
                    .setRowHeader(1, new TestHeader());
        });
    }

    @Test
    public void When_a_row_header_is_added_with_an_null_value_then_an_exception_is_thrown() {
        assertThrows(IllegalArgumentException.class, () -> {
            Grid.newInstance(1, 1, new TestHeader(), new TestCell())
                    .setRowHeader(0, null);
        });
    }

    @Test
    public void When_a_row_header_is_requested_using_a_negative_index_then_an_exception_is_thrown() {
        assertThrows(IllegalArgumentException.class, () -> {
            Grid.newInstance(1, 1, new TestHeader(), new TestCell()).rowHeader(-1);
        });
    }

    @Test
    public void When_a_row_header_is_requested_using_a_out_of_range_index_then_an_exception_is_thrown() {
        assertThrows(IllegalArgumentException.class, () -> {
            Grid.newInstance(1, 1, new TestHeader(), new TestCell()).rowHeader(1);
        });
    }

    @Test
    public void When_a_row_header_is_requested_then_the_earlier_entered_header_is_returned() {
        TestHeader expected = new TestHeader("Identifier");
        TestHeader unexpected = new TestHeader();
        TestHeader actual = Grid.newInstance(1, 1, unexpected, new TestCell())
                .setRowHeader(0, new TestHeader("Identifier"))
                .rowHeader(0);
        assertNotEquals(unexpected, actual);
        assertEquals(expected, actual);
    }
    //</editor-fold>

    //<editor-fold desc="Cell">
    @Test
    public void When_a_cell_is_added_with_a_negative_column_index_then_an_exception_is_thrown() {
        assertThrows(IllegalArgumentException.class, () -> {
            Grid.newInstance(1, 1, new TestHeader(), new TestCell())
                    .setCell(-1, 0, new TestCell());
        });
    }

    @Test
    public void When_a_cell_is_added_with_an_out_of_range_column_index_then_an_exception_is_thrown() {
        assertThrows(IllegalArgumentException.class, () -> {
            Grid.newInstance(1, 1, new TestHeader(), new TestCell())
                    .setCell(1, 0, new TestCell());
        });
    }

    @Test
    public void When_a_cell_is_added_with_a_negative_row_index_then_an_exception_is_thrown() {
        assertThrows(IllegalArgumentException.class, () -> {
            Grid.newInstance(1, 1, new TestHeader(), new TestCell())
                    .setCell(0, -1, new TestCell());
        });
    }

    @Test
    public void When_a_cell_is_added_with_an_out_of_range_row_index_then_an_exception_is_thrown() {
        assertThrows(IllegalArgumentException.class, () -> {
            Grid.newInstance(1, 1, new TestHeader(), new TestCell())
                    .setCell(0, -1, new TestCell());
        });
    }

    @Test
    public void When_a_cell_is_added_with_null_value_then_an_exception_is_thrown() {
        assertThrows(IllegalArgumentException.class, () -> {
            Grid.newInstance(1, 1, new TestHeader(), new TestCell())
                    .setCell(0, 0, null);
        });
    }

    @Test
    public void When_a_cell_is_requested_using_a_negative_column_index_then_an_exception_is_thrown() {
        assertThrows(IllegalArgumentException.class, () -> {
            Grid.newInstance(1, 2, new TestHeader(), new TestCell()).cell(-1, 0);
        });
    }

    @Test
    public void When_a_cell_is_requested_using_a_out_of_range_column_index_then_an_exception_is_thrown() {
        assertThrows(IllegalArgumentException.class, () -> {
            Grid.newInstance(1, 2, new TestHeader(), new TestCell()).cell(2, 0);
        });
    }

    @Test
    public void When_a_cell_is_requested_using_a_negative_row_index_then_an_exception_is_thrown() {
        assertThrows(IllegalArgumentException.class, () -> {
            Grid.newInstance(2, 1, new TestHeader(), new TestCell()).cell(0, -1);
        });
    }

    @Test
    public void When_a_cell_is_requested_using_a_out_of_range_row_index_then_an_exception_is_thrown() {
        assertThrows(IllegalArgumentException.class, () -> {
            Grid.newInstance(2, 1, new TestHeader(), new TestCell()).cell(0, 2);
        });
    }

    @Test
    public void When_a_cell_is_requested_then_the_earlier_entered_header_is_returned() {
        TestCell expected = new TestCell("Identifier");
        TestCell unexpected = new TestCell();
        TestCell actual = Grid.newInstance(1, 1, new TestHeader(), unexpected)
                .setCell(0, 0, new TestCell("Identifier"))
                .cell(0, 0);
        assertNotEquals(unexpected, actual);
        assertEquals(expected, actual);
    }
    //</editor-fold>

    //<editor-fold desc="Column headers">
    @Test
    public void When_column_headers_are_added_with_a_null_value_then_an_exception_is_thrown() {
        assertThrows(IllegalArgumentException.class, () -> {
            Grid.newInstance(2, 1, new TestHeader(), new TestCell())
                    .setColumnHeaders(null);
        });
    }

    @Test
    public void When_less_column_headers_are_added_then_the_width_then_an_exception_is_thrown() {
        assertThrows(IllegalArgumentException.class, () -> {
            Grid.newInstance(2, 1, new TestHeader(), new TestCell())
                    .setColumnHeaders(new TestHeader[]{new TestHeader()});
        });
    }

    @Test
    public void When_more_column_headers_are_added_then_the_width_then_an_exception_is_thrown() {
        assertThrows(IllegalArgumentException.class, () -> {
            Grid.newInstance(2, 1, new TestHeader(), new TestCell())
                    .setColumnHeaders(new TestHeader[]{new TestHeader(), new TestHeader(), new TestHeader()});
        });
    }

    @Test
    public void When_the_column_headers_are_requested_then_the_earlier_entered_headers_are_returned() {
        TestHeader[] expected = new TestHeader[]{new TestHeader("First"), new TestHeader("Second")};
        TestHeader[] actual = Grid.newInstance(2, 1, new TestHeader(), new TestCell())
                .setColumnHeaders(new TestHeader[]{new TestHeader("First"), new TestHeader("Second")})
                .columnHeaders();
        assertArrayEquals(expected, actual);
    }
    //</editor-fold>

    //<editor-fold desc="Row headers">
    @Test
    public void When_row_headers_are_added_with_a_null_value_then_an_exception_is_thrown() {
        assertThrows(IllegalArgumentException.class, () -> {
            Grid.newInstance(1, 2, new TestHeader(), new TestCell())
                    .setRowHeaders(null);
        });
    }

    @Test
    public void When_less_row_headers_are_added_the_height_then_an_exception_is_thrown() {
        assertThrows(IllegalArgumentException.class, () -> {
            Grid.newInstance(1, 2, new TestHeader(), new TestCell())
                    .setRowHeaders(new TestHeader[]{new TestHeader()});
        });
    }

    @Test
    public void When_more_row_headers_are_added_then_the_height_then_an_exception_is_thrown() {
        assertThrows(IllegalArgumentException.class, () -> {
            Grid.newInstance(1, 2, new TestHeader(), new TestCell())
                    .setRowHeaders(new TestHeader[]{new TestHeader(), new TestHeader(), new TestHeader()});
        });
    }

    @Test
    public void When_the_row_headers_are_requested_then_the_earlier_entered_headers_are_returned() {
        TestHeader[] expected = new TestHeader[]{new TestHeader("First"), new TestHeader("Second")};
        TestHeader[] actual = Grid.newInstance(1, 2, new TestHeader(), new TestCell())
                .setRowHeaders(new TestHeader[]{new TestHeader("First"), new TestHeader("Second")})
                .rowHeaders();
        assertArrayEquals(expected, actual);
    }
    //</editor-fold>

    //<editor-fold desc="Column">
    @Test
    public void When_a_column_is_added_with_a_negative_index_then_an_exception_is_thrown() {
        assertThrows(IllegalArgumentException.class, () -> {
            Grid.newInstance(2, 1, new TestHeader(), new TestCell())
                    .setColumn(-1, new TestCell[]{new TestCell(), new TestCell()});
        });
    }

    @Test
    public void When_a_column_is_added_with_a_out_of_range_index_then_an_exception_is_thrown() {
        assertThrows(IllegalArgumentException.class, () -> {
            Grid.newInstance(2, 1, new TestHeader(), new TestCell())
                    .setColumn(2, new TestCell[]{new TestCell(), new TestCell()});
        });
    }

    @Test
    public void When_a_column_is_added_with_a_null_value_then_an_exception_is_thrown() {
        assertThrows(IllegalArgumentException.class, () -> {
            Grid.newInstance(2, 1, new TestHeader(), new TestCell())
                    .setColumn(0, null);
        });
    }

    @Test
    public void When_a_column_is_added_with_too_few_objects_then_an_exception_is_thrown() {
        assertThrows(IllegalArgumentException.class, () -> {
            Grid.newInstance(1, 2, new TestHeader(), new TestCell())
                    .setColumn(0, new TestCell[]{new TestCell()});
        });
    }

    @Test
    public void When_a_column_is_added_with_too_manny_objects_then_an_exception_is_thrown() {
        assertThrows(IllegalArgumentException.class, () -> {
            Grid.newInstance(1, 2, new TestHeader(), new TestCell())
                    .setColumn(0, new TestCell[]{new TestCell(), new TestCell(), new TestCell()});
        });
    }

    @Test
    public void When_a_column_is_requested_using_a_negative_column_index_then_an_exception_is_throws() {
        assertThrows(IllegalArgumentException.class, () -> {
            Grid.newInstance(1, 2, new TestHeader(), new TestCell()).column(-1);
        });
    }

    @Test
    public void When_a_column_is_requested_using_an_out_of_range_column_index_then_an_exception_is_throws() {
        assertThrows(IllegalArgumentException.class, () -> {
            Grid.newInstance(1, 2, new TestHeader(), new TestCell()).column(2);
        });
    }

    @Test
    public void When_a_column_is_requested_then_the_earlier_entered_headers_are_returned() {
        TestCell[] expected = new TestCell[]{new TestCell("First"), new TestCell("Second")};
        TestCell[] actual = Grid.newInstance(1, 2, new TestHeader(), new TestCell())
                .setColumn(0, new TestCell[]{new TestCell("First"), new TestCell("Second")})
                .column(0);
        assertArrayEquals(expected, actual);
    }
    //</editor-fold>

    //<editor-fold desc="Row">
    @Test
    public void When_a_row_is_added_with_a_negative_index_then_an_exception_is_thrown() {
        assertThrows(IllegalArgumentException.class, () -> {
            Grid.newInstance(2, 1, new TestHeader(), new TestCell())
                    .setRow(-1, new TestCell[]{new TestCell(), new TestCell()});
        });
    }

    @Test
    public void When_a_row_is_added_with_a_out_of_range_index_then_an_exception_is_thrown() {
        assertThrows(IllegalArgumentException.class, () -> {
            Grid.newInstance(2, 1, new TestHeader(), new TestCell())
                    .setRow(2, new TestCell[]{new TestCell(), new TestCell()});
        });
    }

    @Test
    public void When_a_row_is_added_with_a_null_value_then_an_exception_is_thrown() {
        assertThrows(IllegalArgumentException.class, () -> {
            Grid.newInstance(2, 1, new TestHeader(), new TestCell())
                    .setRow(0, null);
        });
    }

    @Test
    public void When_a_row_is_added_with_too_few_objects_then_an_exception_is_thrown() {
        assertThrows(IllegalArgumentException.class, () -> {
            Grid.newInstance(2, 1, new TestHeader(), new TestCell())
                    .setRow(0, new TestCell[]{new TestCell()});
        });
    }

    @Test
    public void When_a_row_is_added_with_too_manny_objects_then_an_exception_is_thrown() {
        assertThrows(IllegalArgumentException.class, () -> {
            Grid.newInstance(1, 2, new TestHeader(), new TestCell())
                    .setRow(0, new TestCell[]{new TestCell(), new TestCell(), new TestCell()});
        });
    }

    @Test
    public void When_a_row_is_requested_using_a_negative_column_index_then_an_exception_is_throws() {
        assertThrows(IllegalArgumentException.class, () -> {
            Grid.newInstance(2, 1, new TestHeader(), new TestCell()).row(-1);
        });
    }

    @Test
    public void When_a_row_is_requested_using_an_out_of_range_column_index_then_an_exception_is_throws() {
        assertThrows(IllegalArgumentException.class, () -> {
            Grid.newInstance(2, 1, new TestHeader(), new TestCell()).row(2);
        });
    }

    @Test
    public void When_a_row_is_requested_then_the_earlier_entered_headers_are_returned() {
        TestCell[] expected = new TestCell[]{new TestCell("First"), new TestCell("Second")};
        TestCell[] actual = Grid.newInstance(2, 1, new TestHeader(), new TestCell())
                .setRow(0, new TestCell[]{new TestCell("First"), new TestCell("Second")})
                .row(0);
        assertArrayEquals(expected, actual);
    }
    //</editor-fold>

    //<editor-fold desc="Cells">
    @Test
    public void When_cells_are_added_with_a_null_value_then_an_exception_is_thrown() {
        assertThrows(IllegalArgumentException.class, () -> {
            Grid.newInstance(2, 2, new TestHeader(), new TestCell())
                    .setCells(null);
        });
    }

    @Test
    public void When_cells_are_added_with_too_few_objects_then_an_exception_is_thrown() {
        assertThrows(IllegalArgumentException.class, () -> {
            Grid.newInstance(2, 2, new TestHeader(), new TestCell())
                    .setCells(new TestCell[]{new TestCell(), new TestCell(), new TestCell()});
        });
    }

    @Test
    public void When_cells_are_added_with_too_manny_objects_then_an_exception_is_thrown() {
        assertThrows(IllegalArgumentException.class, () -> {
            Grid.newInstance(1, 2, new TestHeader(), new TestCell())
                    .setCells(new TestCell[]{new TestCell(), new TestCell(), new TestCell(), new TestCell(), new TestCell()});
        });
    }

    @Test
    public void When_columns_are_requested_then_the_earlier_entered_cells_are_returned1() {
        TestCell[][] expected = new TestCell[][]{{new TestCell("First")}, {new TestCell("Second")}};
        TestCell[][] actual = Grid.newInstance(2, 1, new TestHeader(), new TestCell())
                .setCells(new TestCell[]{new TestCell("First"), new TestCell("Second")})
                .columns();
        assertArrayEquals(expected, actual);
    }

    @Test
    public void When_columns_are_requested_then_the_earlier_entered_cells_are_returned2() {
        TestCell[][] expected = new TestCell[][]{{new TestCell("First"), new TestCell("Second")}};
        TestCell[][] actual = Grid.newInstance(1, 2, new TestHeader(), new TestCell())
                .setCells(new TestCell[]{new TestCell("First"), new TestCell("Second")})
                .columns();
        assertArrayEquals(expected, actual);
    }

    @Test
    public void When_rows_are_requested_then_the_earlier_entered_cells_are_returned1() {
        TestCell[][] expected = new TestCell[][]{{new TestCell("First")}, {new TestCell("Second")}};
        TestCell[][] actual = Grid.newInstance(1, 2, new TestHeader(), new TestCell())
                .setCells(new TestCell[]{new TestCell("First"), new TestCell("Second")})
                .rows();
        assertArrayEquals(expected, actual);
    }

    @Test
    public void When_rows_are_requested_then_the_earlier_entered_cells_are_returned2() {
        TestCell[][] expected = new TestCell[][]{{new TestCell("First"), new TestCell("Second")}};
        TestCell[][] actual = Grid.newInstance(2, 1, new TestHeader(), new TestCell())
                .setCells(new TestCell[]{new TestCell("First"), new TestCell("Second")})
                .rows();
        assertArrayEquals(expected, actual);
    }
    //</editor-fold>

    //<editor-fold desc="toString()">
    @Test
    public void The_grid_is_shown_as_an_table_with_headers_by_toString() {
        String expected = "" +
                "+---+-------------+" + NEWLINE +
                "|   |     A     B |" + NEWLINE +
                "+---+-------------+" + NEWLINE +
                "| 1 | (A,1) (B,1) |" + NEWLINE +
                "| 2 | (A,2) (B,2) |" + NEWLINE +
                "+---+-------------+" + NEWLINE;
        String actual = Grid.newInstance(2, 2, new TestHeader(), new TestCell())
                .setColumnHeaders(new TestHeader[]{new TestHeader("A"), new TestHeader("B")})
                .setRowHeaders(new TestHeader[]{new TestHeader("1"), new TestHeader("2")})
                .setCells(new TestCell[]{
                        new TestCell("(A,1)"), new TestCell("(B,1)"),
                        new TestCell("(A,2)"), new TestCell("(B,2)")})
                .toString();
        assertEquals(NEWLINE + expected, NEWLINE + actual);
    }

    @Test
    public void Headers_are_shown_at_the_bottom() {
        String expected = "" +
                "+---+-------------+" + NEWLINE +
                "|   |           B |" + NEWLINE +
                "|   |     A     C |" + NEWLINE +
                "+---+-------------+" + NEWLINE +
                "| 1 | (A,1) (B,1) |" + NEWLINE +
                "| 2 | (A,2) (B,2) |" + NEWLINE +
                "+---+-------------+" + NEWLINE;
        String actual = Grid.newInstance(2, 2, new TestHeader(), new TestCell())
                .setColumnHeaders(new TestHeader[]{new TestHeader("A"), new TestHeader("B", "C")})
                .setRowHeaders(new TestHeader[]{new TestHeader("1"), new TestHeader("2")})
                .setCells(new TestCell[]{
                        new TestCell("(A,1)"), new TestCell("(B,1)"),
                        new TestCell("(A,2)"), new TestCell("(B,2)")})
                .toString();
        assertEquals(expected, actual);
    }

    @Test
    public void Headers_are_shown_at_the_right() {
        String expected = "" +
                "+------+-------------+" + NEWLINE +
                "|      |     A     B |" + NEWLINE +
                "+------+-------------+" + NEWLINE +
                "|    1 | (A,1) (B,1) |" + NEWLINE +
                "| 2, 3 | (A,2) (B,2) |" + NEWLINE +
                "+------+-------------+" + NEWLINE;
        String actual = Grid.newInstance(2, 2, new TestHeader(), new TestCell())
                .setColumnHeaders(new TestHeader[]{new TestHeader("A"), new TestHeader("B")})
                .setRowHeaders(new TestHeader[]{new TestHeader("1"), new TestHeader("2", "3")})
                .setCells(new TestCell[]{
                        new TestCell("(A,1)"), new TestCell("(B,1)"),
                        new TestCell("(A,2)"), new TestCell("(B,2)")})
                .toString();
        assertEquals(NEWLINE + expected, NEWLINE + actual);
    }
    //</editor-fold>

    //<editor-fold desc="equals()">
    @Test
    public void Two_grid_with_different_widths_are_not_equal() {
        assertNotEquals(
                Grid.newInstance(1, 2, new TestHeader("Header"), new TestCell("cell")),
                Grid.newInstance(2, 2, new TestHeader("Header"), new TestCell("cell")));
    }

    @Test
    public void Two_grid_with_different_heights_are_not_equal() {
        assertNotEquals(
                Grid.newInstance(2, 1, new TestHeader("Header"), new TestCell("cell")),
                Grid.newInstance(2, 2, new TestHeader("Header"), new TestCell("cell")));
    }

    @Test
    public void Two_grid_with_different_column_headers_are_not_equal() {
        assertNotEquals(
                Grid.newInstance(2, 2, new TestHeader("Header"), new TestCell("cell")),
                Grid.newInstance(2, 2, new TestHeader("Header"), new TestCell("cell"))
                        .setColumnHeader(0, new TestHeader("Different")));
    }

    @Test
    public void Two_grid_with_different_row_headers_are_not_equal() {
        assertNotEquals(
                Grid.newInstance(2, 2, new TestHeader("Header"), new TestCell("cell")),
                Grid.newInstance(2, 2, new TestHeader("Header"), new TestCell("cell"))
                        .setRowHeader(0, new TestHeader("Different")));
    }

    @Test
    public void Two_grid_with_different_cells_are_not_equal() {
        assertNotEquals(
                Grid.newInstance(2, 2, new TestHeader("Header"), new TestCell("cell")),
                Grid.newInstance(2, 2, new TestHeader("Header"), new TestCell("cell"))
                        .setCell(0, 0, new TestCell("Different")));
    }

    @Test
    public void Two_identical_grids_are_equal() {
        assertEquals(
                Grid.newInstance(2, 2, new TestHeader("Header"), new TestCell("cell")),
                Grid.newInstance(2, 2, new TestHeader("Header"), new TestCell("cell")));
    }

    @Test
    public void A_grid_is_equals_to_it_self() {
        Grid<TestHeader, TestCell> grid = Grid.newInstance(2, 2, new TestHeader("Header"), new TestCell("cell"));
        assertEquals(grid, grid);
    }

    @Test
    public void A_grid_is_not_equal_to_a_string() {
        assertNotEquals("", Grid.newInstance(2, 2, new TestHeader("Header"), new TestCell("cell")));
    }
    //</editor-fold>

    //<editor-fold desc="hash()">
    @Test
    public void Two_grid_with_different_widths_have_different_hashes() {
        assertNotEquals(
                Grid.newInstance(1, 2, new TestHeader("Header"), new TestCell("cell")).hashCode(),
                Grid.newInstance(2, 2, new TestHeader("Header"), new TestCell("cell")).hashCode());
    }

    @Test
    public void Two_grid_with_different_heights_have_different_hashes() {
        assertNotEquals(
                Grid.newInstance(2, 1, new TestHeader("Header"), new TestCell("cell")).hashCode(),
                Grid.newInstance(2, 2, new TestHeader("Header"), new TestCell("cell")).hashCode());
    }

    @Test
    public void Two_grid_with_different_column_headers_have_different_hashes() {
        assertNotEquals(
                Grid.newInstance(2, 2, new TestHeader("Header"), new TestCell("cell")).hashCode(),
                Grid.newInstance(2, 2, new TestHeader("Header"), new TestCell("cell"))
                        .setColumnHeader(0, new TestHeader("Different")).hashCode());
    }

    @Test
    public void Two_grid_with_different_row_headers_have_different_hashes() {
        assertNotEquals(
                Grid.newInstance(2, 2, new TestHeader("Header"), new TestCell("cell")).hashCode(),
                Grid.newInstance(2, 2, new TestHeader("Header"), new TestCell("cell"))
                        .setRowHeader(0, new TestHeader("Different")).hashCode());
    }

    @Test
    public void Two_grid_with_different_cells_have_different_hashes() {
        assertNotEquals(
                Grid.newInstance(2, 2, new TestHeader("Header"), new TestCell("cell")).hashCode(),
                Grid.newInstance(2, 2, new TestHeader("Header"), new TestCell("cell"))
                        .setCell(0, 0, new TestCell("Different")).hashCode());
    }

    @Test
    public void Two_identical_grids_have_the_same_hashes() {
        assertEquals(
                Grid.newInstance(2, 2, new TestHeader("Header"), new TestCell("cell")).hashCode(),
                Grid.newInstance(2, 2, new TestHeader("Header"), new TestCell("cell")).hashCode());
    }
    //</editor-fold>
}
