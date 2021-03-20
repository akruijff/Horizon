package org.mazarineblue.horizon.library.core;

import java.util.*;
import java.util.stream.*;

import static java.lang.Math.*;

public class Rectangle implements Comparable<Rectangle> {
    private final int left, top, right, bottom;

    public Rectangle(int padding) {
        left = right = top = bottom = padding;
    }

    public Rectangle(int horizontal, int vertical) {
        left = right = horizontal;
        top = bottom = vertical;
    }

    public Rectangle(Point position, Size size) {
        right = (left = position.x()) + size.width() - 1;
        bottom = (top = position.y()) + size.height() - 1;
    }

    public Rectangle(Point a, Point b) {
        this(a.x(), a.y(), b.x(), b.y());
    }

    public Rectangle(int left, int top, int right, int bottom) {
        this.left = min(left, right);
        this.right = max(left, right);
        this.top = min(top, bottom);
        this.bottom = max(top, bottom);
    }

    public Point position() {
        return topLeft();
    }

    public Size size() {
        return new Size(right - left + 1, bottom - top + 1);
    }

    public int left() {
        return left;
    }

    public int top() {
        return top;
    }

    public int right() {
        return right;
    }

    public int bottom() {
        return bottom;
    }

    public Point topLeft() {
        return new Point(left, top);
    }

    public Point bottomLeft() {
        return new Point(left, bottom);
    }

    public Point topRight() {
        return new Point(right, top);
    }

    public Point bottomRight() {
        return new Point(right, bottom);
    }

    public Rectangle grow(Rectangle rectangle) {
        return new Rectangle(left - rectangle.left, top - rectangle.top, right + rectangle.right, bottom + rectangle.bottom);
    }

    public Rectangle shrink(Rectangle rectangle) {
        checkSize(rectangle); // We can not use the new rectangle object because it will swap the values
        return new Rectangle(left + rectangle.left, top + rectangle.top, right - rectangle.right, bottom - rectangle.bottom);
    }

    private void checkSize(Rectangle rectangle) {
        boolean negativeWidth = left + rectangle.left > right - rectangle.right;
        boolean negativeHeight = top + rectangle.top > bottom - rectangle.bottom;
        if (negativeWidth && negativeHeight)
            throw new IllegalArgumentException("The width and height of the shrunken rectangle may not be negative");
        if (negativeWidth)
            throw new IllegalArgumentException("The width of the shrunken rectangle can not be negative");
        if (negativeHeight)
            throw new IllegalArgumentException("The height of the shrunken rectangle can not be negative");
    }

    public List<Point> allPoints() {
        List<Point> list = new ArrayList<>();
        for (int j = top; j <= bottom; ++j)
            for (int i = left; i <= right; ++i)
                list.add(new Point(i, j));
        return list;
    }

    public Stream<Point> points() {
        int w = right - left + 1;
        int h = bottom - top + 1;
        return IntStream.range(0, w * h)
                .mapToObj(i -> new Point(left + i % w, top + i / w));
    }

    public boolean contains(Point p) {
        return left <= p.x() && p.x() <= right && top <= p.y() && p.y() <= bottom;
    }

    public boolean isWithin(Rectangle other) {
        return other.left <= left
                && other.top <= top
                && right <= other.right
                && bottom <= other.bottom;
    }

    @Override
    public int compareTo(Rectangle other) {
        int a = left - other.left;
        int b = top - other.top;
        int c = right - other.right;
        int d = bottom - other.bottom;
        return a != 0 ? a : b != 0 ? b : c != 0 ? c : d;
    }

    @Override
    public boolean equals(Object other) {
        return this == other || other != null && getClass() == other.getClass() && equals((Rectangle) other);
    }

    private boolean equals(Rectangle other) {
        return left == other.left && top == other.top && right == other.right && bottom == other.bottom;
    }

    @Override
    public int hashCode() {
        return Objects.hash(left, top, right, bottom);
    }

    @Override
    public String toString() {
        return "left=" + left + ", top=" + top + ", right=" + right + ", bottom=" + bottom;
    }
}
