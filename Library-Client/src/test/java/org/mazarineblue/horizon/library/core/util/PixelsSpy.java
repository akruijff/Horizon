package org.mazarineblue.horizon.library.core.util;

import org.junit.jupiter.api.*;
import org.mazarineblue.horizon.library.client.application.entities.*;
import org.mazarineblue.horizon.library.core.*;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class PixelsSpy implements Pixels {
    private final Color[][] actual;

    public PixelsSpy(Size size) {
        actual = new Color[size.height()][size.width()];
    }

    @Override
    public void setPixel(Point point, Color color) {
        actual[point.y()][point.x()] = color;
    }

    public int[] get() {
        return Arrays.stream(actual)
                .flatMap((Function<Color[], Stream<Color>>) Arrays::stream)
                .mapToInt(Color::getRGB)
                .toArray();
    }

    public void assertEquals(Color[][] expected) {
        Assertions.assertEquals(expected.length, actual.length);
        for (int j = 0, m = expected.length; j < m; ++j) {
            Assertions.assertEquals(expected[j].length, actual[j].length, "Pixel column <" + j + "> length");
            for (int i = 0, n = expected[j].length; i < n; ++i)
                Assertions.assertEquals(expected[j][i], actual[j][i], "Pixel at <" + i + ", " + j + ">");
        }
    }

    @Override
    public String toString() {
        return "PixelsSpy{" +
                "actual=" + Arrays.toString(actual) +
                '}';
    }
}
