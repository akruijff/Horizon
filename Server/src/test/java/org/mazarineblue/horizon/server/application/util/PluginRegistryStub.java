package org.mazarineblue.horizon.server.application.util;

import org.mazarineblue.horizon.library.plugins.*;
import org.mazarineblue.horizon.server.application.ports.*;

public class PluginRegistryStub implements PluginRegistry {
    private final String[] names;
    private final Plugin plugin;

    public PluginRegistryStub(String[] names) {
        this.names = names;
        this.plugin = null;
    }

    public PluginRegistryStub(Plugin plugin) {
        this.names = null;
        this.plugin = plugin;
    }

    @Override
    public Plugin findPlugin(String name) {
        if (plugin != null)
            return plugin;
        throw new UnsupportedOperationException();
    }

    @Override
    public Plugin[] listPlugins() {
        if (plugin != null)
            return new Plugin[]{plugin};
        throw new UnsupportedOperationException();
    }

    @Override
    public String[] listPluginNames() {
        if (names != null)
            return names;
        throw new UnsupportedOperationException();
    }
}
