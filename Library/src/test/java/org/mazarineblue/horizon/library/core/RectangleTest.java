package org.mazarineblue.horizon.library.core;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.*;
import org.junit.jupiter.params.provider.*;
import org.mazarineblue.horizon.library.util.*;

import java.util.*;
import java.util.stream.*;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName ("A rectangle")
public class RectangleTest {
    @Test
    @DisplayName ("can be created using one integer")
    public void creation1() {
        Rectangle r = new Rectangle(1);
        assertEquals(1, r.left());
        assertEquals(1, r.top());
        assertEquals(1, r.right());
        assertEquals(1, r.bottom());
    }

    @Test
    @DisplayName ("can be created using two integers")
    public void creation2() {
        Rectangle r = new Rectangle(1, 2);
        assertEquals(1, r.left());
        assertEquals(2, r.top());
        assertEquals(1, r.right());
        assertEquals(2, r.bottom());
    }

    @Test
    @DisplayName ("can be created using four integers")
    public void creation4() {
        Rectangle r = new Rectangle(1, 2, 3, 4);
        assertEquals(1, r.left());
        assertEquals(2, r.top());
        assertEquals(3, r.right());
        assertEquals(4, r.bottom());
    }

    @Test
    @DisplayName ("can be created using a position and size")
    public void creationPositionAndSize() {
        Rectangle r = new Rectangle(new Point(1, 2), new Size(2, 2));
        assertEquals(1, r.left());
        assertEquals(2, r.top());
        assertEquals(2, r.right());
        assertEquals(3, r.bottom());
    }

    @ParameterizedTest
    @DisplayName ("can be created using a position and size")
    @CsvSource (value = {
            "1, 2, 3, 4",
            "1, 4, 3, 2",
            "3, 4, 1, 2",
            "3, 2, 1, 4",
    })
    public void creationTwoPoints(int x1, int y1, int x2, int y2) {
        Rectangle r = new Rectangle(new Point(x1, y1), new Point(x2, y2));
        assertEquals(1, r.left());
        assertEquals(2, r.top());
        assertEquals(3, r.right());
        assertEquals(4, r.bottom());
    }

    @Test
    @DisplayName ("can return the left value")
    public void left() {
        Rectangle r = new Rectangle(1, 2, 3, 4);
        assertEquals(1, r.left());
    }

    @Test
    @DisplayName ("can return the top value")
    public void top() {
        Rectangle r = new Rectangle(1, 2, 3, 4);
        assertEquals(2, r.top());
    }

    @Test
    @DisplayName ("can return the right value")
    public void right() {
        Rectangle r = new Rectangle(1, 2, 3, 4);
        assertEquals(3, r.right());
    }

    @Test
    @DisplayName ("can return the bottom value")
    public void bottom() {
        Rectangle r = new Rectangle(1, 2, 3, 4);
        assertEquals(4, r.bottom());
    }

    @Test
    @DisplayName ("can return the position of the rectangle")
    public void position() {
        Rectangle r = new Rectangle(1, 2, 3, 4);
        assertEquals(new Point(1, 2), r.position());
    }

    @Test
    @DisplayName ("can return the size of the rectangle")
    public void size() {
        Rectangle r = new Rectangle(1, 2, 3, 5);
        assertEquals(new Size(3, 4), r.size());

    }

    @Test
    @DisplayName ("can return the top left point of the rectangle")
    public void topLeft() {
        Rectangle r = new Rectangle(1, 2, 3, 4);
        assertEquals(new Point(1, 2), r.topLeft());
    }

    @Test
    @DisplayName ("can return the top right point of the rectangle")
    public void topRight() {
        Rectangle r = new Rectangle(1, 2, 3, 4);
        assertEquals(new Point(3, 2), r.topRight());
    }

    @Test
    @DisplayName ("can return the bottom left point of the rectangle")
    public void bottomLeft() {
        Rectangle r = new Rectangle(1, 2, 3, 4);
        assertEquals(new Point(1, 4), r.bottomLeft());
    }

    @Test
    @DisplayName ("returns the bottom right point of the rectangle")
    public void bottomRight() {
        Rectangle r = new Rectangle(1, 2, 3, 4);
        assertEquals(new Point(3, 4), r.bottomRight());
    }

    @Test
    @DisplayName ("can be be grown")
    public void grown() {
        Rectangle r = new Rectangle(1, 2, 3, 4);
        assertEquals(new Rectangle(0, 1, 4, 5), r.grow(new Rectangle(1, 1, 1, 1)));
    }

    @Test
    @DisplayName ("can be be shrunken")
    public void shrink() {
        Rectangle r = new Rectangle(1, 2, 3, 4);
        assertEquals(new Rectangle(2, 3, 2, 3), r.shrink(new Rectangle(1, 1, 1, 1)));
    }

    @ParameterizedTest
    @DisplayName ("that is shrunken can not have a negative with or size")
    @CsvSource (value = {
            "3, 0, 0, 0",
            "0, 3, 0, 0",
            "0, 0, 3, 0",
            "0, 0, 0, 3",
            "3, 3, 0, 0",
            "0, 0, 3, 3",
    })
    public void shrink_negativeSize(int left, int top, int right, int bottom) {
        assertThrows(IllegalArgumentException.class, () -> {
            Rectangle r = new Rectangle(1, 2, 3, 4);
            r.shrink(new Rectangle(left, top, right, bottom));
        });
    }

    @Test
    @DisplayName ("can return a list of points")
    public void allPoints() {
        Rectangle r = new Rectangle(1, 2, 3, 4);
        List<Point> expected = new ArrayList<>(r.size().surface());
        for (int j = r.top(); j <= r.bottom(); ++j)
            for (int i = r.left(); i <= r.right(); ++i)
                expected.add(new Point(i, j));
        assertEquals(expected, r.allPoints());
    }

    @Test
    @DisplayName ("can return a stream of points")
    public void points() {
        Rectangle r = new Rectangle(1, 2, 3, 4);
        List<Point> expected = new ArrayList<>(r.size().surface());
        for (int j = r.top(); j <= r.bottom(); ++j)
            for (int i = r.left(); i <= r.right(); ++i)
                expected.add(new Point(i, j));
        assertEquals(expected, r.points().collect(Collectors.toList()));
    }

    @ParameterizedTest
    @DisplayName("can be queried if a point is within it")
    @CsvSource(value={
            "0, 2, false",
            "1, 1, false",
            "1, 2, true",
            "3, 4, true",
            "4, 4, false",
            "3, 5, false",
    })
    public void contains(int x, int y, boolean expected) {
        Rectangle r = new Rectangle(1, 2, 3, 4);
        assertEquals(expected, r.contains(new Point(x, y)));
    }

    @ParameterizedTest
    @DisplayName ("can be queried if another rectangle is within it")
    @CsvSource (value = {
            "10, 20, 30, 40, true",
            "11, 20, 30, 40, true",
            "10, 21, 30, 40, true",
            "10, 20, 29, 40, true",
            "10, 20, 30, 39, true",
            " 9, 20, 30, 40, false",
            "10, 19, 30, 40, false",
            "10, 20, 31, 40, false",
            "10, 20, 30, 41, false",
    })
    public void isWithin(int left, int top, int right, int bottom, boolean expected) {
        Rectangle larger = new Rectangle(10, 20, 30, 40);
        Rectangle smaller = new Rectangle(left, top, right, bottom);
        assertEquals(expected, smaller.isWithin(larger));
    }

    @ParameterizedTest
    @DisplayName ("can be compared to another rectangle")
    @CsvSource (value = {
            "1, 2, 3, 4, zero",
            "0, 2, 3, 4, positive",
            "2, 2, 3, 4, negative",
            "1, 1, 3, 4, positive",
            "1, 3, 3, 4, negative",
            "1, 2, 2, 4, positive",
            "1, 2, 4, 4, negative",
            "1, 2, 3, 3, positive",
            "1, 2, 3, 5, negative",
    })
    public void compareTo(int left, int top, int right, int bottom, String expected) {
        Rectangle a = new Rectangle(1, 2, 3, 4);
        Rectangle b = new Rectangle(left, top, right, bottom);
        assertEquals(expected, TestUtil.compareTo(a, b));
    }

    @Nested
    @DisplayName("testing equals and hashcode")
    public class EqualsAndHashcode extends org.mazarineblue.horizon.test.EqualsAndHashcode<Rectangle> {
        @Override
        protected Rectangle baseline() {
            return new Rectangle(1, 2, 3, 4);
        }

        @Override
        protected Stream<Entry<Rectangle>> other() {
            return Stream.of(
                    new Entry<>(new Rectangle(1, 2, 3, 4), true),
                    new Entry<>(new Rectangle(2, 2, 3, 4), false),
                    new Entry<>(new Rectangle(1, 3, 3, 4), false),
                    new Entry<>(new Rectangle(1, 2, 4, 4), false),
                    new Entry<>(new Rectangle(1, 2, 3, 5), false));
        }
    }

    @Test
    @DisplayName ("can be converted to a string")
    public void string() {
        Rectangle r = new Rectangle(1, 2, 3, 4);
        assertEquals("left=1, top=2, right=3, bottom=4", r.toString());
    }
}
