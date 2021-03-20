package org.mazarineblue.horizon.server.application;

import org.mazarineblue.horizon.server.application.ports.*;
import org.mazarineblue.horizon.server.application.util.*;

public class ListPluginNames implements Command {
    private final Callback callback;
    private final Connection connection;
    private final PluginRegistry registry;

    public ListPluginNames(Callback callback, Connection connection, PluginRegistry registry) {
        this.callback = callback;
        this.connection = connection;
        this.registry = registry;
    }

    @Override
    public void execute() {
        try {
            String[] names = registry.listPluginNames();
            new Send(connection).lines(names);
            callback.done();
        } catch (Exception e) {
            callback.exception(e);
        }
    }
}
