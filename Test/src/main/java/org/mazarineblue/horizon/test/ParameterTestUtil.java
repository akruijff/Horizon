package org.mazarineblue.horizon.test;

public class ParameterTestUtil {
    public static <T extends Comparable<T>> String compareTo(T left, T right) {
        int result = left.compareTo(right);
        return result < 0 ? "negative" : result == 0 ? "zero" : "positive";
    }
}
