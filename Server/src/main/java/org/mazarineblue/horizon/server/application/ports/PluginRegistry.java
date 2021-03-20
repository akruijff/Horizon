package org.mazarineblue.horizon.server.application.ports;

import org.mazarineblue.horizon.library.plugins.*;

public interface PluginRegistry {
    Plugin findPlugin(String name);
    Plugin[] listPlugins();
    String[] listPluginNames();
}
