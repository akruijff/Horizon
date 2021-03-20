package org.mazarineblue.horizon.library.client.application.util;

import org.mazarineblue.horizon.library.client.application.*;
import org.mazarineblue.horizon.library.client.application.exceptions.*;
import org.mazarineblue.horizon.library.client.application.ports.*;

public class ConnectionX implements Connection {
    public static final int THROW_NONE = 0;
    public static final int THROW_CONNECTION_FAILED = 1;
    public static final int THROW_DISCONNECTED_FAILED = 2;
    public static final int THROW_FETCH_PLUGIN_NAMES_FAILED = 4;
    public static final int THROW_WRITING_FAILED1 = 8;
    public static final int THROW_WRITING_FAILED2 = 16;
    public static final int THROW_WRITING_FAILED3 = 32;
    public static final int THROW_WRITING_FAILED4 = 64;

    protected final int throwException;
    private final String[] args;
    private final ScreenshotAnalyser screenshotAnalyser;
    private PluginSettings settings;

    private boolean connected = false;
    private boolean disconnected = false;
    private boolean fetchPluginNames = false;
    private boolean startMonitor = false;
    private boolean stopMonitor = false;

    public ConnectionX(int throwException) {
        this.throwException = throwException;
        this.args = new String[0];
        this.screenshotAnalyser = null;
    }

    public ConnectionX(int throwException, String[] args) {
        this.throwException = throwException;
        this.args = args;
        this.screenshotAnalyser = null;
    }

    public ConnectionX(String[] args) {
        this.throwException = THROW_NONE;
        this.args = args;
        this.screenshotAnalyser = null;
    }

    public ConnectionX(int throwException, ScreenshotAnalyser screenshotAnalyser) {
        this.throwException = throwException;
        this.screenshotAnalyser = screenshotAnalyser;
        this.args = new String[0];
    }

    public ConnectionX(ScreenshotAnalyser screenshotAnalyser) {
        this.throwException = THROW_NONE;
        this.screenshotAnalyser = screenshotAnalyser;
        this.args = new String[0];
    }

    public boolean isConnectedCalled() {
        return connected;
    }

    public boolean isDisconnectedCalled() {
        return disconnected;
    }

    public boolean isStartMonitorCalled() {
        return startMonitor;
    }

    public boolean isStopMonitorCalled() {
        return stopMonitor;
    }

    public boolean isFetchPluginNamesCalled() {
        return fetchPluginNames;
    }

    @Override
    public void connect() throws ConnectionFailed {
        connected = true;
        if ((throwException & THROW_CONNECTION_FAILED) != 0)
            throw new ConnectionFailed(new RuntimeException());
    }

    @Override
    public void disconnect() throws DisconnectedFailed {
        disconnected = true;
        if ((throwException & THROW_DISCONNECTED_FAILED) != 0)
            throw new DisconnectedFailed(new RuntimeException());
    }

    @Override
    public String[] fetchPluginNames() throws CommunicationFailed {
        fetchPluginNames = true;
        if ((throwException & THROW_FETCH_PLUGIN_NAMES_FAILED) != 0)
            throw new CommunicationFailed(new RuntimeException());
        if (args == null)
            throw new UnsupportedOperationException();
        return args;
    }

    @Override
    public void monitor() throws CommunicationFailed {
        startMonitor = true;
        if ((throwException & THROW_WRITING_FAILED1) != 0)
            throw new CommunicationFailed(new RuntimeException());
    }

    @Override
    public void settings(PluginSettings settings) throws CommunicationFailed {
        this.settings = settings;
        if ((throwException & THROW_WRITING_FAILED3) != 0)
            throw new CommunicationFailed(new RuntimeException());
    }

    @Override
    public String[] analyseScreenshot(int[] pixels) throws CommunicationFailed {
        if ((throwException & THROW_WRITING_FAILED4) != 0)
            throw new CommunicationFailed(new RuntimeException());
        return screenshotAnalyser.analyse(pixels);
    }
}
