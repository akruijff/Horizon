package org.mazarineblue.horizon.library.core;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.*;
import org.junit.jupiter.params.provider.*;
import org.mazarineblue.horizon.library.core.exceptions.*;
import org.mazarineblue.horizon.library.util.*;

import java.util.stream.*;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName ("A point")
public class PointTest {
    @Test
    @DisplayName ("can be created using one integer")
    public void creation1() {
        Point p = new Point(1, 2);
        assertEquals(1, p.x());
        assertEquals(2, p.y());
    }

    @ParameterizedTest
    @CsvSource (value = {
            "-1,  0, 1, 1",
            " 0, -1, 1, 1",
            " 1,  0, 1, 1",
            " 0,  1, 1, 1",
    })
    public void index_exception_point(int x, int y, int width, int height) {
        assertThrows(PointOutsideArea.class, () -> {
            Point p = new Point(x, y);
            Size size = new Size(width, height);
            p.index(size);
        });
    }

    @ParameterizedTest
    @CsvSource (value = {
            "0, 0, -1,  0",
            "0, 0,  0, -1",
    })
    public void index_exception_size(int x, int y, int width, int height) {
        assertThrows(SizeRequiresPositiveValues.class, () -> {
            Point p = new Point(x, y);
            Size size = new Size(width, height);
            p.index(size);
        });
    }

    @ParameterizedTest
    @CsvSource (value = {
            "0, 0, 3, 4,  0",
            "1, 0, 3, 4,  1",
            "0, 1, 3, 4,  3",
            "2, 3, 3, 4, 11",
    })
    public void index(int x, int y, int width, int height, int expected) {
        Point p = new Point(x, y);
        Size size = new Size(width, height);
        assertEquals(expected, p.index(size));
    }

    @Test
    @DisplayName ("can be added to another point")

    public void add() {
        Point a = new Point(1, 2);
        Point b = new Point(3, 4);
        Point expected = new Point(4, 6);
        assertEquals(expected, a.add(b));
    }

    @Test
    @DisplayName ("can be subtracted from another point")
    public void subtract() {
        Point a = new Point(1, 2);
        Point b = new Point(3, 4);
        Point expected = new Point(-2, -2);
        assertEquals(expected, a.subtract(b));
    }

    @ParameterizedTest
    @DisplayName ("can be compared to another point")
    @CsvSource (value = {
            "1, 2, zero",
            "0, 2, positive",
            "2, 2, negative",
            "1, 1, positive",
            "1, 3, negative",
    })
    public void compareTo(int x, int y, String expected) {
        Point a = new Point(1, 2);
        Point b = new Point(x, y);
        assertEquals(expected, TestUtil.compareTo(a, b));
    }

    @Nested
    @DisplayName ("testing equals and hashcode")
    public class EqualsAndHashcode extends org.mazarineblue.horizon.test.EqualsAndHashcode<Point> {
        @Override
        protected Point baseline() {
            return new Point(1, 2);
        }

        @Override
        protected Stream<Entry<Point>> other() {
            return Stream.of(
                    new Entry<>(new Point(1, 2), true),
                    new Entry<>(new Point(2, 2), false),
                    new Entry<>(new Point(1, 3), false));
        }
    }

    @Test
    @DisplayName ("can be converted to a string")
    public void string() {
        Point p = new Point(1, 2);
        assertEquals("x=1, y=2", p.toString());
    }
}
