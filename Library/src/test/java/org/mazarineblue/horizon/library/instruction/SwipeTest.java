package org.mazarineblue.horizon.library.instruction;

import org.junit.jupiter.api.*;
import org.mazarineblue.horizon.library.core.*;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName ("A swipe")
public class SwipeTest {
    @Nested
    @DisplayName ("that is queried")
    public class BasicQueries {
        @Test
        @DisplayName ("returns the start point")
        public void startPoint() {
            Swipe swipe = new Swipe(new Point(1, 2), new Point(3, 4));
            assertEquals(new Point(1,2), swipe.start());
        }

        @Test
        @DisplayName ("returns the end point")
        public void endPoint() {
            Swipe swipe = new Swipe(new Point(1, 2), new Point(3, 4));
            assertEquals(new Point(3,4), swipe.end());
        }

        @Test
        @DisplayName ("returns the swipe as a string")
        public void toStringTest() {
            Swipe swipe = new Swipe( new Point(1, 2), new Point(3, 4));
            assertEquals("(1, 2) -> (3, 4)", swipe.toString());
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
                Swipe swipe = new Swipe( new Point(1, 2), new Point(3, 4));
                assertNotEquals(swipe, null);
            }

            @Test
            @DisplayName ("a string")
            public void string() {
                Swipe swipe = new Swipe( new Point(1, 2), new Point(3, 4));
                assertNotEquals(swipe, "");
                assertNotEquals(swipe.hashCode(), "".hashCode());
            }

            @Test
            @DisplayName ("another point with a different start point")
            public void diffStart() {
                Swipe s1 = new Swipe( new Point(1, 2), new Point(3, 4));
                Swipe s2 = new Swipe( new Point(2, 2), new Point(3, 4));
                assertNotSame(s1, s2);
                assertNotEquals(s1, s2);
                assertNotEquals(s1.hashCode(), s2.hashCode());
            }

            @Test
            @DisplayName ("another point with a different end point")
            public void diffEnd() {
                Swipe s1 = new Swipe( new Point(1, 2), new Point(3, 4));
                Swipe s2 = new Swipe( new Point(1, 2), new Point(4, 4));
                assertNotSame(s1, s2);
                assertNotEquals(s1, s2);
                assertNotEquals(s1.hashCode(), s2.hashCode());
            }
        }

        @Nested
        @DisplayName ("is equal to")
        public class Equals {
            @Test
            @DisplayName ("the same swipe")
            public void same() {
                Swipe swipe = new Swipe( new Point(1, 2), new Point(3, 4));
                assertEquals(swipe, swipe);
                assertEquals(swipe.hashCode(), swipe.hashCode());
            }

            @Test
            @DisplayName ("another swipe with identical content")
            public void identicalContent() {
                Swipe s1 = new Swipe( new Point(1, 2), new Point(3, 4));
                Swipe s2 = new Swipe( new Point(1, 2), new Point(3, 4));
                assertNotSame(s1, s2);
                assertEquals(s1, s2);
                assertEquals(s1.hashCode(), s2.hashCode());
            }
        }
    }
}
