package org.mazarineblue.horizon.library.instruction;

import java.util.*;

public class Stroke {
    private final int value;

    public Stroke(int value) {
        this.value = value;
    }

    public int get() {
        return value;
    }


    @Override
    public String toString() {
        return Integer.toString(value);
    }

    @Override
    public boolean equals(Object obj) {
        return this == obj ||  obj != null && getClass() == obj.getClass() && equals((Stroke) obj);
    }

    private boolean equals(Stroke other) {
        return this.value == other.value;
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }
}
