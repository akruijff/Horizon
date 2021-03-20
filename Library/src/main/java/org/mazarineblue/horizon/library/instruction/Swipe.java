package org.mazarineblue.horizon.library.instruction;

import org.mazarineblue.horizon.library.core.*;

import java.util.*;

public class Swipe {
    private final Point start;
    private final Point end;

    public Swipe(Point start, Point end) {
        this.start = start;
        this.end = end;
    }

    public Point start() {
        return start;
    }

    public Point end() {
        return end;
    }

    @Override
    public boolean equals(Object obj) {
        return this == obj || obj != null && getClass() == obj.getClass() && equals((Swipe) obj);
    }

    private boolean equals(Swipe other) {
        return Objects.equals(this.start, other.start) && Objects.equals(this.end, other.end);
    }

    @Override
    public int hashCode() {
        return Objects.hash(start, end);
    }

    public String toString() {
        return toString(start) + " -> " + toString(end);
    }

    private static String toString(Point p) {
        return "(" + p.x() + ", " + p.y() + ")";
    }
}
