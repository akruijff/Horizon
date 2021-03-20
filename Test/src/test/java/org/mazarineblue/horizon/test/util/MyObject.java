package org.mazarineblue.horizon.test.util;

import java.util.*;

public class MyObject {
    private final int x, y;

    public MyObject(int x, int y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public boolean equals(Object other) {
        return this == other || other != null && getClass() == other.getClass() && equals((MyObject) other);
    }

    private boolean equals(MyObject other) {
        return x == other.x && y == other.y;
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
