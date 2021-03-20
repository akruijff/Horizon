package org.mazarineblue.horizon.library.plugins;

import org.junit.jupiter.api.*;
import org.mazarineblue.horizon.library.core.*;
import org.mazarineblue.horizon.library.plugins.util.*;
import org.mazarineblue.horizon.library.screenshot.*;
import org.mazarineblue.horizon.library.screenshot.util.*;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName ("A plugin")
public class AbstractPluginTest {
    @Test
    @DisplayName ("receives a config from the init method")
    public void test() {
        AbstractPluginSpy spy = new AbstractPluginSpy();
        Config expected = name -> Screenshot.create(new DummySource(new Size(0, 0)));
        spy.init(expected);
        assertSame(expected, spy.config());
    }
}
