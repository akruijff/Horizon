package org.mazarineblue.horizon.library.core;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.*;
import org.junit.jupiter.params.provider.*;
import org.mazarineblue.horizon.library.util.*;

import java.util.stream.*;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName ("A color")
public class ColorTest {
    @Test
    @DisplayName ("can be created using one integer")
    public void creation1() {
        Color c = new Color(1);
        assertEquals(1, c.getRGB());
    }

    @Test
    @DisplayName ("can be created using three integers representing rgb values")
    public void creation3() {
        Color c = new Color(1, 2, 3);
        assertEquals(255, c.getAlpha());
        assertEquals(1, c.getRed());
        assertEquals(2, c.getGreen());
        assertEquals(3, c.getBlue());
    }

    @ParameterizedTest
    @DisplayName ("can be created using four integers representing rgba values")
    @CsvSource (value = {
            "1, 2, 3, 4",
            "0, 0, 0, 0",
            "255, 255, 255, 255",
    })
    public void creation4(int r, int g, int b, int a) {
        Color c = new Color(r, g, b, a);
        assertEquals(a, c.getAlpha());
        assertEquals(r, c.getRed());
        assertEquals(g, c.getGreen());
        assertEquals(b, c.getBlue());
    }

    @ParameterizedTest
    @DisplayName ("can be created using four integers representing rgba values")
    @CsvSource (value = {
            " -1,   0,  0,  0",
            "  0,  -1,  0,  0",
            "  0,   0, -1,  0",
            "  0,   0,  0, -1",
            "256, 255, 255, 255",
            "255, 256, 255, 255",
            "255, 255, 256, 255",
            "255, 255, 255, 256",
    })
    public void creationExceptions(int r, int g, int b, int a) {
        assertThrows(IllegalArgumentException.class, () -> new Color(r, g, b, a));
    }

    @ParameterizedTest
    @DisplayName ("can be compared to another another")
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
    public void compareTo(int r, int g, int b, int a, String expected) {
        Color aa = new Color(1, 2, 3, 4);
        Color bb = new Color(r, g, b, a);
        assertEquals(expected, TestUtil.compareTo(aa, bb));
    }

    @Nested
    @DisplayName("testing equals and hashcode")
    public class EqualsAndHashcode extends org.mazarineblue.horizon.test.EqualsAndHashcode<Color> {
        @Override
        protected Color baseline() {
            return new Color(1, 2, 3, 4);
        }

        @Override
        protected Stream<Entry<Color>> other() {
            return Stream.of(
                    new Entry<>(new Color(1, 2, 3, 4), true),
                    new Entry<>(new Color(2, 2, 3, 4), false),
                    new Entry<>(new Color(1, 3, 3, 4), false),
                    new Entry<>(new Color(1, 2, 4, 4), false),
                    new Entry<>(new Color(1, 2, 3, 5), false));
        }
    }
}
