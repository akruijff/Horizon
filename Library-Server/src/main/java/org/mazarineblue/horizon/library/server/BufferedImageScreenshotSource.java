package org.mazarineblue.horizon.library.server;

import org.mazarineblue.horizon.library.core.*;
import org.mazarineblue.horizon.library.screenshot.*;

import java.awt.image.*;

public class BufferedImageScreenshotSource extends InMemoryScreenshotSource {
    public BufferedImageScreenshotSource(BufferedImage image) {
        super(new Size(image.getWidth(), image.getHeight()), pixels(image));
    }

    private static int[] pixels(BufferedImage screenshot) {
        int width = screenshot.getWidth(), height = screenshot.getHeight();
        final int[] pixels = new int[width * height];
        screenshot.getRGB(0, 0, width, height, pixels, 0, width);
        return pixels;
    }
}
