package org.mazarineblue.horizon.library.server;

import org.junit.jupiter.api.*;
import org.mazarineblue.horizon.library.screenshot.*;

import java.awt.image.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mazarineblue.horizon.library.core.Color.*;

@DisplayName ("A BufferedImageScreenshotSource")
public class BufferedImageScreenshotSourceTest {
    @Test
    @DisplayName ("receives the width from the image")
    public void width() {
        for (int width = 1; width < 3; ++width) {
            BufferedImage image = new BufferedImage(width, 1, BufferedImage.TYPE_4BYTE_ABGR);
            Screenshot.Source source = new BufferedImageScreenshotSource(image);
            assertEquals(width, source.size().width());
        }
    }

    @Test
    @DisplayName ("receives the height from the image")
    public void height() {
        for (int height = 1; height < 3; ++height) {
            BufferedImage image = new BufferedImage(1, height, BufferedImage.TYPE_4BYTE_ABGR);
            Screenshot.Source source = new BufferedImageScreenshotSource(image);
            assertEquals(height, source.size().height());
        }
    }

    @Test
    @DisplayName ("receives the pixels from the image")
    public void pixels() {
        int[] expected = new int[]{RED.getRGB(), BLUE.getRGB(), YELLOW.getRGB(), BLACK.getRGB()};
        BufferedImage image = new BufferedImage(2, 2, BufferedImage.TYPE_4BYTE_ABGR);
        image.setRGB(0, 0, 2, 2, expected, 0, 2);
        Screenshot.Source source = new BufferedImageScreenshotSource(image);
        assertArrayEquals(expected, source.pixels());
    }
}
