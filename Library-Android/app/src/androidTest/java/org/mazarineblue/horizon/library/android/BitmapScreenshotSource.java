package org.mazarineblue.horizon.library.android;

import android.graphics.*;
import org.mazarineblue.horizon.library.screenshot.*;

public class BitmapScreenshotSource extends InMemoryScreenshotSource {
    public BitmapScreenshotSource(Bitmap screenshot) {
        super(screenshot.getWidth(), screenshot.getHeight(), pixels(screenshot));
    }

    private static int[] pixels(Bitmap screenshot) {
        int width = screenshot.getWidth(), height = screenshot.getHeight();
        int[] pixels = new int[width * height];
        screenshot.getPixels(pixels, 0, width, 0, 0, width, height);
        return pixels;
    }
}
