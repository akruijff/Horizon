package org.mazarineblue.horizon.library.screenshot.util;

import org.mazarineblue.horizon.library.core.*;
import org.mazarineblue.horizon.library.screenshot.*;

import java.util.*;

public final class DummySource extends InMemoryScreenshotSource {
    public DummySource(int width, int height) {
        this(new Size(width, height));
    }

    public DummySource(Size size) {
        super(size);
    }

    public DummySource(Rectangle canvas) {
        this(canvas.position(), canvas.size());
    }

    public DummySource(Point position, Size size) {
        super(position, size);
    }

    public DummySource(Point position, Size size, int[] pixels) {
        super(position, size, pixels);
    }

    public DummySource fill(Color color) {
        return fill(color.getRGB());
    }

    public DummySource fill(int color) {
        int[] pixels = new int[size.width() * size.height()];
        Arrays.fill(pixels, color);
        return new DummySource(position, size, pixels);
    }

    public DummySource fill(Rectangle scope, Color color) {
        return fill(scope, color.getRGB());
    }

    public DummySource fill(Rectangle scope, int color) {
        int[] pixels = Arrays.copyOf(super.pixels, super.pixels.length);
        int startX = scope.position().x() - position.x(), endX = startX + scope.size().width();
        int startY = scope.position().y() - position.y(), endY = startY + scope.size().height();
        for (int y = startY; y < endY; ++y)
            for (int x = startX; x < endX; ++x)
                pixels[y * size.width() + x] = color;
        return new DummySource(position, size, pixels);
    }

    public DummySource setPixels(int x, int y, Color... colors) {
        int[] arr = Arrays.stream(colors).mapToInt(Color::getRGB).toArray();
        return setPixels(x, y, arr);
    }

    public DummySource setPixels(int x, int y, int... colors) {
        int[] pixels = Arrays.copyOf(super.pixels, super.pixels.length);
        for (int i = 0, n = colors.length; i < n; ++i)
            pixels[y * size.width() + x + i] = colors[i];
        return new DummySource(position, size, pixels);
    }
}
