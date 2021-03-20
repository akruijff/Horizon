package org.mazarineblue.horizon.library.android;

import android.graphics.*;
import org.mazarineblue.horizon.library.screenshot.*;

public class BitmapScreenshotFactory implements Screenshot.Factory<Bitmap> {
    @Override
    public Bitmap create(int width, int height, int[] pixels) {
        Bitmap bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        bitmap.setPixels(pixels, 0, width, 0, 0, width, height);
        return bitmap;
    }
}
