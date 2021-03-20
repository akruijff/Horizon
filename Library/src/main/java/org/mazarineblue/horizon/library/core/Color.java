package org.mazarineblue.horizon.library.core;

import java.util.*;

public class Color implements Comparable<Color> {
    // All in sRGB space.
    public static final Color TRANSPARENT = new Color(0, 0, 0, 0);
    public static final Color WHITE = new Color(255, 255, 255);
    public static final Color LIGHT_GRAY = new Color(192, 192, 192);
    public static final Color GRAY = new Color(128, 128, 128);
    public static final Color DARK_GRAY = new Color(64, 64, 64);
    public static final Color BLACK = new Color(0, 0, 0);
    public static final Color RED = new Color(255, 0, 0);
    public static final Color PINK = new Color(255, 175, 175);
    public static final Color ORANGE = new Color(255, 200, 0);
    public static final Color YELLOW = new Color(255, 255, 0);
    public static final Color GREEN = new Color(0, 255, 0);
    public static final Color MAGENTA = new Color(255, 0, 255);
    public static final Color CYAN = new Color(0, 255, 255);
    public static final Color BLUE = new Color(0, 0, 255);

    private final int value;

    public Color(int rgb) {
        this.value = rgb;
    }

    public Color(int r, int g, int b) {
        this(r, g, b, 255);
    }

    public Color(int r, int g, int b, int a) {
        check(r, g, b, a);
        value = a << 24 | r << 16 | g << 8 | b << 0;
    }

    private void check(int r, int g, int b, int a) {
        String components = r < 0 || r > 255 ? "Red"
                : g < 0 || g > 255 ? " Green"
                : b < 0 || b > 255 ? " Blue"
                : a < 0 || a > 255 ? " Alpha"
                : null;
        if (components != null)
            throw new IllegalArgumentException("Color components are out of valid range: " + components);
    }

    public int getRed() {
        return (value >> 16) & 0xFF;
    }

    public int getGreen() {
        return (value >> 8) & 0xFF;
    }

    public int getBlue() {
        return (value >> 0) & 0xFF;
    }

    public int getAlpha() {
        return (value >> 24) & 0xff;
    }

    public boolean isTransparent() {
        return ((value >> 24) & 0xff) == 0;
    }

    public int getRGB() {
        return value;
    }

    @Override
    public int compareTo(Color other) {
        return value - other.value;
    }

    @Override
    public boolean equals(Object obj) {
        return this == obj || obj != null && getClass() == obj.getClass() && equals((Color) obj);
    }

    private boolean equals(Color other) {
        return this.value == other.value;
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }

    @Override
    public String toString() {
        return "r=" + getRed() + ", g=" + getGreen() + ", b=" + getBlue() + ", a=" + getAlpha();
    }
}
