package org.mazarineblue.horizon.library.screenshot;

import org.mazarineblue.horizon.library.core.*;

import java.util.*;
import java.util.function.*;

public class InMemoryScreenshotSource implements Screenshot.Source {
    protected final int[] pixels;
    protected final Point position;
    protected final Size size;

    public InMemoryScreenshotSource(Size size) {
        this(new Point(0, 0), size);
    }

    protected InMemoryScreenshotSource(Point position, Size size) {
        this.position = position;
        this.size = size;
        this.pixels = new int[size.surface()];
    }

    public InMemoryScreenshotSource(Size size, int[] pixels) {
        this(new Point(0, 0), size, pixels);
    }

    protected InMemoryScreenshotSource(Point position, Size size, int[] pixels) {
        this.position = position;
        this.size = size;
        this.pixels = Arrays.copyOf(pixels, pixels.length);
    }

    public InMemoryScreenshotSource(Size size, IntUnaryOperator generator) {
        this(new Point(0, 0), size, generator);
    }

    protected InMemoryScreenshotSource(Point position, Size size, IntUnaryOperator generator) {
        this.position = position;
        this.size = size;
        this.pixels = new int[size.surface()];
        Arrays.setAll(pixels, generator);
    }


    @Override
    public Point position() {
        return position;
    }

    @Override
    public Size size() {
        return size;
    }

    @Override
    public int[] pixels() {
        return Arrays.copyOf(pixels, pixels.length);
    }
}
