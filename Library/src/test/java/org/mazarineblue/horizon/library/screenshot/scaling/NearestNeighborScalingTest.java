package org.mazarineblue.horizon.library.screenshot.scaling;

import org.junit.jupiter.api.*;
import org.mazarineblue.horizon.library.core.*;
import org.mazarineblue.horizon.library.screenshot.*;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

public class NearestNeighborScalingTest {
    @Test
    public void test() {
        Size size = new Size(2, 3);
        Size scaledSize = new Size(4, 6);
        int[] pixels = pixels(
                "    RED,   GREEN," +
                        "BLUE,  YELLOW," +
                        "CYAN, MAGENTA");
        int[] expected = pixels(
                "    RED,    RED,  GREEN,   GREEN," +
                        " RED,    RED,  GREEN,   GREEN," +
                        "BLUE,  BLUE,  YELLOW,  YELLOW," +
                        "BLUE,  BLUE,  YELLOW,  YELLOW," +
                        "CYAN,  CYAN, MAGENTA, MAGENTA," +
                        "CYAN,  CYAN, MAGENTA, MAGENTA");

        Screenshot screenshot = new AbstractScreenshot(new InMemoryScreenshotSource(size, pixels));
        Screenshot scaled = screenshot.scale(scaledSize);
        int[] scaledPixels = scaled.allPixels();

        assertEquals(scaledSize.surface(), scaledPixels.length);
        assertArrayEquals(expected, scaledPixels);
    }

    private int[] pixels(String keys) {
        Map<String, Color> map = new HashMap<>();
        map.put("RED", Color.RED);
        map.put("GREEN", Color.GREEN);
        map.put("BLUE", Color.BLUE);
        map.put("YELLOW", Color.YELLOW);
        map.put("CYAN", Color.CYAN);
        map.put("MAGENTA", Color.MAGENTA);
        return Arrays.stream(keys.split(","))
                .map(String::trim)
                .map(map::get)
                .mapToInt(Color::getRGB)
                .toArray();
    }
}
