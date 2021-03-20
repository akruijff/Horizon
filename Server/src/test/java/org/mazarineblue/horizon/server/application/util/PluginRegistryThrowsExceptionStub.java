package org.mazarineblue.horizon.server.application.util;

import org.mazarineblue.horizon.library.plugins.*;
import org.mazarineblue.horizon.server.application.ports.*;

public class PluginRegistryThrowsExceptionStub implements PluginRegistry {
    @Override
    public Plugin findPlugin(String name) {
        throw new RuntimeException();
    }

    @Override
    public Plugin[] listPlugins() {
        throw new RuntimeException();
    }

    @Override
    public String[] listPluginNames() {
        throw new RuntimeException();
    }
}
