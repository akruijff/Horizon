package org.mazarineblue.horizon.library.client.application.exceptions;

public class PluginRequired extends RuntimeException {
    public PluginRequired() {
        super("A plugin is required");
    }
}
