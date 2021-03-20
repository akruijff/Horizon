package org.mazarineblue.horizon.library.core;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.*;
import org.junit.jupiter.params.provider.*;
import org.mazarineblue.horizon.library.util.*;

import java.util.stream.*;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName ("A size")
public class SizeTest {
    @Test
    @DisplayName ("can be created using two integers")
    public void creation2() {
        Size s = new Size(2, 3);
        assertEquals(2, s.width());
        assertEquals(3, s.height());
        assertEquals(6, s.surface());
    }

    @Test
    @DisplayName ("can be added to another size")
    public void add() {
        Size a = new Size(1, 2);
        Size b = new Size(3, 4);
        Size expected = new Size(4, 6);
        assertEquals(expected, a.add(b));
    }

    @Test
    @DisplayName ("can be subtracted from another size")
    public void subtract() {
        Size a = new Size(1, 2);
        Size b = new Size(3, 4);
        Size expected = new Size(-2, -2);
        assertEquals(expected, a.subtract(b));
    }

    @Test
    @DisplayName ("can be integer divided by a factor")
    public void divide() {
        Size s = new Size(2, 4);
        Size expected = new Size(1, 2);
        assertEquals(expected, s.divide(2));
    }

    @Test
    @DisplayName ("can be integer multiplied by a factor")
    public void multiplied() {
        Size s = new Size(1, 2);
        Size expected = new Size(2, 4);
        assertEquals(expected, s.multiply(2));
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
        Size a = new Size(1, 2);
        Size b = new Size(x, y);
        assertEquals(expected, TestUtil.compareTo(a, b));
    }

    @Nested
    @DisplayName ("testing equals and hashcode")
    public class EqualsAndHashcode extends org.mazarineblue.horizon.test.EqualsAndHashcode<Size> {
        @Override
        protected Size baseline() {
            return new Size(1, 2);
        }

        @Override
        protected Stream<Entry<Size>> other() {
            return Stream.of(
                    new Entry<>(new Size(1, 2), true),
                    new Entry<>(new Size(2, 2), false),
                    new Entry<>(new Size(1, 3), false));
        }
    }


    @Test
    @DisplayName ("can be converted to a string")
    public void string() {
        Size s = new Size(2, 3);
        assertEquals("width=2, height=3, surface=6", s.toString());
    }
}
