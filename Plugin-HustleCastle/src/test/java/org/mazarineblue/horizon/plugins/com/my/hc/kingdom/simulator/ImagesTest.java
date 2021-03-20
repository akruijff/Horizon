package org.mazarineblue.horizon.plugins.com.my.hc.kingdom.simulator;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.*;
import org.junit.jupiter.params.provider.*;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName ("A Images object")
public class ImagesTest {
    private static Images images = new Images();

    @BeforeAll
    public static void setup() {
        images = new Images();
    }

    @AfterAll
    public static void teardown() {
        images = null;
    }

    @ParameterizedTest
    @ValueSource (strings = {"initialisation", "loading", "home", "map"})
    @DisplayName ("has these screenshots")
    public void init(String name) {
        assertNotNull(images.get(name));
    }
}
