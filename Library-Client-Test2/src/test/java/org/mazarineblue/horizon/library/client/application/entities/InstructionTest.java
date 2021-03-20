package org.mazarineblue.horizon.library.client.application.entities;

import org.junit.jupiter.api.*;
import org.mazarineblue.horizon.library.core.*;
import org.mazarineblue.horizon.library.instruction.*;

import static org.junit.jupiter.api.Assertions.*;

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

    @Test
    public void When_an_instruction_is_formed_by_an_empty_string_then_keyword_is_an_empty_string() {
        Instruction instruction = new Instruction(scalar, "");
        assertEquals("", instruction.keyword());
    }

    @Test
    public void When_an_instruction_is_formed_by_an_word_then_keyword_contains_then_word() {
        String keyword = "keyword";
        Instruction instruction = new Instruction(scalar, keyword);
        assertEquals(keyword, instruction.keyword());
    }

    @Test
    public void When_an_instruction_is_formed_by_an_sentence_then_keyword_contains_then_sentence() {
        String keyword = "This is a sentence.";
        Instruction instruction = new Instruction(scalar, keyword);
        assertEquals(keyword, instruction.keyword());
    }

    @Test
    public void When_an_keyword_is_not_followed_by_an_int_argument_then_then_argument_can_not_be_fetched_as_int() {
        Assertions.assertThrows(ArrayIndexOutOfBoundsException.class, () -> {
            Instruction instruction = new Instruction(scalar, "keyword");
            assertEquals("keyword", instruction.keyword());
            instruction.getInt(0);
        });
    }

    @Test
    public void When_an_keyword_is_followed_by_an_string_argument_then_then_argument_can_not_be_fetched_as_int() {
        Assertions.assertThrows(NumberFormatException.class, () -> {
            Instruction instruction = new Instruction(scalar, "keyword, argument");
            assertEquals("keyword", instruction.keyword());
            instruction.getInt(0);
        });
    }

    @Test
    public void When_an_keyword_is_followed_by_an_int_argument_then_then_argument_can_be_fetched_as_int() {
        Instruction instruction = new Instruction(scalar, "keyword, 1");
        assertEquals("keyword", instruction.keyword());
        assertEquals(1, instruction.getInt(0));
    }

    @Test
    public void When_an_keyword_is_followed_by_an_int_argument_then_then_argument_can_not_be_fetched_as_point() {
        Assertions.assertThrows(ArrayIndexOutOfBoundsException.class, () -> {
            Instruction instruction = new Instruction(scalar, "keyword, 1");
            assertEquals("keyword", instruction.keyword());
            instruction.point(0);
        });
    }

    @Test
    public void When_an_keyword_is_followed_by_two_int_arguments_then_then_arguments_can_be_fetched_as_point() {
        Instruction instruction = new Instruction(scalar, "keyword, 1, 2");
        assertEquals("keyword", instruction.keyword());
        assertEquals(new Point(1, 2), instruction.point(0));
    }

    @Test
    public void When_an_keyword_is_followed_by_four_int_arguments_then_then_the_last_two_arguments_can_be_fetched_as_point() {
        Instruction instruction = new Instruction(scalar, "keyword, 1, 2, 3, 4");
        assertEquals("keyword", instruction.keyword());
        assertEquals(new Point(3, 4), instruction.point(2));
    }

    @Test
    public void When_an_keyword_is_followed_by_an_int_argument_then_then_that_argument_can_not_be_fetched_as_size() {
        Assertions.assertThrows(ArrayIndexOutOfBoundsException.class, () -> {
            Instruction instruction = new Instruction(scalar, "keyword, 1");
            assertEquals("keyword", instruction.keyword());
            instruction.size(0);
        });
    }

    @Test
    public void When_an_keyword_is_followed_by_two_int_arguments_then_then_those_arguments_can_be_fetched_as_size() {
        Instruction instruction = new Instruction(scalar, "keyword, 1, 2");
        assertEquals("keyword", instruction.keyword());
        assertEquals(new Size(1, 2), instruction.size(0));
    }

    @Test
    public void When_an_keyword_is_followed_by_four_int_arguments_then_then_the_last_arguments_can_be_fetched_as_size() {
        Instruction instruction = new Instruction(scalar, "keyword, 1, 2, 3, 4");
        assertEquals("keyword", instruction.keyword());
        assertEquals(new Size(3, 4), instruction.size(2));
    }

    @Test
    public void When_an_keyword_is_followed_by_three_int_arguments_then_then_those_arguments_can_not_be_fetched_as_swipe() {
        Assertions.assertThrows(ArrayIndexOutOfBoundsException.class, () -> {
            Instruction instruction = new Instruction(scalar, "keyword, 1, 2, 3");
            assertEquals("keyword", instruction.keyword());
            instruction.swipe(0);
        });
    }

    @Test
    public void When_an_keyword_is_followed_by_four_int_arguments_then_then_those_arguments_can_be_fetched_as_swipe() {
        Instruction instruction = new Instruction(scalar, "keyword, 1, 2, 3, 4");
        assertEquals("keyword", instruction.keyword());
        assertEquals(new Swipe(new Point(1, 2), new Point(3, 4)), instruction.swipe(0));
    }

    @Test
    public void When_an_keyword_is_followed_by_eight_int_arguments_then_then_the_last_arguments_can_be_fetched_as_swipe() {
        Instruction instruction = new Instruction(scalar, "keyword, 1, 2, 3, 4, 5, 6, 7, 8");
        assertEquals("keyword", instruction.keyword());
        assertEquals(new Swipe(new Point(5, 6), new Point(7, 8)), instruction.swipe(4));
    }

    @Test
    public void When_an_keyword_is_followed_by_five_int_arguments_then_the_those_arguments_can_not_be_fetched_as_rectangle() {
        Assertions.assertThrows(ArrayIndexOutOfBoundsException.class, () -> {
            Instruction instruction = new Instruction(scalar, "keyword, 1, 2, 3, 4, 5");
            assertEquals("keyword", instruction.keyword());
            instruction.rectangle(0);
        });
    }

    @Test
    public void When_an_keyword_is_followed_by_six_int_arguments_then_the_those_arguments_can_be_fetched_as_rectangle() {
        Instruction instruction = new Instruction(scalar, "keyword, 1, 2, 3, 4, 5, 6");
        assertEquals("keyword", instruction.keyword());
        assertEquals(
                new RectangleFigure(new Rectangle(new Point(1, 2), new Size(3, 4)), 5, 6),
                instruction.rectangle(0));
    }

    @Test
    public void When_an_keyword_is_followed_by_twelve_int_arguments_then_the_last_arguments_can_be_fetched_as_rectangle() {
        Instruction instruction = new Instruction(scalar, "keyword, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12");
        assertEquals("keyword", instruction.keyword());
        assertEquals(
                new RectangleFigure(new Rectangle(new Point(7, 8), new Size(9, 10)), 11, 12),
                instruction.rectangle(6));
    }
}
