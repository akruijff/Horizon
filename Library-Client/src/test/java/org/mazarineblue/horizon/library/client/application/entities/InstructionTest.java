package org.mazarineblue.horizon.library.client.application.entities;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.*;
import org.junit.jupiter.params.provider.*;
import org.mazarineblue.horizon.library.client.application.scalars.*;
import org.mazarineblue.horizon.library.core.*;
import org.mazarineblue.horizon.library.instruction.*;
import org.mazarineblue.horizon.library.util.*;

import java.util.stream.*;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName ("A instruction")
public class InstructionTest {
    private DummyScalar scalar;

    @BeforeEach
    public void setup() {
        scalar = new DummyScalar();
    }

    @BeforeEach
    public void teardown() {
        scalar = null;
    }

    @ParameterizedTest
    @DisplayName ("can be created using a line")
    @CsvSource (delimiter = ';', value = {
            "''; '';",
            "a; a;",
            "a, b; a; b",
            "a, b,c; a; b,c",
    })
    public void creationLine(String line, String keyword, String arguments) {
        String[] arr = arguments == null ? new String[0] : arguments.split(",");
        Instruction instruction = new Instruction(scalar, line);
        assertEquals(keyword, instruction.keyword());
        assertArrayEquals(arr, instruction.arguments());
    }

    @ParameterizedTest
    @DisplayName ("can be queried for an integer")
    @CsvSource (delimiter = ';', value = {
            "keyword        ; 0; 1; ArrayIndexOutOfBoundsException",
            "keyword, x     ; 0; 1; NumberFormatException",
            "keyword, 1     ; 1; 1; ArrayIndexOutOfBoundsException",
            "keyword, 1     ; 0; 1; none",
            "keyword, 1, foo; 0; 1; none",
    })
    public void getInt(String line, int index, int expected, String exception) {
        try {
            Instruction instruction = new Instruction(scalar, line);
            assertEquals("keyword", instruction.keyword());
            assertEquals(expected, instruction.getInt(index));
            assertEquals("none", exception, "Unexpected exception thrown");
        } catch (ArrayIndexOutOfBoundsException e) {
            assertEquals("ArrayIndexOutOfBoundsException", exception, "Unexpected exception thrown");
        } catch (NumberFormatException e) {
            assertEquals("NumberFormatException", exception, "Unexpected exception thrown");
        }
    }

    @ParameterizedTest
    @DisplayName ("can be queried for a point")
    @CsvSource (delimiter = ';', value = {
            "keyword               ; 0; 100; 200; ArrayIndexOutOfBoundsException",
            "keyword, x            ; 0; 100; 200; NumberFormatException",
            "keyword, 100          ; 0; 100; 200; ArrayIndexOutOfBoundsException",
            "keyword, 100, 200     ; 1; 100; 200; ArrayIndexOutOfBoundsException",
            "keyword, 100, 200     ; 0; 100; 200; none",
            "keyword, 100, 200, foo; 0; 100; 200; none",
    })
    public void point(String line, int index, int x, int y, String exception) {
        try {
            Instruction instruction = new Instruction(scalar, line);
            assertEquals("keyword", instruction.keyword());
            Point expected = new Point(x, y);
            assertEquals(expected, instruction.point(index));
            assertEquals("none", exception, "Unexpected exception thrown");
        } catch (ArrayIndexOutOfBoundsException e) {
            assertEquals("ArrayIndexOutOfBoundsException", exception, "Unexpected exception thrown");
        } catch (NumberFormatException e) {
            assertEquals("NumberFormatException", exception, "Unexpected exception thrown");
        }
    }

    @ParameterizedTest
    @DisplayName ("can be queried for a size")
    @CsvSource (delimiter = ';', value = {
            "keyword               ; 0; 100; 200; ArrayIndexOutOfBoundsException",
            "keyword, x            ; 0; 100; 200; NumberFormatException",
            "keyword, 100          ; 0; 100; 200; ArrayIndexOutOfBoundsException",
            "keyword, 100, 200     ; 1; 100; 200; ArrayIndexOutOfBoundsException",
            "keyword, 100, 200     ; 0; 100; 200; none",
            "keyword, 100, 200, foo; 0; 100; 200; none",
    })
    public void size(String line, int index, int x, int y, String exception) {
        try {
            Instruction instruction = new Instruction(scalar, line);
            assertEquals("keyword", instruction.keyword());
            Size expected = new Size(x, y);
            assertEquals(expected, instruction.size(index));
            assertEquals("none", exception, "Unexpected exception thrown");
        } catch (ArrayIndexOutOfBoundsException e) {
            assertEquals("ArrayIndexOutOfBoundsException", exception, "Unexpected exception thrown");
        } catch (NumberFormatException e) {
            assertEquals("NumberFormatException", exception, "Unexpected exception thrown");
        }
    }

    @ParameterizedTest
    @DisplayName ("can be queried for a swipe")
    @CsvSource (delimiter = ';', value = {
            "keyword                         ; 0; 100; 200; 300; 400; ArrayIndexOutOfBoundsException",
            "keyword, x                      ; 0; 100; 200; 300; 400; NumberFormatException",
            "keyword, 100, 200, 300          ; 0; 100; 200; 300; 400; ArrayIndexOutOfBoundsException",
            "keyword, 100, 200, 300, 400     ; 1; 100; 200; 300; 400; ArrayIndexOutOfBoundsException",
            "keyword, 100, 200, 300, 400     ; 0; 100; 200; 300; 400; none",
            "keyword, 100, 200, 300, 400, foo; 0; 100; 200; 300; 400; none",
    })
    public void swipe(String line, int index, int x1, int y1, int x2, int y2, String exception) {
        try {
            Instruction instruction = new Instruction(scalar, line);
            assertEquals("keyword", instruction.keyword());
            Swipe expected = new Swipe(new Point(x1, y1), new Point(x2, y2));
            assertEquals(expected, instruction.swipe(index));
            assertEquals("none", exception, "Unexpected exception thrown");
        } catch (ArrayIndexOutOfBoundsException e) {
            assertEquals("ArrayIndexOutOfBoundsException", exception, "Unexpected exception thrown");
        } catch (NumberFormatException e) {
            assertEquals("NumberFormatException", exception, "Unexpected exception thrown");
        }
    }

    @ParameterizedTest
    @DisplayName ("can be queried for a rectangle")
    @CsvSource (delimiter = ';', value = {
            "keyword                                 ; 0; 100; 200; 300; 400; 1; 255; ArrayIndexOutOfBoundsException",
            "keyword, x                              ; 0; 100; 200; 300; 400; 1; 255; NumberFormatException",
            "keyword, 100, 200, 300, 400, 1          ; 0; 100; 200; 300; 400; 1; 255; ArrayIndexOutOfBoundsException",
            "keyword, 100, 200, 300, 400, 1, 255     ; 1; 100; 200; 300; 400; 1; 255; ArrayIndexOutOfBoundsException",
            "keyword, 100, 200, 300, 400, 1, 255     ; 0; 100; 200; 300; 400; 1; 255; none",
            "keyword, 100, 200, 300, 400, 1, 255, foo; 0; 100; 200; 300; 400; 1; 255; none",
    })
    public void rectangle(String line, int index, int left, int top, int right, int bottom, int stroke, int color, String exception) {
        try {
            Instruction instruction = new Instruction(scalar, line);
            assertEquals("keyword", instruction.keyword());
            RectangleFigure expected = new RectangleFigure(
                    new Rectangle(left, top, right, bottom),
                    stroke,
                    new Color(color),
                    Color.TRANSPARENT);
            assertEquals(expected, instruction.rectangle(index));
        } catch (ArrayIndexOutOfBoundsException e) {
            assertEquals("ArrayIndexOutOfBoundsException", exception, "Unexpected exception thrown");
        } catch (NumberFormatException e) {
            assertEquals("NumberFormatException", exception, "Unexpected exception thrown");
        } catch (Exception e) {
            assertEquals("none", exception, "Unexpected exception thrown");
        }
    }

    @ParameterizedTest
    @DisplayName ("can be queried for a filled rectangle")
    @CsvSource (delimiter = ';', value = {
            "keyword                                      ; 0; 100; 200; 300; 400; 1; 255; 128; ArrayIndexOutOfBoundsException",
            "keyword, x                                   ; 0; 100; 200; 300; 400; 1; 255; 128; NumberFormatException",
            "keyword, 100, 200, 300, 400, 1               ; 0; 100; 200; 300; 400; 1; 255; 128; ArrayIndexOutOfBoundsException",
            "keyword, 100, 200, 300, 400, 1, 255          ; 1; 100; 200; 300; 400; 1; 255; 128; ArrayIndexOutOfBoundsException",
            "keyword, 100, 200, 300, 400, 1, 255, 128     ; 0; 100; 200; 300; 400; 1; 255; 128; none",
            "keyword, 100, 200, 300, 400, 1, 255, 128, foo; 0; 100; 200; 300; 400; 1; 255; 128; none",
    })
    public void filledRectangle(String line, int index, int left, int top, int right, int bottom, int stroke, int outerColor, int innerColor, String exception) {
        try {
            Instruction instruction = new Instruction(scalar, line);
            assertEquals("keyword", instruction.keyword());
            RectangleFigure expected = new RectangleFigure(new Rectangle(left, top, right, bottom), stroke, new Color(outerColor), new Color(innerColor));
            Figure actual = instruction.filledRectangle(index);
            assertEquals(expected, actual);
        } catch (ArrayIndexOutOfBoundsException e) {
            assertEquals("ArrayIndexOutOfBoundsException", exception, "Unexpected exception thrown");
        } catch (NumberFormatException e) {
            assertEquals("NumberFormatException", exception, "Unexpected exception thrown");
        } catch(Exception e) {
            assertEquals("none", exception, "Unexpected exception thrown");
        }
    }

    @ParameterizedTest
    @DisplayName ("can be compared to another point")
    @CsvSource (delimiter = ';', value = {
            "keyword b, arg1, arg2; zero",
            "keyword              ; positive",
            "keyword  , arg1      ; positive",
            "keyword a, arg1, arg2; positive",
            "keyword c, arg1, arg2; negative",
            "keyword b, arg0, arg2; positive",
            "keyword b, arg2, arg2; negative",
            "keyword b, arg1, arg1; positive",
            "keyword b, arg1, arg3; negative",
    })
    public void compareTo(String line, String expected) {
        Instruction a = new Instruction(scalar, "keyword b, arg1, arg2");
        Instruction b = new Instruction(scalar, line);
        assertEquals(expected, TestUtil.compareTo(a, b));
    }

    @Nested
    @DisplayName ("testing equals and hashcode")
    public class EqualsAndHashcode extends org.mazarineblue.horizon.library.util.EqualsAndHashcode<Instruction> {
        @Override
        protected Instruction baseline() {
            return new Instruction(scalar, "keyword, arg1, arg2");
        }

        @Override
        protected Stream<Entry<Instruction>> other() {
            return Stream.of(
                    new Entry<>(new Instruction(scalar, "keyword, arg1, arg2"), true),
                    new Entry<>(new Instruction(scalar, "keyworX, arg1, arg2"), false),
                    new Entry<>(new Instruction(scalar, "keyword, argX, arg2"), false),
                    new Entry<>(new Instruction(scalar, "keyword, arg1, argX"), false));
        }
    }

    @Test
    @DisplayName ("can be converted to a string")
    public void string() {
        Instruction instruction = new Instruction(scalar, "keyword, arg1, arg2");
        assertEquals("keyword=keyword, arguments={arg1, arg2}", instruction.toString());
    }
}
