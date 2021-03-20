package org.mazarineblue.horizon.library.util;

public class TestUtil {
    public static <T extends Comparable<T>> String compareTo(T left, T right) {
        int result = left.compareTo(right);
        return result < 0 ? "negative" : result == 0 ? "zero" : "positive";
    }
}
