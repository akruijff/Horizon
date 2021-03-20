package org.mazarineblue.horizon.library.server;

import org.mazarineblue.horizon.library.screenshot.*;

import java.awt.image.*;

public class BufferedImageScreenshotFactory implements Screenshot.Factory<BufferedImage> {
    @Override
    public BufferedImage create(int width, int height, int[] pixels) {
        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_4BYTE_ABGR);
        image.setRGB(0, 0, width, height, pixels, 0, width);
        return image;
    }
}
