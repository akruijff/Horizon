package org.mazarineblue.horizon.test;

import org.junit.jupiter.api.*;
import org.mazarineblue.horizon.test.util.*;

import java.util.stream.*;

public class EqualsAndHashcodeTest {
    @Nested
    @DisplayName ("testing equals and hashcode")
    public class EqualsAndHashcode extends org.mazarineblue.horizon.test.EqualsAndHashcode<MyObject> {
        @Override
        protected MyObject baseline() {
            return new MyObject(1, 2);
        }

        @Override
        protected Stream<Entry<MyObject>> other() {
            return Stream.of(
                    new Entry<>(new MyObject(1, 2), true),
                    new Entry<>(new MyObject(1, 3), false),
                    new Entry<>(new MyObject(2, 3), false));
        }
    }
}
