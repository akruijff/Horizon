package org.mazarineblue.horizon.library.client.entities;

import org.junit.jupiter.api.*;
import org.mazarineblue.horizon.library.client.application.entities.*;
import org.mazarineblue.horizon.library.core.*;

public class RectangleFigureTest {
    private static final int COLOR_NONE = 0;
    private static final int COLOR_BLUE = Color.BLUE.getBlue();

    @Test
    public void When_the_rectangle_is_of_zero_size_then_no_pixels_are_drawn() {
        Rectangle rectangle = new Rectangle(new Point(0, 0), new Size(0, 0));
        RectangleFigure figure = new RectangleFigure(rectangle, 1, COLOR_BLUE);
        PixelsSpy pixels = new PixelsSpy(new Size(0, 0));
        figure.draw(pixels);
        pixels.assertEquals(new int[][]{});
    }

    @Test
    public void When_the_rectangle_size_size_1_1_then_one_pixel_is_drawn() {
        Size size = new Size(1, 1);
        Rectangle rectangle = new Rectangle(new Point(0, 0), size);
        RectangleFigure figure = new RectangleFigure(rectangle, 1, COLOR_BLUE);
        PixelsSpy pixels = new PixelsSpy(size);
        figure.draw(pixels);
        pixels.assertEquals(new int[][]{
                {COLOR_BLUE},
        });
    }

    @Test
    public void When_the_rectangle_size_size_1_2_then_two_pixels_are_drawn_vertically() {
        Size size = new Size(1, 2);
        Rectangle rectangle = new Rectangle(new Point(0, 0), size);
        RectangleFigure figure = new RectangleFigure(rectangle, 1, COLOR_BLUE);
        PixelsSpy pixels = new PixelsSpy(size);
        figure.draw(pixels);
        pixels.assertEquals(new int[][]{
                {COLOR_BLUE},
                {COLOR_BLUE},
        });
    }

    @Test
    public void When_the_rectangle_size_size_2_1_then_two_pixels_are_drawn_horizontally() {
        Size size = new Size(2, 1);
        Rectangle rectangle = new Rectangle(new Point(0, 0), size);
        RectangleFigure figure = new RectangleFigure(rectangle, 1, COLOR_BLUE);
        PixelsSpy pixels = new PixelsSpy(size);
        figure.draw(pixels);
        pixels.assertEquals(new int[][]{
                {COLOR_BLUE, COLOR_BLUE},
        });
    }

    @Test
    public void When_the_rectangle_size_size_3_3_and_the_stroke_is_1_then_there_must_be_a_gap() {
        Size size = new Size(3, 3);
        Rectangle rectangle = new Rectangle(new Point(0, 0), size);
        RectangleFigure figure = new RectangleFigure(rectangle, 1, COLOR_BLUE);
        PixelsSpy pixels = new PixelsSpy(size);
        figure.draw(pixels);
        pixels.assertEquals(new int[][]{
                {COLOR_BLUE, COLOR_BLUE, COLOR_BLUE},
                {COLOR_BLUE, COLOR_NONE, COLOR_BLUE},
                {COLOR_BLUE, COLOR_BLUE, COLOR_BLUE},
        });
    }

    @Test
    public void When_the_rectangle_size_size_3_3_and_position_is_1_1_and_the_stroke_is_1_then_there_must_be_a_gaps() {
        Rectangle rectangle = new Rectangle(new Point(1, 1), new Size(3, 3));
        RectangleFigure figure = new RectangleFigure(rectangle, 1, COLOR_BLUE);
        PixelsSpy pixels = new PixelsSpy(new Size(5, 5));
        figure.draw(pixels);
        pixels.assertEquals(new int[][]{
                {COLOR_NONE, COLOR_NONE, COLOR_NONE, COLOR_NONE, COLOR_NONE},
                {COLOR_NONE, COLOR_BLUE, COLOR_BLUE, COLOR_BLUE, COLOR_NONE},
                {COLOR_NONE, COLOR_BLUE, COLOR_NONE, COLOR_BLUE, COLOR_NONE},
                {COLOR_NONE, COLOR_BLUE, COLOR_BLUE, COLOR_BLUE, COLOR_NONE},
                {COLOR_NONE, COLOR_NONE, COLOR_NONE, COLOR_NONE, COLOR_NONE},
        });
    }

    @Test
    public void When_the_rectangle_size_size_5_5_and_position_is_1_1_and_the_stroke_is_2_then_there_must_be_a_gaps() {
        Rectangle rectangle = new Rectangle(new Point(1, 1), new Size(5, 5));
        RectangleFigure figure = new RectangleFigure(rectangle, 2, COLOR_BLUE);
        PixelsSpy pixels = new PixelsSpy(new Size(7, 7));
        figure.draw(pixels);
        pixels.assertEquals(new int[][]{
                {COLOR_NONE, COLOR_NONE, COLOR_NONE, COLOR_NONE, COLOR_NONE, COLOR_NONE, COLOR_NONE},
                {COLOR_NONE, COLOR_BLUE, COLOR_BLUE, COLOR_BLUE, COLOR_BLUE, COLOR_BLUE, COLOR_NONE},
                {COLOR_NONE, COLOR_BLUE, COLOR_BLUE, COLOR_BLUE, COLOR_BLUE, COLOR_BLUE, COLOR_NONE},
                {COLOR_NONE, COLOR_BLUE, COLOR_BLUE, COLOR_NONE, COLOR_BLUE, COLOR_BLUE, COLOR_NONE},
                {COLOR_NONE, COLOR_BLUE, COLOR_BLUE, COLOR_BLUE, COLOR_BLUE, COLOR_BLUE, COLOR_NONE},
                {COLOR_NONE, COLOR_BLUE, COLOR_BLUE, COLOR_BLUE, COLOR_BLUE, COLOR_BLUE, COLOR_NONE},
                {COLOR_NONE, COLOR_NONE, COLOR_NONE, COLOR_NONE, COLOR_NONE, COLOR_NONE, COLOR_NONE},
        });
    }

    private static class PixelsSpy implements Pixels {
        private final int[][] actual;

        PixelsSpy(Size size) {
            actual = new int[size.height()][size.width()];
        }

        @Override
        public void setPixel(Point point, int color) {
            actual[point.y()][point.x()] = color;
        }

        public void assertEquals(int[][] expected) {
            Assertions.assertEquals(expected.length, actual.length);
            for (int i = 0, n = expected.length; i < n; ++i) {
                Assertions.assertEquals(expected[i].length, actual[i].length, "pixel row <" + i + "> length");
                for (int j = 0, m = expected[i].length; j < m; ++j)
                    Assertions.assertEquals(expected[i][j], actual[i][j], "pixel at <" + i + ", " + j + ">");
            }
        }
    }
}
