package org.mazarineblue.horizon.server.plugins.registry;

import org.mazarineblue.horizon.library.plugins.*;
import org.mazarineblue.horizon.server.application.ports.*;

import java.util.*;

public class PluginRegistryImpl implements PluginRegistry {

    @Override
    public Plugin findPlugin(String name) {
        return new FindProvider(Plugin.class).byName(name);
    }

    @Override
    public Plugin[] listPlugins() {
        return new FindProvider(Plugin.class).list();
    }

    @Override
    public String[] listPluginNames() {
        return new FindProvider(Plugin.class).listNames();
    }

    private static class FindProvider {
        private final ServiceLoader<Plugin> loader;

        public FindProvider(Class<Plugin> type) {
            loader = ServiceLoader.load(type);
        }

        public Plugin byName(String name) {
            return loader.stream()
                    .map(ServiceLoader.Provider::get)
                    .filter(p -> p.name().equals(name))
                    .findFirst().orElseThrow(NoSuchProviderException::new);
        }

        public Plugin[] list() {
            return loader.stream()
                    .map(ServiceLoader.Provider::get)
                    .toArray(Plugin[]::new);
        }

        public String[] listNames() {
            return loader.stream()
                    .map(ServiceLoader.Provider::get)
                    .map(Plugin::name)
                    .toArray(String[]::new);
        }
    }
}
