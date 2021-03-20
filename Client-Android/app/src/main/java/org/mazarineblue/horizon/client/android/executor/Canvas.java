package org.mazarineblue.horizon.client.android.executor;

// https://sodocumentation.net/android/topic/6214/creating-overlay--always-on-top--windows

import android.content.*;
import android.graphics.*;
import android.os.*;
import android.view.*;
import android.widget.*;
import org.mazarineblue.horizon.android.*;
import org.mazarineblue.horizon.library.client.application.entities.*;
import org.mazarineblue.horizon.library.client.executor.*;
import org.mazarineblue.horizon.library.core.*;

import static android.view.View.*;

public class Canvas {
    private static final Bitmap.Config FORMAT = Bitmap.Config.ARGB_8888;

    private final FrameLayout frameLayout;
    private final WindowManager windowManager;
    private final ImageView imageView;
    private Bitmap bitmap;

    public Canvas(Context context, Size size) {
        frameLayout = new FrameLayout(context);
        windowManager = addView(context, frameLayout);
        inflateView(context, R.layout.overlay, frameLayout);

        bitmap = Bitmap.createBitmap(size.width(), size.height(), FORMAT);
        imageView = frameLayout.findViewById(R.id.canvas);
    }

    private static WindowManager addView(Context context, FrameLayout frameLayout) {
        WindowManager.LayoutParams params = new WindowManager.LayoutParams(
                WindowManager.LayoutParams.WRAP_CONTENT,
                WindowManager.LayoutParams.WRAP_CONTENT,
                WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
                WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE | WindowManager.LayoutParams.FLAG_WATCH_OUTSIDE_TOUCH,
                PixelFormat.TRANSLUCENT);
        WindowManager windowManager = (WindowManager) context.getSystemService(Context.WINDOW_SERVICE);
        windowManager.addView(frameLayout, params);
        return windowManager;
    }

    private static void inflateView(Context context, int resource, ViewGroup group) {
        LayoutInflater layoutInflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        layoutInflater.inflate(R.layout.overlay, group);
    }

    public void clear() {
        bitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), FORMAT);
        fireUpdate();
    }

    private final Handler handler = new Handler(Looper.getMainLooper());

    public void draw(Figure... figures) {
        Pixels pixels = getPixels();
        for (Figure f : figures)
            f.draw(pixels);
        setPixels(pixels);
        handler.post(this::fireUpdate);
    }

    private PixelsImpl getPixels() {
        int width = bitmap.getWidth(), height = bitmap.getHeight();
        PixelsImpl pixels = new PixelsImpl(width * height, (x, y) -> x >= width || y >= height ? PixelsImpl.NONE : x + width * y);
        pixels.set(extractPixels(width, height));
        return pixels;
    }

    private int[] extractPixels(int width, int height) {
        int[] pixels = new int[width * height];
        bitmap.getPixels(pixels, 0, width, 0, 0, width, height);
        return pixels;
    }

    private void setPixels(Pixels pixels) {
        bitmap.setPixels(pixels.get(), 0, bitmap.getWidth(), 0, 0, bitmap.getWidth(), bitmap.getHeight());
    }

    private void fireUpdate() {
//        AtomicBoolean flag = new AtomicBoolean(false);
        handler.post(() ->{
            WindowManager.LayoutParams params = new WindowManager.LayoutParams(
                    WindowManager.LayoutParams.WRAP_CONTENT,
                    WindowManager.LayoutParams.WRAP_CONTENT,
                    WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
                    WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE | WindowManager.LayoutParams.FLAG_WATCH_OUTSIDE_TOUCH,
                    PixelFormat.TRANSLUCENT);
            params.height = bitmap.getHeight();
            params.width = bitmap.getWidth();
            windowManager.updateViewLayout(frameLayout, params);
            imageView.setVisibility(VISIBLE);
            imageView.setImageBitmap(bitmap);
            imageView.setImageAlpha(140);
            imageView.setEnabled(false);
//            flag.set(true);
        });
//        await().untilTrue(flag);
    }

    public void destroy() {
        if (frameLayout.isAttachedToWindow())
            windowManager.removeView(frameLayout);
    }
}
