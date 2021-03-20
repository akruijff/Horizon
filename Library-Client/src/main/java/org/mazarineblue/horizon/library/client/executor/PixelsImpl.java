package org.mazarineblue.horizon.library.client.executor;

import org.mazarineblue.horizon.library.client.application.entities.*;
import org.mazarineblue.horizon.library.client.executor.exceptions.*;
import org.mazarineblue.horizon.library.core.*;

import java.util.*;
import java.util.function.*;

public class PixelsImpl implements Pixels {
    public static final Integer NONE = -1;
    private final int[] pixels;
    private final BiFunction<Integer, Integer, Integer> point2Index;

    public PixelsImpl(int capacity, BiFunction<Integer, Integer, Integer> point2Index) {
        this.pixels = new int[capacity];
        this.point2Index = point2Index;
    }

    public void set(int[] pixels) {
        if (this.pixels.length != pixels.length)
            throw new PixelArrayNotRequiredLength(this.pixels.length);
        System.arraycopy(pixels, 0, this.pixels, 0, pixels.length);
    }

    @Override
    public void setPixel(Point point, Color color) {
        int index = point2Index.apply(point.x(), point.y());
        if (index < 0 || index >= pixels.length)
            throw new PixelOutOfBounds();
        pixels[index] = merge(pixels[index], color);
    }

    private int merge(int oldColor, Color newColor) {
        int alpha = newColor.getAlpha();
        return alpha <= 0 ? oldColor
                : alpha >= 255 ? newColor.getRGB()
                : mergeCalculation(oldColor, newColor.getRGB());
    }

    private int mergeCalculation(int oldColor, int newColor) {
        int aA = getAlpha(oldColor), rA = getRed(oldColor), gA = getGreen(oldColor), bA = getBlue(oldColor);
        int aB = getAlpha(newColor), rB = getRed(newColor), gB = getGreen(newColor), bB = getBlue(newColor);
        int aOut = aB + aA * (255 - aB) / 255;
        int rOut = rB * aB / 255 + rA * aA / 255 * (255 - aB) / 255;
        int gOut = gB * aB / 255 + gA * aA / 255 * (255 - aB) / 255;
        int bOut = bB * aB / 255 + bA * aA / 255 * (255 - aB) / 255;
        return (rOut << 16) + (gOut << 8) + bOut + (aOut << 24);
    }

    private static int getAlpha(int color) {
        return (color >> 24) & 0xFF;
    }

    private static int getRed(int color) {
        return (color >> 16) & 0xFF;
    }

    private static int getGreen(int color) {
        return (color >> 8) & 0xFF;
    }

    private static int getBlue(int color) {
        return color & 0xFF;
    }

    public int[] get() {
        return Arrays.copyOf(pixels, pixels.length);
    }

    public Color getPixel(Point point) {
        int index = point2Index.apply(point.x(), point.y());
        if (index < 0 || index >= pixels.length)
            throw new PixelOutOfBounds();
        return new Color(pixels[index]);
    }
}
