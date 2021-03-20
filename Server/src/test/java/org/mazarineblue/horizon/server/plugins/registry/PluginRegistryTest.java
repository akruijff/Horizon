package org.mazarineblue.horizon.server.plugins.registry;

import org.junit.jupiter.api.*;
import org.mazarineblue.horizon.library.plugins.*;
import org.mazarineblue.horizon.server.application.ports.*;
import org.mazarineblue.horizon.server.plugins.registry.util.*;

import static java.util.Arrays.*;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName ("A plugin registry")
public class PluginRegistryTest {
    @BeforeEach
    public void setup() {
        PluginSpy.clean();
    }

    @Test
    @DisplayName ("throws an exception if the plugin does not exist")
    public void nonExistingProvider() {
        assertThrows(NoSuchProviderException.class, () -> {
            PluginRegistry registry = new PluginRegistryImpl();
            registry.findPlugin(PluginSpy.NON_EXISTING_NAME);
        });
    }

    @Test
    @DisplayName ("returns the plugin if the plugin does exist")
    public void existingProvider() {
        PluginRegistry registry = new PluginRegistryImpl();
        Plugin plugin = registry.findPlugin(PluginSpy.NAME);
        plugin.analyse(null);
        assertEquals(1, PluginSpy.callCount());
    }

    @Test
    @DisplayName ("returns a list of plugins")
    public void listPlugins() {
        PluginRegistry registry = new PluginRegistryImpl();
        String[] arr = registry.listPluginNames();
        assertTrue(asList(arr).contains(PluginSpy.NAME));
    }
}
