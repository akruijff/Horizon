package org.mazarineblue.horizon.library.instruction;

import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName ("A stroke")
public class StrokeTest {
    @Nested
    @DisplayName ("that is queried")
    public class BasicQueries {
        @Test
        @DisplayName ("returns the stroke")
        public void get() {
            Stroke stroke = new Stroke(3);
            assertEquals(3, stroke.get());
        }

        @Test
        @DisplayName ("returns the stroke as a string")
        public void toStringTest() {
            Stroke stroke = new Stroke(5);
            assertEquals("5", stroke.toString());
        }
    }

    @Nested
    @DisplayName ("that is compared")
    public class _EqualsAndHashcode {
        @Nested
        @DisplayName ("is not equal to")
        public class NotEquals {
            @Test
            @DisplayName ("null")
            public void toNull() {
                Stroke stroke = new Stroke(3);
                assertNotEquals(stroke, null);
            }

            @Test
            @DisplayName ("a string")
            public void string() {
                Stroke stroke = new Stroke(3);
                assertNotEquals(stroke, "");
                assertNotEquals(stroke.hashCode(), "".hashCode());
            }

            @Test
            @DisplayName ("another point with a different stroke value")
            public void diffStroke() {
                Stroke s1 = new Stroke(12);
                Stroke s2 = new Stroke(22);
                assertNotSame(s1, s2);
                assertNotEquals(s1, s2);
                assertNotEquals(s1.hashCode(), s2.hashCode());
            }
        }

        @Nested
        @DisplayName ("is equal to")
        public class Equals {
            @Test
            @DisplayName ("the same stroke")
            public void same() {
                Stroke stroke = new Stroke(3);
                assertEquals(stroke, stroke);
                assertEquals(stroke.hashCode(), stroke.hashCode());
            }

            @Test
            @DisplayName ("another stroke with identical content")
            public void identicalContent() {
                Stroke s1 = new Stroke(3);
                Stroke s2 = new Stroke(3);
                assertNotSame(s1, s2);
                assertEquals(s1, s2);
                assertEquals(s1.hashCode(), s2.hashCode());
            }
        }
    }
}
