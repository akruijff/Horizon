package org.mazarineblue.horizon.library.core;

import org.mazarineblue.horizon.library.core.exceptions.*;

import java.util.*;

public class Point implements Comparable<Point> {
    private final int x;
    private final int y;

    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int x() {
        return x;
    }

    public int y() {
        return y;
    }

    public int index(Size size) {
        if (size.width() < 0 || size.height() < 0)
            throw new SizeRequiresPositiveValues(size);
        if (x < 0 || y < 0 || x >= size.width() || y >= size.height())
            throw new PointOutsideArea(size);
        return size.width() * y + x;
    }

    public Point add(Point p) {
        return new Point(x + p.x, y + p.y);
    }

    public Point subtract(Point p) {
        return new Point(x - p.x, y - p.y);
    }

    @Override
    public int compareTo(Point other) {
        int value = x - other.x;
        return value != 0 ? value : y - other.y;
    }

    @Override
    public boolean equals(Object obj) {
        return this == obj || obj != null && getClass() == obj.getClass() && equals((Point) obj);
    }

    private boolean equals(Point other) {
        return this.x == other.x && this.y == other.y;
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }

    @Override
    public String toString() {
        return "x=" + x + ", y=" + y;
    }
}
