package org.mazarineblue.horizon.library.screenshot;

import org.mazarineblue.horizon.library.core.*;
import org.mazarineblue.horizon.library.screenshot.scaling.*;

import java.util.*;
import java.util.stream.*;

public interface Screenshot {
    static Screenshot create(Source source) {
        return new AbstractScreenshot(source);
    }

    Rectangle view();
    Point position();
    Size size();

    int pixel(Point p);
    int[] allPixels();
    IntStream pixels();
    <T> T image(Factory<T> factory);
    default Screenshot scale(Size newSize) {
        return scale(newSize, new NearestNeighborScaling());
    }
    Screenshot scale(Size newSize, Scaling strategy);
    Screenshot clip(Rectangle view);
    Screenshot edit(PixelUnaryOperator generator);
    Screenshot combine(Screenshot other, PixelBinaryOperator generator);
    List<Point> find(Screenshot template);
    List<Point> find(Screenshot lowerBounds, Screenshot upperBounds);

    interface Source {
        Point position();
        Size size();
        int[] pixels();
    }

    interface Factory<T> {
        T create(int width, int height, int[] pixels);
    }
}
