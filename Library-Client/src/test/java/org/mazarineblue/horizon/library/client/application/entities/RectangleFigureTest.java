package org.mazarineblue.horizon.library.client.application.entities;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.*;
import org.junit.jupiter.params.provider.*;
import org.mazarineblue.horizon.library.client.executor.*;
import org.mazarineblue.horizon.library.core.*;
import org.mazarineblue.horizon.library.core.util.*;
import org.mazarineblue.horizon.library.util.*;

import java.util.stream.*;

import static org.junit.jupiter.api.Assertions.*;

public class RectangleFigureTest {

    private static Color[][] toColorMatrix(Size size, String expected) {
        int n = size.width(), m = size.height();
        String[] split = expected.split(",");
        Color[][] matrix = new Color[m][n];
        for (int index = 0, j = 0; j < m; ++j)
            for (int i = 0; i < n; ++i, ++index)
                matrix[j][i] = toColor(split[index].trim());
        return matrix;
    }

    private static Color toColor(String s) {
        return switch (s) {
            case "TRANSPARENT" -> Color.TRANSPARENT;
            case "NULL" -> null;
            case "WHITE" -> Color.WHITE;
            case "BLACK" -> Color.BLACK;
            case "BLUE" -> Color.BLUE;
            case "PINK" -> Color.PINK;
            case "CYAN" -> Color.CYAN;
            default -> throw new UnsupportedOperationException();
        };
    }

    @ParameterizedTest
    @CsvSource (delimiter = ';', value = {
            "0; 0; 0; 0; 0; BLUE; TRANSPARENT;   NULL",
            "0; 0; 0; 0; 0; BLUE; PINK;   PINK",
            "0; 0; 0; 0; 1; BLUE; PINK;   BLUE",

            "0; 0; 1; 1; 0; BLUE; PINK;  " +
                    "PINK, PINK," +
                    "PINK, PINK",
            "0; 0; 1; 1; 1; BLUE; PINK;  " +
                    "BLUE, BLUE," +
                    "BLUE, BLUE",

            "0; 0; 2; 2; 0; BLUE; PINK;  " +
                    "PINK, PINK, PINK," +
                    "PINK, PINK, PINK," +
                    "PINK, PINK, PINK",
            "0; 0; 2; 2; 1; BLUE; PINK;  " +
                    "BLUE, BLUE, BLUE," +
                    "BLUE, PINK, BLUE," +
                    "BLUE, BLUE, BLUE",

            "0; 0; 4; 4; 0; BLUE; PINK;  " +
                    "PINK, PINK, PINK, PINK, PINK," +
                    "PINK, PINK, PINK, PINK, PINK," +
                    "PINK, PINK, PINK, PINK, PINK," +
                    "PINK, PINK, PINK, PINK, PINK," +
                    "PINK, PINK, PINK, PINK, PINK",
            "0; 0; 4; 4; 1; BLUE; PINK;  " +
                    "BLUE, BLUE, BLUE, BLUE, BLUE," +
                    "BLUE, PINK, PINK, PINK, BLUE," +
                    "BLUE, PINK, PINK, PINK, BLUE," +
                    "BLUE, PINK, PINK, PINK, BLUE," +
                    "BLUE, BLUE, BLUE, BLUE, BLUE",
            "0; 0; 4; 4; 2; BLUE; PINK;  " +
                    "BLUE, BLUE, BLUE, BLUE, BLUE," +
                    "BLUE, BLUE, BLUE, BLUE, BLUE," +
                    "BLUE, BLUE, PINK, BLUE, BLUE," +
                    "BLUE, BLUE, BLUE, BLUE, BLUE," +
                    "BLUE, BLUE, BLUE, BLUE, BLUE",
    })
    public void draw(int left, int top, int right, int bottom, int stroke, String outerColor, String innerColor, String expected) {
        Color oc = toColor(outerColor), ic = toColor(innerColor);
        Rectangle rectangle = new Rectangle(left, top, right, bottom);
        RectangleFigure figure = new RectangleFigure(rectangle, stroke, oc, ic);
        Size size = rectangle.size();
        int width = size.width();
        int height = size.height();

        Pixels xx = new PixelsImpl(
                size.surface(),
                (x, y) -> x < 0 || y < 0 || x >= width || y >= height ? PixelsImpl.NONE : width * y + x);

        PixelsSpy pixels = new PixelsSpy(rectangle.size());
        figure.draw(pixels);
        pixels.assertEquals(toColorMatrix(rectangle.size(), expected));
    }

    @ParameterizedTest
    @DisplayName ("can be compared to another rectangle")
    @CsvSource (value = {
            "10, 20, 30, 40,  1,  1,  BLUE,  PINK, zero",
            " 9, 20, 30, 40,  1,  1,  BLUE,  PINK, positive",
            "11, 20, 30, 40,  1,  1,  BLUE,  PINK, negative",
            "10, 19, 30, 40,  1,  1,  BLUE,  PINK, positive",
            "10, 21, 30, 40,  1,  1,  BLUE,  PINK, negative",
            "10, 20, 29, 40,  1,  1,  BLUE,  PINK, positive",
            "10, 20, 31, 40,  1,  1,  BLUE,  PINK, negative",
            "10, 20, 30, 39,  1,  1,  BLUE,  PINK, positive",
            "10, 20, 30, 41,  1,  1,  BLUE,  PINK, negative",

            "10, 20, 30, 40,  1,  1,  BLUE,  PINK, zero",
            "10, 20, 30, 40,  1,  0,  BLUE,  PINK, positive",
            "10, 20, 30, 40,  1,  2,  BLUE,  PINK, negative",
            "10, 20, 30, 40,  1, 11,  BLUE,  PINK, negative",
            "10, 20, 30, 40, 11,  1,  BLUE,  PINK, positive",
            "10, 20, 30, 40, 11, 11,  BLUE,  PINK, zero",

            "10, 20, 30, 40,  1,  1,  BLUE,  PINK, zero",
            "10, 20, 30, 40, 11, 11, BLACK,  PINK, positive",
            "10, 20, 30, 40,  1,  1, BLACK,  PINK, positive",
            "10, 20, 30, 40,  1,  1, WHITE,  PINK, negative",
            "10, 20, 30, 40,  1,  1,  BLUE, BLACK, positive",
            "10, 20, 30, 40,  1,  1,  BLUE, WHITE, negative",
    })
    public void compareTo(int left, int top, int right, int bottom, int strokeBase, int stroke, String outerColor, String innerColor, String expected) {
        Color oc = toColor(outerColor), ic = toColor(innerColor);
        RectangleFigure a = new RectangleFigure(new Rectangle(10, 20, 30, 40), strokeBase, toColor("BLUE"), toColor("PINK"));
        RectangleFigure b = new RectangleFigure(new Rectangle(left, top, right, bottom), stroke, oc, ic);
        assertEquals(expected, TestUtil.compareTo(a, b));
    }

    @Nested
    @DisplayName ("testing equals and hashcode")
    public class EqualsAndHashcode extends org.mazarineblue.horizon.library.util.EqualsAndHashcode<RectangleFigure> {
        @Override
        protected RectangleFigure baseline() {
            return new RectangleFigure(new Rectangle(10, 20, 30, 40), 1, toColor("BLUE"), toColor("PINK"));
        }

        @Override
        protected Stream<Entry<RectangleFigure>> other() {
            return Stream.of(
                    new Entry<>(
                            new RectangleFigure(new Rectangle(10, 20, 30, 40), 1, toColor("BLUE"), toColor("PINK")),
                            true),
                    new Entry<>(
                            new RectangleFigure(new Rectangle(20, 20, 30, 40), 1, toColor("BLUE"), toColor("PINK")),
                            false),
                    new Entry<>(
                            new RectangleFigure(new Rectangle(10, 30, 30, 40), 1, toColor("BLUE"), toColor("PINK")),
                            false),
                    new Entry<>(
                            new RectangleFigure(new Rectangle(10, 20, 40, 40), 1, toColor("BLUE"), toColor("PINK")),
                            false),
                    new Entry<>(
                            new RectangleFigure(new Rectangle(10, 20, 30, 50), 1, toColor("BLUE"), toColor("PINK")),
                            false),
                    new Entry<>(
                            new RectangleFigure(new Rectangle(10, 20, 30, 40), 2, toColor("BLUE"), toColor("PINK")),
                            false),
                    new Entry<>(
                            new RectangleFigure(new Rectangle(10, 20, 30, 40), 1, toColor("CYAN"), toColor("PINK")),
                            false),
                    new Entry<>(
                            new RectangleFigure(new Rectangle(10, 20, 30, 40), 1, toColor("BLUE"), toColor("CYAN")),
                            false));
        }
    }

    @Test
    @DisplayName ("can be converted to a string")
    public void string() {
        RectangleFigure r = new RectangleFigure(new Rectangle(10, 20, 30, 40), 1, toColor("BLUE"), toColor("PINK"));
        assertEquals(
                "outerRectangle={left=10, top=20, right=30, bottom=40}, " +
                        "innerRectangle={left=11, top=21, right=29, bottom=39}, " +
                        "stroke=1, " +
                        "outerColor={r=0, g=0, b=255, a=255}, " +
                        "innerColor={r=255, g=175, b=175, a=255}",
                r.toString());
    }
}
