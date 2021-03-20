package org.mazarineblue.horizon.library.util;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.*;
import org.junit.jupiter.params.provider.*;

import java.util.stream.*;

import static org.junit.jupiter.api.Assertions.*;

@TestInstance (TestInstance.Lifecycle.PER_CLASS)
public abstract class EqualsAndHashcode<T> {
    protected abstract T baseline();

    protected abstract Stream<Entry<T>> other();

    @Test
    @DisplayName ("is not equals to null")
    public void toNull() {
        T baseline = baseline();
        assertNotEquals(baseline, null);
    }

    @Test
    @DisplayName ("is not equals to a string")
    public void string() {
        T baseline = baseline();
        assertNotEquals(baseline, "");
        assertNotEquals(baseline.hashCode(), "".hashCode());
    }

    @ParameterizedTest
    @DisplayName ("is equals to the same type if it has the identical values")
    @MethodSource (value = "other")
    public void different(Entry<T> entry) {
        T baseline = baseline();
        assertEquals(
                entry.isEquals,
                baseline.equals(entry.other),
                "expected: " + baseline + " but was: " + entry.other);
        assertEquals(
                entry.isEquals,
                baseline.hashCode() == entry.other.hashCode(),
                "expected: " + baseline.hashCode() + " but was: " + entry.other.hashCode());
    }

    public static class Entry<T> {
        private final T other;
        private final boolean isEquals;

        public Entry(T other, boolean isEquals) {
            this.other = other;
            this.isEquals = isEquals;
        }

        @Override
        public String toString() {
            return "{" + other + "} " + (isEquals ? "identical" : "different");
        }
    }
}
