package org.mazarineblue.horizon.test;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.*;
import org.junit.jupiter.params.provider.*;
import org.mazarineblue.horizon.test.convertor.*;
import org.mazarineblue.horizon.test.util.*;

import static org.junit.jupiter.api.Assertions.*;

public class ConvertorTest {
    @BeforeAll
    public static void setup() {
        TypeArgumentsAggregator.put(MyObject.class, accessor -> {
            int x = TypeArgumentsAggregator.get(accessor, Integer.class);
            int y = TypeArgumentsAggregator.get(accessor, Integer.class);
            return new MyObject(x, y);
        });
    }

    @ParameterizedTest
    @CsvSource (value = {
            "1, 2, 3, 4, 5, 6",
    })
    public void test1(@FirstConvertor MyObject a, @Convertor MyObject b, @Convertor MyObject c) {
        assertEquals(new MyObject(1, 2), a);
        assertEquals(new MyObject(3, 4), b);
        assertEquals(new MyObject(5, 6), c);
    }

    @ParameterizedTest
    @CsvSource (value = {
            "3, 4, 5, 6, 7, 8",
    })
    public void test2(@FirstConvertor MyObject a, @Convertor MyObject b, @Convertor MyObject c) {
        assertEquals(new MyObject(3, 4), a);
        assertEquals(new MyObject(5, 6), b);
        assertEquals(new MyObject(7, 8), c);
    }
}
