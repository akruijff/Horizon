package org.mazarineblue.horizon.library.instruction;

import org.junit.jupiter.api.*;
import org.mazarineblue.horizon.library.core.*;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName ("A instruction")
public class InstructionTest {
    @Nested
    @DisplayName ("that is created")
    public class Creation {
        @Nested
        @DisplayName ("in the main mode")
        public class Main {
            @BeforeEach
            public void setup() {
                Instruction.mode = Instruction.Mode.MAIN;
            }

            @Test
            @DisplayName ("using the noop method can be converted to a valid string")
            public void noop() {
                Instruction instruction = Instruction.noop();
                assertEquals("noop", instruction.toString());
            }

            @Test
            @DisplayName ("using the tap method can be converted to a valid string")
            public void tap() {
                Instruction instruction = Instruction.tap(new Point(1, 2));
                assertEquals("tap, 1, 2", instruction.toString());
            }

            @Test
            @DisplayName ("using the longPress method can be converted to a valid string")
            public void longPress() {
                Instruction instruction = Instruction.longPress(new Point(1, 2));
                assertEquals("long press, 1, 2", instruction.toString());
            }

            @Test
            @DisplayName ("using the swipe method can be converted to a valid string")
            public void swipe() {
                Instruction instruction = Instruction.swipe(new Swipe(new Point(1, 2), new Point(3, 4)));
                assertEquals("swipe, 1, 2, 3, 4", instruction.toString());
            }

            @Test
            @DisplayName ("using the pinch method can be converted to a valid string")
            public void pinch() {
                Instruction instruction = Instruction.pinch(new Swipe(new Point(1, 2), new Point(3, 4)),
                        new Swipe(new Point(5, 6), new Point(7, 8)));
                assertEquals("pinch, 1, 2, 3, 4, 5, 6, 7, 8", instruction.toString());
            }

            @Test
            @DisplayName ("using the clear method can be converted to a valid string")
            public void clear() {
                Instruction instruction = Instruction.clear();
                assertEquals("clear", instruction.toString());
            }

            @Test
            @DisplayName ("using the draw method can be converted to a valid string and the mode is set to draw")
            public void draw() {
                Instruction instruction = Instruction.draw();
                assertEquals("draw", instruction.toString());
                assertEquals(Instruction.Mode.DRAW, Instruction.mode);
            }

            @Test
            @DisplayName ("using the rectangle method throws an exception")
            public void rectangle() {
                assertThrows(UnsupportedOperationException.class, () -> Instruction.rectangle(
                        new Rectangle(new Point(1, 2), new Size(3, 4)),
                        new Stroke(5),
                        new Color(6)));
            }

            @Test
            @DisplayName ("using the filledRectangle method throws an exception")
            public void filledRectangle() {
                assertThrows(UnsupportedOperationException.class, () -> Instruction.filledRectangle(
                        new Rectangle(new Point(1, 2), new Size(3, 4)),
                        new Stroke(5),
                        new Color(6),
                        new Color(7)));
            }

            @Test
            @DisplayName ("using the done method throws an exception")
            public void done() {
                assertThrows(UnsupportedOperationException.class, Instruction::done);
            }
        }

        @Nested
        @DisplayName ("in the draw mode")
        public class Draw {
            @BeforeEach
            public void setup() {
                Instruction.mode = Instruction.Mode.DRAW;
            }

            @Test
            @DisplayName ("using the noop method can be converted to a valid string")
            public void noop() {
                Instruction instruction = Instruction.noop();
                assertEquals("noop", instruction.toString());
            }

            @Test
            @DisplayName ("using the tap method throws an exception")
            public void tap() {
                assertThrows(UnsupportedOperationException.class, () -> Instruction.tap(new Point(1, 2)));
            }

            @Test
            @DisplayName ("using the longPress method throws an exception")
            public void longPress() {
                assertThrows(UnsupportedOperationException.class, () -> Instruction.longPress(new Point(1, 2)));
            }

            @Test
            @DisplayName ("using the swipe method throws an exception")
            public void swipe() {
                assertThrows(UnsupportedOperationException.class, () -> Instruction.swipe(new Swipe(new Point(1, 2), new Point(3, 4))));
            }

            @Test
            @DisplayName ("using the pinch method throws an exception")
            public void pinch() {
                assertThrows(UnsupportedOperationException.class, () -> Instruction.pinch(new Swipe(new Point(1, 2), new Point(3, 4)),
                        new Swipe(new Point(5, 6), new Point(7, 8))));
            }

            @Test
            @DisplayName ("using the clear method throws an exception")
            public void clear() {
                assertThrows(UnsupportedOperationException.class, Instruction::clear);
            }

            @Test
            @DisplayName ("using the draw method throws an exception")
            public void draw() {
                assertThrows(UnsupportedOperationException.class, Instruction::draw);
            }

            @Test
            @DisplayName ("using the rectangle method can be converted to a valid string")
            public void rectangle() {
                Instruction instruction = Instruction.rectangle(
                        new Rectangle(new Point(1, 2), new Size(3, 4)),
                        new Stroke(6),
                        new Color(5));
                assertEquals("rectangle, 1, 2, 3, 4, 5, 6", instruction.toString());
            }

            @Test
            @DisplayName ("using the filledRectangle method can be converted to a valid string")
            public void filledRectangle() {
                Instruction instruction = Instruction.filledRectangle(
                        new Rectangle(new Point(1, 2), new Size(3, 4)),
                        new Stroke(5),
                        new Color(6),
                        new Color(7));
                assertEquals("filled rectangle, 1, 2, 3, 4, 5, 6, 7", instruction.toString());
            }

            @Test
            @DisplayName ("using the done method can be converted to a valid string and the mode is set to main")
            public void done() {
                Instruction instruction = Instruction.done();
                assertEquals("done", instruction.toString());
                assertEquals(Instruction.Mode.MAIN, Instruction.mode);
            }
        }
    }

    @Nested
    @DisplayName ("that is queried")
    public class BasicQueries {
        @Test
        @DisplayName ("returns the instruction as a string")
        public void toStringTest() {
            Instruction instruction = new Instruction("keyword", "param1", "param2");
            assertEquals("keyword, param1, param2", instruction.toString());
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
                Instruction instruction = new Instruction("keyword", "param1", "param2");
                assertNotEquals(instruction, null);
            }

            @Test
            @DisplayName ("a string")
            public void string() {
                Instruction instruction = new Instruction("keyword", "param1", "param2");
                assertNotEquals(instruction.toString(), "");
                assertNotEquals(instruction.hashCode(), "".hashCode());
            }

            @Test
            @DisplayName ("another instruction with a different keyword")
            public void diffKeyword() {
                Instruction i1 = new Instruction("keyword", "param1", "param2");
                Instruction i2 = new Instruction("different", "param1", "param2");
                assertNotSame(i1, i2);
                assertNotEquals(i1, i2);
                assertNotEquals(i1.hashCode(), i2.hashCode());
            }

            @Test
            @DisplayName ("another instruction with a different keyword")
            public void diffParameter() {
                Instruction i1 = new Instruction("keyword", "param1", "param2");
                Instruction i2 = new Instruction("keyword", "different", "param2");
                assertNotSame(i1, i2);
                assertNotEquals(i1, i2);
                assertNotEquals(i1.hashCode(), i2.hashCode());
            }

            @Test
            @DisplayName ("another instruction with a different keyword")
            public void diffParameterList() {
                Instruction i1 = new Instruction("keyword", "param1");
                Instruction i2 = new Instruction("keyword", "param1", "param2");
                assertNotSame(i1, i2);
                assertNotEquals(i1, i2);
                assertNotEquals(i1.hashCode(), i2.hashCode());
            }
        }

        @Nested
        @DisplayName ("is equal to")
        public class Equals {
            @Test
            @DisplayName ("the same instruction")
            public void same() {
                Instruction instruction = new Instruction("keyword", "param1", "param2");
                assertEquals(instruction, instruction);
                assertEquals(instruction.hashCode(), instruction.hashCode());
            }

            @Test
            @DisplayName ("another instruction with identical content")
            public void identicalContent() {
                Instruction i1 = new Instruction("keyword", "param1", "param2");
                Instruction i2 = new Instruction("keyword", "param1", "param2");
                assertNotSame(i1, i2);
                assertEquals(i1, i2);
                assertEquals(i1.hashCode(), i2.hashCode());
            }
        }
    }
}
