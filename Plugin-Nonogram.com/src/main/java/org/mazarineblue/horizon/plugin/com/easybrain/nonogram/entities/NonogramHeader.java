package org.mazarineblue.horizon.plugin.com.easybrain.nonogram.entities;

import org.mazarineblue.horizon.lib.grid.*;

import java.util.*;

public class NonogramHeader implements Header {
    private final int[] sizes;

    public static NonogramHeader[] toHeader(int[]... values) {
        NonogramHeader[] arr = new NonogramHeader[values.length];
        Arrays.setAll(arr, i -> new NonogramHeader(values[i]));
        return arr;
    }

    public NonogramHeader(int... sizes) {
        this.sizes = sizes;
    }

    @Override
    public int length() {
        return sizes.length;
    }

    public int[] sizes() {
        return sizes;
    }

    @Override
    public boolean equals(Object obj) {
        return this == obj || obj != null && getClass() == obj.getClass() && equals((NonogramHeader) obj);
    }

    private boolean equals(NonogramHeader other) {
        return Arrays.equals(sizes, other.sizes);
    }

    @Override
    public int hashCode() {
        return Objects.hash(sizes);
    }

    @Override
    public String toString(int index) {
        return index < 0 || index >= sizes.length ? "" : String.valueOf(sizes[index]);
    }

    @Override
    public String toString() {
        if (sizes.length == 0)
            return "";
        StringBuilder builder = new StringBuilder();
        builder.append(sizes[0]);
        for (int i = 1, n = sizes.length; i < n; ++i)
            builder.append(" ").append(sizes[i]);
        return builder.toString();
    }
}
