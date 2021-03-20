package org.mazarineblue.horizon.library.core;

import java.util.*;

public class Size implements Comparable<Size> {
    private final int width;
    private final int height;

    public Size(int width, int height) {
        this.width = width;
        this.height = height;
    }

    public int width() {
        return width;
    }

    public int height() {
        return height;
    }

    public int surface() {
        return width * height;
    }

    public Size add(Size s) {
        return new Size(width + s.width, height + s.height);
    }

    public Size subtract(Size s) {
        return new Size(width - s.width(), height - s.height());
    }

    public Size divide(int factor) {
        return new Size(width / factor, height / factor);
    }

    public Size multiply(int factor) {
        return new Size(factor * width, factor * height);
    }

    @Override
    public int compareTo(Size other) {
        int value = width - other.width;
        return value != 0 ? value : height - other.height;
    }

    @Override
    public boolean equals(Object obj) {
        return this == obj || obj != null && getClass() == obj.getClass() && equals((Size) obj);
    }

    private boolean equals(Size other) {
        return this.width == other.width && this.height == other.height;
    }

    @Override
    public int hashCode() {
        return Objects.hash(width, height);
    }

    @Override
    public String toString() {
        return "width=" + width + ", height=" + height + ", surface=" + width * height;
    }
}
