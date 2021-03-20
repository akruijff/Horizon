package org.mazarineblue.horizon.library.screenshot.operators;

import org.mazarineblue.horizon.library.screenshot.*;

import static java.lang.Math.*;

public class MultiplyPixelUnaryOperator implements PixelUnaryOperator {
    private final float factor;

    public MultiplyPixelUnaryOperator(float factor) {
        this.factor = factor;
    }

    @Override
    public int apply(int i, int pixel) {
        return max(0, min(255, round((pixel & 0xFF) * factor))) |
                max(0, min(255, round((pixel >> 8 & 0xFF) * factor))) << 8 |
                max(0, min(255, round((pixel >> 16 & 0xFF) * factor))) << 16 |
                max(0, min(255, round((pixel >> 24 & 0xFF) * factor))) << 24;
    }
}
