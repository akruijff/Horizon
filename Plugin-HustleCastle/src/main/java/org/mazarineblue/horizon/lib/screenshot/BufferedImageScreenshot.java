package org.mazarineblue.horizon.lib.screenshot;

import org.mazarineblue.horizon.lib.server.*;

import javax.imageio.*;
import java.io.*;

public class BufferedImageScreenshot {
    public static Screenshot create(InputStream input) throws IOException {
        return Screenshot.create(new BufferedImageScreenshotSource(ImageIO.read(input)));
    }
}
