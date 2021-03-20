package org.mazarineblue.horizon.server.plugins;

import org.mazarineblue.horizon.library.screenshot.*;
import org.mazarineblue.horizon.library.server.*;

import javax.imageio.*;
import java.awt.image.*;
import java.io.*;

public class DiskFilesystem implements Filesystem {
    private final File dir = new File("screenshots");

    @Override
    public void init() {
        dir.mkdirs();
    }

    @Override
    public void save(String name, Screenshot screenshot) {
        try {
            RenderedImage image = screenshot.image(new BufferedImageScreenshotFactory());
            File file = new File(dir, name);
            ImageIO.write(image, "png", file);
        } catch (IOException e) {
            // This is an best effect try. We can not pass a callback
            // in the constructor nor call a method after calling.
        }
    }
}
