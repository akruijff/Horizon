package org.mazarineblue.horizon.library.client.application.util;

import org.mazarineblue.horizon.library.client.application.*;
import org.mazarineblue.horizon.library.client.application.ports.*;

public class ConnectionSpy implements Connection {
    private boolean connect;
    private boolean disconnected;
    private boolean startMonitor;
    private PluginSettings settings;
    private byte[] analyseScreenshot;
    private boolean fetchPluginNamesCalled;

    public boolean isConnect() {
        return connect;
    }

    public boolean isDisconnected() {
        return disconnected;
    }

    public PluginSettings getSettings() {
        return settings;
    }

    public byte[] getAnalyseScreenshot() {
        return analyseScreenshot;
    }

    public boolean isFetchPluginNamesCalled() {
        return fetchPluginNamesCalled;
    }

    @Override
    public void connect() {
        connect = true;
    }

    @Override
    public void disconnected() {
        disconnected = true;
    }

    @Override
    public String[] fetchPluginNames() {
        fetchPluginNamesCalled = true;
        return new String[0];
    }

    @Override
    public void startMonitor() {
        startMonitor = true;
    }

    @Override
    public void setSettings(PluginSettings settings) {
        this.settings = settings;
    }

    @Override
    public String[] analyseScreenshot(byte[] arr) {
        analyseScreenshot = arr;
        return new String[0];
    }
}
