package org.mazarineblue.horizon.library.screenshot;

import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName ("A PixelUnaryOperator")
public class PixelUnaryOperatorTest {
    @Test
    @DisplayName ("is called before the other PixelUnaryOperator")
    public void The_first_operator_is_called_and_then_the_second_operator_is_called() {
        int[] expected = {2, 3};
        int[] actual = new int[2];
        PixelUnaryOperator first = (i, pixel) -> {
            actual[0] = pixel;
            return pixel + 1;
        };
        PixelUnaryOperator second = (i, pixel) -> {
            actual[1] = pixel;
            return pixel + 1;
        };
        assertEquals(4, first.andThen(second).apply(1, 2));
        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName ("is called after the other PixelUnaryOperator")
    public void The_second_operator_is_called_and_then_the_first_operator_is_called() {
        int[] expected = {3, 2};
        int[] actual = new int[2];
        PixelUnaryOperator first = (i, pixel) -> {
            actual[0] = pixel;
            return pixel + 1;
        };
        PixelUnaryOperator second = (i, pixel) -> {
            actual[1] = pixel;
            return pixel + 1;
        };
        assertEquals(4, first.compose(second).apply(1, 2));
        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName ("returns the pixels it receives")
    public void identity() {
        assertEquals(1, PixelUnaryOperator.identity().apply(1, 1));
        assertEquals(2, PixelUnaryOperator.identity().apply(1, 2));
    }
}
