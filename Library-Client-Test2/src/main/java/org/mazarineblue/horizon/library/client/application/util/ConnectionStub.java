package org.mazarineblue.horizon.library.client.application.util;

import org.mazarineblue.horizon.library.client.application.*;
import org.mazarineblue.horizon.library.client.application.ports.*;

public class ConnectionStub implements Connection {
    private final String[] receiveLines;

    public ConnectionStub(String[] receiveLines) {
        this.receiveLines = receiveLines;
    }

    @Override
    public void connect() {
    }

    @Override
    public void disconnected() {
    }

    @Override
    public String[] fetchPluginNames() {
        return receiveLines;
    }

    @Override
    public void startMonitor() {
    }

    @Override
    public void setSettings(PluginSettings settings) {
    }

    @Override
    public String[] analyseScreenshot(byte[] arr) {
        return receiveLines;
    }
}
