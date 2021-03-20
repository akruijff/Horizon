package org.mazarineblue.horizon.library.screenshot;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.*;
import org.junit.jupiter.params.aggregator.*;
import org.junit.jupiter.params.provider.*;
import org.mazarineblue.horizon.library.core.*;
import org.mazarineblue.horizon.library.screenshot.exceptions.*;
import org.mazarineblue.horizon.test.convertor.*;

import java.io.*;
import java.util.*;
import java.util.function.*;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName ("A BufferedImageScreenshot")
public class BufferedImageScreenshotTest {
    @BeforeAll
    public static void setup() {
        TypeArgumentsAggregator.put(Screenshot.class, new Function<>() {
            @Override
            public Object apply(ArgumentsAccessor accessor) {
                String file = TypeArgumentsAggregator.get(accessor, String.class);
                try (InputStream input = this.getClass().getResourceAsStream(file)) {
                    if (input == null)
                        throw new ResourceNotFoundException(file);
                    return BufferedImageScreenshot.create(input);
                } catch (IOException e) {
                    throw new ResourceNotFoundException(file, e);
                }
            }
        });
    }

    @ParameterizedTest
    @DisplayName ("matches a template if the pixels are the same or transparent")
    @CsvSource (value = {
            "/red_red.png, /red_red.png",
            "/red_red.png, /red_transparent.png",
            "/red_blue.png, /red_blue.png",
            "/red_blue.png, /red_transparent.png",
    })
    public void match(@FirstConvertor Screenshot screenshot, @Convertor Screenshot template) {
        List<Point> list = screenshot.find(template);
        assertEquals(1, list.size());
    }

    @ParameterizedTest
    @CsvSource (value = {
            "/red_red.png, /red_blue.png",
            "/red_blue.png, /red_red.png",
    })
    @DisplayName ("does npt matches a template if the pixels are the different and not transparent")
    public void noMatch(@FirstConvertor Screenshot screenshot, @Convertor Screenshot template) {
        List<Point> list = screenshot.find(template);
        assertEquals(0, list.size());
    }
}
