package org.mazarineblue.horizon.library.screenshot.scaling;

import org.mazarineblue.horizon.library.core.*;
import org.mazarineblue.horizon.library.screenshot.*;

import java.util.*;
import java.util.function.*;

import static java.lang.Math.*;

public class NearestNeighborScaling implements Scaling {
    @Override
    public Screenshot scale(Screenshot original, Size newSize) {
        int[] newPixels = newPixels(original, newSize);
        return new AbstractScreenshot(new InMemoryScreenshotSource(newSize, newPixels));
    }

    private static int[] newPixels(Screenshot original, Size newSize) {
        int[] originalPixels = original.allPixels();
        IntUnaryOperator getOriginalIndex = newIndex -> originalIndex(newIndex, original.size(), newSize);
        IntUnaryOperator getPixel = originalIndex -> originalPixels[originalIndex];
        return newPixels(newSize, getOriginalIndex.andThen(getPixel));
    }

    private static int[] newPixels(Size newSize, IntUnaryOperator generator) {
        int[] newPixels = new int[newSize.surface()];
        Arrays.setAll(newPixels, generator);
        return newPixels;
    }

    private static int originalIndex(int newIndex, Size originalSize, Size newSize) {
        Point newPoint = new Point(newIndex % newSize.width(), newIndex / newSize.width());
        Point originalPoint = originalPoint(newPoint, originalSize, newSize);
        return originalPoint.index(originalSize);
    }

    private static Point originalPoint(Point newPoint, Size originalSize, Size newSize) {
        int i = calculate(newPoint.x(), originalSize.width(), newSize.width());
        int j = calculate(newPoint.y(), originalSize.height(), newSize.height());
        return new Point(i, j);
    }

    private static int calculate(int newPoint, int originalSize, int newSize) {
        int round = newPoint * originalSize / newSize;
        return max(0, min(newSize - 1, round));
    }
}
