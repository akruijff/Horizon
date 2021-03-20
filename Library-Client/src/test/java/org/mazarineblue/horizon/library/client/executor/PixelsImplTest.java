package org.mazarineblue.horizon.library.client.executor;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.*;
import org.junit.jupiter.params.provider.*;
import org.mazarineblue.horizon.library.client.executor.exceptions.*;
import org.mazarineblue.horizon.library.core.*;

import java.util.stream.*;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName ("A pixel map")
public class PixelsImplTest {
    private static final int width = 4;
    private static final int height = 2;

    private static int index(int x, int y) {
        return index(x, y, true);
    }

    private static int index(int x, int y, boolean flag) {
        int outOfBoundIndex = flag ? PixelsImpl.NONE : width * height;
        return x < 0 || y < 0 || x >= width || y >= height ? outOfBoundIndex : width * y + x;
    }

    @Test
    public void creation() {
        PixelsImpl pixels = new PixelsImpl(width * height, (x, y) -> index(x, y));
        assertEquals(width * height, pixels.get().length);
    }

    @Test
    @DisplayName ("throws an exception while setting  an array of pixels if has a different length")
    public void set_exception() {
        assertThrows(PixelArrayNotRequiredLength.class, () -> {
            PixelsImpl pixels = new PixelsImpl(width * height, (x, y) -> index(x, y));
            pixels.set(new int[width * height + 1]);
        });
    }

    @Test
    @DisplayName ("sets an array of pixels if has the same length")
    public void set() {
        int[] expected = IntStream.range(0, width * height).toArray();
        PixelsImpl pixels = new PixelsImpl(width * height, (x, y) -> index(x, y));
        pixels.set(expected);
        assertArrayEquals(expected, pixels.get());
        assertNotSame(expected, pixels.get());
    }

    @ParameterizedTest
    @DisplayName ("throws an exception when trying to get a pixel that is outside of the map")
    @CsvSource (value = {
            "4, 0, false",
            "0, 2, true",
            "-1, 0, true",
            "0, -1, false",
    })
    public void getPixel_exceptions1(int xx, int yy, boolean flag) {
        assertThrows(PixelOutOfBounds.class, () -> {
            PixelsImpl pixels = new PixelsImpl(width * height, (x, y) -> index(x, y, flag));
            pixels.getPixel(new Point(xx, yy));
        });
    }

    @ParameterizedTest
    @DisplayName ("throws an exception when trying to set a pixel that is outside of the map")
    @CsvSource (value = {
            "4, 0, false",
            "0, 2, true",
            "-1, 0, true",
            "0, -1, false",
    })
    public void setPixel_exceptions(int xx, int yy, boolean flag) {
        assertThrows(PixelOutOfBounds.class, () -> {
            PixelsImpl pixels = new PixelsImpl(width * height, (x, y) -> index(x, y, flag));
            pixels.setPixel(new Point(xx, yy), new Color(1, 2, 3));
        });
    }

    @ParameterizedTest
    @CsvSource (value = {
            // point, setColor,            expectedColor
            "3, 1,   255, 128,   0,   0,     0,   0,   0,   0",
            "3, 1,   255, 128,   0,   1,     1,   0,   0,   1",
            "3, 1,   255, 128,   0, 128,   128,  64,   0, 128",
            "3, 1,   255, 128,   0, 254,   254, 127,   0, 254",
            "3, 1,   255, 128,   0, 255,   255, 128,   0, 255",
    })
    public void setPixel(int xx, int yy, int r, int g, int b, int a, int er, int eg, int eb, int ea) {
        Point p = new Point(xx, yy);
        PixelsImpl pixels = new PixelsImpl(width * height, (x, y) -> index(x, y));
        pixels.setPixel(p, new Color(r, g, b, a));
        assertEquals(new Color(er, eg, eb, ea), pixels.getPixel(p));
    }
}
