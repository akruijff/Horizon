package org.mazarineblue.horizon.library.screenshot;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.*;
import org.junit.jupiter.params.provider.*;
import org.mazarineblue.horizon.library.core.*;
import org.mazarineblue.horizon.library.screenshot.operators.*;
import org.mazarineblue.horizon.library.screenshot.util.*;
import org.mazarineblue.horizon.test.convertor.*;

import java.util.*;

import static java.util.Collections.*;
import static org.junit.jupiter.api.Assertions.*;
import static org.mazarineblue.horizon.library.core.Color.*;

@DisplayName ("A screenshot")
public class AbstractScreenshotTest {
    @BeforeAll
    public static void setup() {
        TypeArgumentsAggregator.put(Point.class, accessor -> {
            int x = TypeArgumentsAggregator.get(accessor, Integer.class);
            int y = TypeArgumentsAggregator.get(accessor, Integer.class);
            return new Point(x, y);
        });
        TypeArgumentsAggregator.put(Size.class, accessor -> {
            int width = TypeArgumentsAggregator.get(accessor, Integer.class);
            int height = TypeArgumentsAggregator.get(accessor, Integer.class);
            return new Size(width, height);
        });
        TypeArgumentsAggregator.put(Color.class, accessor -> {
            int r = TypeArgumentsAggregator.get(accessor, Integer.class);
            int g = TypeArgumentsAggregator.get(accessor, Integer.class);
            int b = TypeArgumentsAggregator.get(accessor, Integer.class);
            int a = TypeArgumentsAggregator.get(accessor, Integer.class);
            return new Color(r, g, b, a);
        });
        TypeArgumentsAggregator.put(Rectangle.class, accessor -> {
            int left = TypeArgumentsAggregator.get(accessor, Integer.class);
            int top = TypeArgumentsAggregator.get(accessor, Integer.class);
            int right = TypeArgumentsAggregator.get(accessor, Integer.class);
            int bottom = TypeArgumentsAggregator.get(accessor, Integer.class);
            return new Rectangle(left, top, right, bottom);
        });
    }

    @Nested
    @DisplayName ("that is created")
    public class Creation {
        @Test
        @DisplayName ("has the position at (0, 0)")
        public void position() {
            for (int i = 0; i < 2; ++i) {
                Screenshot.Source source = new InMemoryScreenshotSource(new Size(i, 1), j -> 123 + j);
                Screenshot screenshot = Screenshot.create(source);
                assertEquals(0, screenshot.position().x());
                assertEquals(0, screenshot.position().y());
            }
        }

        @Test
        @DisplayName ("receives the width from a source")
        public void width() {
            for (int i = 0; i < 2; ++i) {
                Screenshot.Source source = new InMemoryScreenshotSource(new Size(i, 1), j -> 123 + j);
                Screenshot screenshot = Screenshot.create(source);
                assertEquals(i, screenshot.size().width());
            }
        }

        @Test
        @DisplayName ("receives the height from a source")
        public void height() {
            for (int i = 0; i < 2; ++i) {
                Screenshot.Source source = new InMemoryScreenshotSource(new Size(1, i));
                Screenshot screenshot = Screenshot.create(source);
                assertEquals(i, screenshot.size().height());
            }
        }

        @Test
        @DisplayName ("receives the pixels from a source")
        public void pixels() {
            for (int i = 0; i < 2; ++i) {
                int[] expected = new int[i];
                Arrays.setAll(expected, j -> 123 + j);
                Screenshot.Source source = new InMemoryScreenshotSource(new Size(i, 1), expected);
                Screenshot screenshot = Screenshot.create(source);
                assertArrayEquals(expected, screenshot.allPixels());
            }
        }
    }

    @Nested
    @DisplayName ("that is queried")
    public class BasicQueries {
        @ParameterizedTest
        @CsvSource (value = {
                "0, 0",
                "1, 0",
                "2, 0",
                "0, 1",
                "0, 2",
        })
        @DisplayName ("returns the specified position")
        public void position(@FirstConvertor Point position) {
            Screenshot screenshot = Screenshot.create(new DummySource(position, new Size(1, 1))
                    .fill(RED));
            assertEquals(position, screenshot.position());
        }

        @ParameterizedTest
        @CsvSource (value = {
                "1, 1",
                "2, 1",
                "1, 2",
        })
        @DisplayName ("returns the specified size")
        public void size(@FirstConvertor Size size) {
            Screenshot screenshot = Screenshot.create(new DummySource(size)
                    .fill(RED));
            assertEquals(size, screenshot.size());
        }

        @Test
        @DisplayName ("returns the requested pixel")
        public void pixel() {
            Screenshot screenshot = Screenshot.create(
                    new DummySource(1, 2)
                            .setPixels(0, 0, RED)
                            .setPixels(0, 1, BLUE));
            assertEquals(RED.getRGB(), screenshot.pixel(new Point(0, 0)));
            assertEquals(BLUE.getRGB(), screenshot.pixel(new Point(0, 1)));
        }

        @Test
        @DisplayName ("returns the all pixels")
        public void pixels() {
            int[] expected = new int[]{RED.getRGB(), BLUE.getRGB()};
            Screenshot screenshot = Screenshot.create(
                    new DummySource(1, 2)
                            .setPixels(0, 0, RED)
                            .setPixels(0, 1, BLUE.getRGB()));
            assertArrayEquals(expected, screenshot.allPixels());
        }

        @Test
        @DisplayName ("streams the specified pixels")
        public void streamPixels() {
            int[] expected = new int[]{RED.getRGB(), BLUE.getRGB()};
            Screenshot screenshot = Screenshot.create(
                    new DummySource(1, 2)
                            .setPixels(0, 0, RED)
                            .setPixels(0, 1, BLUE.getRGB()));

            final int[] index = {-1};
            screenshot.pixels().forEach(pixel -> assertEquals(expected[++index[0]], pixel));
        }

        @ParameterizedTest
        @DisplayName ("returns the dimensions as a string")
        @CsvSource (delimiterString = ";", value = {
                "1; 1; left=0, top=0, right=0, bottom=0",
                "2; 3; left=0, top=0, right=1, bottom=2",
        })
        public void toStringTest(int w, int h, String expected) {
            assertEquals(expected, Screenshot.create(new DummySource(w, h)).toString());
        }
    }

    @Nested
    @DisplayName ("that is asked for an (platform specific) image")
    public class PlatformSpecificImage {
        @Test
        @DisplayName ("passes the width to the factory")
        public void width() {
            for (int i = 0; i < 2; ++i) {
                FactorySpy factory = new FactorySpy();
                Screenshot screenshot = Screenshot.create(
                        new DummySource(i, 1)
                                .fill(RED));
                screenshot.image(factory);
                assertEquals(i, factory.width);
            }
        }

        @Test
        @DisplayName ("passes the height to the factory")
        public void height() {
            for (int i = 0; i < 2; ++i) {
                FactorySpy factory = new FactorySpy();
                Screenshot screenshot = Screenshot.create(
                        new DummySource(1, i)
                                .fill(RED));
                screenshot.image(factory);
                assertEquals(i, factory.height);
            }
        }

        @Test
        @DisplayName ("passes the height to the factory")
        public void pixels() {
            for (int i = 0; i < 2; ++i) {
                int[] expected = new int[i];
                Arrays.fill(expected, RED.getRGB());
                FactorySpy factory = new FactorySpy();
                Screenshot screenshot = Screenshot.create(
                        new DummySource(1, i)
                                .fill(RED));
                screenshot.image(factory);
                assertArrayEquals(expected, factory.pixels);
            }
        }

        @Test
        @DisplayName ("returns the object that the factory supplies")
        public void image() {
            Dummy expected = new Dummy();
            Screenshot.Factory<Dummy> factory = new FactoryStub(expected);
            Screenshot screenshot = Screenshot.create(
                    new DummySource(1, 1)
                            .fill(123));
            assertSame(expected, screenshot.image(factory));
        }
    }

    @Nested
    @DisplayName ("that is clipped")
    public class Clipped {
        @Nested
        @DisplayName ("when the rectangle covers the whole screenshot")
        public class FullCoverage {
            @Test
            @DisplayName ("returns the same screenshot")
            public void sameObject() {
                Rectangle rect = new Rectangle(new Point(0, 0), new Size(1, 1));
                Screenshot screenshot = Screenshot.create(
                        new DummySource(1, 1)
                                .fill(RED)
                                .fill(rect, BLUE));
                assertSame(screenshot, screenshot.clip(rect));
            }
        }

        @Nested
        @DisplayName ("when the rectangle is within bounds")
        public class WithInBounds {
            @ParameterizedTest
            @CsvSource (value = {
                    "000,000,100,100,   000,000,100,100,   000,000,100,100",
                    "000,000,100,100,   001,000,100,100,   001,000,100,100",
                    "000,000,100,100,   000,001,100,100,   000,001,100,100",
                    "000,000,100,100,   000,000, 99,100,   000,000, 99,100",
                    "000,000,100,100,   000,000,100, 99,   000,000,100, 99",
            })
            @DisplayName ("returns a smaller screenshot")
            public void valid(@FirstConvertor Rectangle canvas, @Convertor Rectangle view, @Convertor Rectangle expected) {
                DummySource source = new DummySource(canvas)
                        .fill(RED)
                        .fill(view, BLUE);
                Screenshot screenshot = Screenshot.create(source);
                Screenshot actual = screenshot.clip(view);
                assertEquals(expected, actual.view());
                assertTrue(actual.pixels().allMatch(c -> c == BLUE.getRGB()));
            }
        }

        @Nested
        @DisplayName ("when the rectangle is out of bounds")
        public class OutOfBounds {
            @ParameterizedTest
            @CsvSource (value = {
                    "000,000,100,100,   -01,000,100,100",
                    "000,000,100,100,   000,-01,100,100",
                    "000,000,100,100,   000,000,101,100",
                    "000,000,100,100,   000,000,100,101",

                    "100,100,100,100,    99,000,100,100",
                    "100,100,100,100,   100, 99,100,100",
                    "100,100,100,100,   100,100,101,100",
                    "100,100,100,100,   100,100,100,101",
            })
            @DisplayName ("throws an exception")
            public void invalid(@FirstConvertor Rectangle canvas, @Convertor Rectangle view) {
                assertThrows(IllegalArgumentException.class, () -> {
                    DummySource source = new DummySource(canvas)
                            .fill(RED);
                    Screenshot screenshot = Screenshot.create(source);
                    screenshot.clip(view);
                });
            }
        }
    }

    @Nested
    @DisplayName ("that is edited")
    public class Edited {
        @Nested
        @DisplayName ("using a PixelUnaryOperator")
        public class PixelUnaryOperatorTest {
            @Test
            @DisplayName ("passes all pixels to the PixelUnaryOperator")
            public void pixelsPassed() {
                int[] expected = new int[]{RED.getRGB(), BLUE.getRGB(), YELLOW.getRGB(), BLACK.getRGB()};
                Screenshot screenshot = Screenshot.create(
                        new DummySource(2, 2)
                                .setPixels(0, 0, expected));
                int[] actual = new int[4];
                screenshot.edit((i, pixel) -> actual[i] = pixel);
                assertArrayEquals(expected, actual);
            }

            @Test
            @DisplayName ("returns a new screenshot with the pixels from the PixelUnaryOperator")
            public void newScreenshot() {
                int[] arr = new int[]{RED.getRGB(), BLUE.getRGB(), YELLOW.getRGB(), BLACK.getRGB()};
                Screenshot screenshot = Screenshot.create(
                        new DummySource(2, 2));
                Screenshot expected = Screenshot.create(
                        new DummySource(2, 2)
                                .setPixels(0, 0, arr));
                assertEquals(expected, screenshot.edit((i, pixel) -> arr[i]));
            }
        }

        @Nested
        @DisplayName ("using a MultiplyPixelUnaryOperator")
        public class MultiplyPixelUnaryOperatorTest {
            private Screenshot createScreenshot(Color color) {
                return Screenshot.create(
                        new DummySource(2, 2)
                                .setPixels(0, 0,
                                        new Color(color.getRed(), 0, 0, 0),
                                        new Color(0, color.getGreen(), 0, 0),
                                        new Color(0, 0, color.getBlue(), 0),
                                        new Color(0, 0, 0, color.getAlpha())));
            }

            @ParameterizedTest
            @DisplayName ("returns a new screenshot with pixels that are multiplied with a factor")
            @CsvSource (value = {
                    "128, 128, 128, 128,    1.1,     141, 141, 141, 141",
                    "255, 255, 255, 255,    2.0,     255, 255, 255, 255",
                    "255, 255, 255, 255,   -2.0,       0,   0,   0,   0",
            })
            public void multipliedPixels(@FirstConvertor Color s, @Convertor float f, @Convertor Color e) {
                Screenshot screenshot = createScreenshot(s);
                Screenshot expected = createScreenshot(e);
                assertEquals(expected, screenshot.edit(new MultiplyPixelUnaryOperator(f)));
            }
        }
    }

    @Nested
    @DisplayName ("that is combined with another screenshot")
    public class Combined {
        @Nested
        @DisplayName ("using a PixelBinaryOperator")
        public class PixelBinaryOperatorTest {
            @Test
            @DisplayName ("passes all pixels to the PixelBinaryOperator")
            public void pixelsPassed() {
                int[] expectedLeft = new int[]{RED.getRGB(), BLUE.getRGB(), YELLOW.getRGB(), BLACK.getRGB()};
                int[] expectedRight = new int[]{BLACK.getRGB(), YELLOW.getRGB(), BLUE.getRGB(), RED.getRGB()};
                Screenshot screenshot = Screenshot.create(
                        new DummySource(2, 2)
                                .setPixels(0, 0, expectedLeft));
                Screenshot other = Screenshot.create(
                        new DummySource(2, 2)
                                .setPixels(0, 0, expectedRight));
                int[] actualLeft = new int[4];
                int[] actualRight = new int[4];
                screenshot.combine(other, (i, left, right) -> {
                    actualLeft[i] = left;
                    actualRight[i] = right;
                    return 0;
                });
                assertArrayEquals(expectedLeft, actualLeft);
                assertArrayEquals(expectedRight, actualRight);
            }

            @Test
            @DisplayName ("returns a new screenshot with the pixels from the PixelBinaryOperator")
            public void newScreenshot() {
                int[] arr = new int[]{RED.getRGB(), BLUE.getRGB(), YELLOW.getRGB(), BLACK.getRGB()};
                Screenshot screenshot = Screenshot.create(
                        new DummySource(2, 2));
                Screenshot expected = Screenshot.create(
                        new DummySource(2, 2)
                                .setPixels(0, 0, arr));
                assertEquals(expected, screenshot.combine(screenshot, (i, l, r) -> arr[i]));
            }

            @Test
            @DisplayName ("throws an exception if the width of both screenshot is unequal")
            public void exceptionThrownIfDifferentWidths() {
                assertThrows(IllegalArgumentException.class, () -> {
                    Screenshot screenshot = Screenshot.create(
                            new DummySource(1, 1));
                    Screenshot other = Screenshot.create(
                            new DummySource(2, 1));
                    screenshot.combine(other, (i, l, r) -> i);
                });
            }

            @Test
            @DisplayName ("throws an exception if the height of both screenshot is unequal")
            public void exceptionThrownIfDifferentHeights() {
                assertThrows(IllegalArgumentException.class, () -> {
                    Screenshot screenshot = Screenshot.create(
                            new DummySource(1, 1));
                    Screenshot other = Screenshot.create(
                            new DummySource(2, 1));
                    screenshot.combine(other, (i, l, r) -> i);
                });
            }
        }
    }

    @Nested
    @DisplayName ("that is searched for a template")
    public class Searching {
        @Nested
        @DisplayName ("returns no results")
        public class NoMatches {
            @ParameterizedTest
            @DisplayName ("if no patch matches with the template")
            @CsvSource (value = {
                    "255,   0,   0, 255,     0, 255,   0, 255",
                    "255,   0,   0, 255,     0,   0, 255, 255",
                    "  0, 255,   0, 255,   255,   0,   0, 255",
                    "  0, 255,   0, 255,     0,   0, 255, 255",
                    "  0,   0, 255, 255,   255,   0,   0, 255",
                    "  0,   0, 255, 255,     0, 255,   0, 255",
            })
            public void templateIsNotInScreenshot(@FirstConvertor Color screenshotColor, @Convertor Color templateColor) {
                Screenshot screenshot = Screenshot.create(
                        new DummySource(1, 1)
                                .setPixels(0, 0, screenshotColor));
                Screenshot template = Screenshot.create(
                        new DummySource(1, 1)
                                .setPixels(0, 0, templateColor));
                assertEquals(emptyList(), screenshot.find(template));
            }

            @Test
            @DisplayName ("if the template width is bigger then the screenshot width")
            public void templateWidthIsBiggerThanScreenshotWidth() {
                Screenshot screenshot = Screenshot.create(
                        new DummySource(1, 1)
                                .setPixels(0, 0, RED));
                Screenshot template = Screenshot.create(
                        new DummySource(2, 1)
                                .setPixels(0, 0, RED));
                assertEquals(emptyList(), screenshot.find(template));
            }

            @Test
            @DisplayName ("if the template height is bigger then the screenshot height")
            public void templateHeightIsBiggerThanScreenshotHeight() {
                Screenshot screenshot = Screenshot.create(
                        new DummySource(1, 1)
                                .setPixels(0, 0, RED));
                Screenshot template = Screenshot.create(
                        new DummySource(1, 2)
                                .setPixels(0, 0, RED));
                assertEquals(emptyList(), screenshot.find(template));
            }
        }

        @Nested
        @DisplayName ("returns results if a patch matches with")
        public class Matches {
            @ParameterizedTest
            @DisplayName ("a template with transparent pixels")
            @CsvSource (value = {
                    "255,   0,   0,   0,     255,   0,   0, 0",
                    "  0, 255,   0,   0,     255,   0,   0, 0",
                    "  0,   0, 255,   0,     255,   0,   0, 0",
                    "  0,   0,   0, 255,     255,   0,   0, 0",
                    "  0,   0,   0,   0,     255,   0,   0, 0",
                    "255,   0,   0,   0,       0, 255,   0, 0",
                    "  0, 255,   0,   0,       0, 255,   0, 0",
                    "  0,   0, 255,   0,       0, 255,   0, 0",
                    "  0,   0,   0, 255,       0, 255,   0, 0",
                    "  0,   0,   0,   0,       0, 255,   0, 0",
                    "255,   0,   0,   0,       0,   0, 255, 0",
                    "  0, 255,   0,   0,       0,   0, 255, 0",
                    "  0,   0, 255,   0,       0,   0, 255, 0",
                    "  0,   0,   0, 255,       0,   0, 255, 0",
                    "  0,   0,   0,   0,       0,   0, 255, 0",
            })
            public void transparentPixel(@FirstConvertor Color screenshotColor, @Convertor Color templateColor) {
                Screenshot screenshot = Screenshot.create(
                        new DummySource(1, 1)
                                .setPixels(0, 0, screenshotColor));
                Screenshot template = Screenshot.create(
                        new DummySource(1, 1)
                                .setPixels(0, 0, templateColor));
                List<Point> actual = screenshot.find(template);
                List<Point> expected = singletonList(new Point(0, 0));
                assertEquals(expected, actual);
            }

            @ParameterizedTest
            @DisplayName ("a template with opaque pixels")
            @CsvSource (value = {
                    "255,   0,   0, 255,   255,   0,   0, 255",
                    "  0, 255,   0, 255,     0, 255,   0, 255",
                    "  0,   0, 255, 255,     0,   0, 255, 255",
                    "  0,   0,   0, 255,     0,   0,   0, 255",
            })
            public void opaquePixel(@FirstConvertor Color screenshotColor, @Convertor Color templateColor) {
                Screenshot screenshot = Screenshot.create(
                        new DummySource(1, 1)
                                .setPixels(0, 0, screenshotColor));
                Screenshot template = Screenshot.create(
                        new DummySource(1, 1)
                                .setPixels(0, 0, templateColor));
                assertEquals(singletonList(new Point(0, 0)), screenshot.find(template));
            }

            @Test
            @DisplayName ("a template with a smaller width and opaque pixels")
            public void smallerWidth() {
                Screenshot screenshot = Screenshot.create(
                        new DummySource(2, 1)
                                .setPixels(1, 0, RED));
                Screenshot template = Screenshot.create(
                        new DummySource(1, 1)
                                .setPixels(0, 0, RED));
                assertEquals(singletonList(new Point(1, 0)), screenshot.find(template));
            }

            @Test
            @DisplayName ("a template with a smaller height and opaque pixels")
            public void smallerHeight() {
                Screenshot screenshot = Screenshot.create(
                        new DummySource(1, 2)
                                .setPixels(0, 1, RED));
                Screenshot template = Screenshot.create(
                        new DummySource(1, 1)
                                .setPixels(0, 0, RED));
                assertEquals(singletonList(new Point(0, 1)), screenshot.find(template));
            }
        }
    }

    @Nested
    @DisplayName ("that is searched for a template range")
    public class RangeSearching {
        @Nested
        @DisplayName ("returns no results")
        public class NoMatches {
            @Test
            @DisplayName ("if no patch matches with the template range")
            public void noPatchMatches() {
                Screenshot screenshot = Screenshot.create(
                        new DummySource(1, 1)
                                .setPixels(0, 0, new Color(229, 0, 0)));
                Screenshot template = Screenshot.create(
                        new DummySource(1, 1)
                                .setPixels(0, 0, RED));
                assertEquals(
                        emptyList(),
                        screenshot.find(
                                template.edit(new MultiplyPixelUnaryOperator(.9f)),
                                template.edit(new MultiplyPixelUnaryOperator(1.1f))));
            }

            @Test
            @DisplayName ("if the template range width is bigger then the screenshot width")
            public void templateWidthIsBiggerThanScreenshotWidth() {
                Screenshot screenshot = Screenshot.create(
                        new DummySource(1, 1)
                                .setPixels(0, 0, RED));
                Screenshot template = Screenshot.create(
                        new DummySource(2, 1)
                                .setPixels(0, 0, RED));
                assertEquals(emptyList(), screenshot.find(template, template));
            }

            @Test
            @DisplayName ("if the template range height is bigger then the screenshot height")
            public void templateHeightIsBiggerThanScreenshotHeight() {
                Screenshot screenshot = Screenshot.create(
                        new DummySource(1, 1)
                                .setPixels(0, 0, RED));
                Screenshot template = Screenshot.create(
                        new DummySource(1, 2)
                                .setPixels(0, 0, RED));
                assertEquals(emptyList(), screenshot.find(template, template));
            }
        }

        @Nested
        @DisplayName ("returns results if a patch matches with")
        public class Matches {
            @Test
            @DisplayName ("a range of templates with the same dimensions")
            public void aPatchMatches() {
                Screenshot screenshot = Screenshot.create(
                        new DummySource(1, 1)
                                .setPixels(0, 0, new Color(230, 0, 0)));
                Screenshot template = Screenshot.create(
                        new DummySource(1, 1)
                                .setPixels(0, 0, RED));
                assertEquals(
                        singletonList(new Point(0, 0)),
                        screenshot.find(
                                template.edit(new MultiplyPixelUnaryOperator(.9f)),
                                template.edit(new MultiplyPixelUnaryOperator(1.1f))));
            }

            @Test
            @DisplayName ("a range of templates with a smaller width")
            public void templateWidthIsSmallerThanScreenshotWidth() {
                Screenshot screenshot = Screenshot.create(
                        new DummySource(2, 1)
                                .setPixels(1, 0, RED));
                Screenshot template = Screenshot.create(
                        new DummySource(1, 1)
                                .setPixels(0, 0, RED));
                assertEquals(singletonList(new Point(1, 0)), screenshot.find(template, template));
            }

            @Test
            @DisplayName ("a range of templates with a smaller height")
            public void templateHeightIsSmallerThanScreenshotHeight() {
                Screenshot screenshot = Screenshot.create(
                        new DummySource(1, 2)
                                .setPixels(0, 1, RED));
                Screenshot template = Screenshot.create(
                        new DummySource(1, 1)
                                .setPixels(0, 0, RED));
                assertEquals(singletonList(new Point(0, 1)), screenshot.find(template, template));
            }
        }

        @Nested
        @DisplayName ("throws an exception when")
        public class ExceptionThrown {
            @Test
            @DisplayName ("the width of the templates are unequal")
            public void widthUnequal() {
                assertThrows(IllegalArgumentException.class, () -> {
                    Screenshot screenshot = Screenshot.create(
                            new DummySource(1, 1)
                                    .setPixels(0, 0, RED));
                    Screenshot template1 = Screenshot.create(
                            new DummySource(1, 1)
                                    .setPixels(0, 0, RED));
                    Screenshot template2 = Screenshot.create(
                            new DummySource(2, 1)
                                    .setPixels(0, 0, RED));
                    screenshot.find(template1, template2);
                });
            }

            @Test
            @DisplayName ("the height of the templates are unequal")
            public void heightUnequal() {
                assertThrows(IllegalArgumentException.class, () -> {
                    Screenshot screenshot = Screenshot.create(
                            new DummySource(1, 1)
                                    .setPixels(0, 0, RED));
                    Screenshot template1 = Screenshot.create(
                            new DummySource(1, 1)
                                    .setPixels(0, 0, RED));
                    Screenshot template2 = Screenshot.create(
                            new DummySource(1, 2)
                                    .setPixels(0, 0, RED));
                    screenshot.find(template1, template2);
                });
            }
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
                Screenshot a = Screenshot.create(
                        new DummySource(1, 1).fill(RED));
                assertNotEquals(a, null);
            }

            @Test
            @DisplayName ("string")
            public void string() {
                Screenshot a = Screenshot.create(
                        new DummySource(1, 1).fill(RED));
                assertNotEquals(a.toString(), "");
                assertNotEquals(a.hashCode(), "".hashCode());
            }

            @Test
            @DisplayName ("another screenshot with a different width")
            public void diffWidth() {
                Screenshot a = Screenshot.create(
                        new DummySource(1, 1).fill(RED));
                Screenshot b = Screenshot.create(
                        new DummySource(2, 1).fill(RED));
                assertNotEquals(a, b);
                assertNotEquals(a.hashCode(), b.hashCode());
            }

            @Test
            @DisplayName ("another screenshot with a different height")
            public void diffHeight() {
                Screenshot a = Screenshot.create(
                        new DummySource(1, 1)
                                .fill(RED));
                Screenshot b = Screenshot.create(
                        new DummySource(1, 2)
                                .fill(RED));
                assertNotEquals(a, b);
                assertNotEquals(a.hashCode(), b.hashCode());
            }

            @Test
            @DisplayName ("another screenshot with different pixels")
            public void diffPixels() {
                Screenshot a = Screenshot.create(
                        new DummySource(1, 1)
                                .fill(RED));
                Screenshot b = Screenshot.create(
                        new DummySource(1, 1)
                                .fill(BLUE));
                assertNotEquals(a, b);
                assertNotEquals(a.hashCode(), b.hashCode());
            }
        }

        @Nested
        @DisplayName ("is equal to")
        public class Equals {
            @Test
            @DisplayName ("another screenshot with identical content")
            public void identicalContent() {
                Screenshot a = Screenshot.create(
                        new DummySource(1, 1)
                                .fill(RED));
                Screenshot b = Screenshot.create(
                        new DummySource(1, 1)
                                .fill(RED));
                assertEquals(a, b);
                assertEquals(a.hashCode(), b.hashCode());
            }

            @Test
            @DisplayName ("the same screenshot")
            public void same() {
                Screenshot a = Screenshot.create(
                        new DummySource(1, 1)
                                .fill(RED));
                assertEquals(a, a);
                assertEquals(a.hashCode(), a.hashCode());
            }
        }
    }
}