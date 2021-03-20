package org.mazarineblue.horizon.library.server;

import org.junit.jupiter.api.*;
import org.mazarineblue.horizon.library.core.*;
import org.mazarineblue.horizon.library.screenshot.*;

import java.awt.image.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mazarineblue.horizon.library.core.Color.*;

@DisplayName ("A BufferedImageScreenshotFactory")
public class BufferedImageScreenshotFactoryTest {
    @Test
    @DisplayName ("creates a proper BufferedImage when called with")
    public void test() {
        int[] expected = new int[]{RED.getRGB(), BLUE.getRGB(), YELLOW.getRGB(), BLACK.getRGB()};
        Screenshot screenshot = Screenshot.create(new InMemoryScreenshotSource(new Size(2, 2), expected));
        BufferedImage image = screenshot.image(new BufferedImageScreenshotFactory());
        assertArrayEquals(expected, getPixelsFrom(image));
    }

    private int[] getPixelsFrom(BufferedImage image) {
        int[] actual = new int[4];
        image.getRGB(0, 0, 2, 2, actual, 0, 2);
        return actual;
    }
}
