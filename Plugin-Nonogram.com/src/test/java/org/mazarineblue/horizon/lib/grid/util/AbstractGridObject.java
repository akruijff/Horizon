package org.mazarineblue.horizon.lib.grid.util;

import java.util.*;

public class AbstractGridObject {
    protected final String[] str;

    protected AbstractGridObject(String[] str) {
        this.str = str;
    }

    @Override
    public String toString() {
        StringJoiner joiner = new StringJoiner(", ");
        Arrays.stream(str).forEach(joiner::add);
        return joiner.toString();
    }

    @Override
    public boolean equals(Object obj) {
        return this == obj || obj != null && getClass() == obj.getClass() && equals((AbstractGridObject) obj);
    }

    private boolean equals(AbstractGridObject other) {
        return Arrays.equals(str, other.str);
    }

    @Override
    public int hashCode() {
        return Arrays.hashCode(str);
    }
}
