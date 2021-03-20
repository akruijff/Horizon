package org.mazarineblue.horizon.library.client.connection;

import org.mazarineblue.horizon.library.client.application.*;
import org.mazarineblue.horizon.library.client.application.exceptions.*;
import org.mazarineblue.horizon.library.client.application.ports.*;
import org.mazarineblue.horizon.library.client.connection.exceptions.*;
import org.mazarineblue.horizon.library.client.connection.util.*;

import java.io.*;
import java.net.*;

public class ConnectionToServer implements Connection {
    private final String host;
    private final int port;
    private StreamService service;

    public ConnectionToServer(String host, int port) {
        this.host = host;
        this.port = port;
    }
    public ConnectionToServer(StreamService service) {
        this.service = service;
        this.host = "";
        this.port = 0;
    }

    @Override
    public void check() {
        if (host == null)
            throw new HostnameRequired();
    }

    @Override
    public void connect() throws ConnectionFailed {
        try {
            service = new StreamServiceImpl(new Socket(host, port));
        } catch (IOException e) {
            service = null;
            throw new ConnectionFailed(e);
        }
    }

    @Override
    public void disconnect() throws DisconnectedFailed {
        try {
            if (service == null)
                return;
            service.close();
            service = null;
        } catch (IOException e) {
            throw new DisconnectedFailed(e);
        }
    }

    @Override
    public String[] fetchPluginNames() throws CommunicationFailed {
        try {
            service.writeLine("1.0 list plugin names");
            return service.readLines();
        } catch (IOException e) {
            throw new CommunicationFailed(e);
        }
    }

    @Override
    public void monitor() throws CommunicationFailed {
        try {
            service.writeLine("1.0 monitor");
        } catch (IOException e) {
            throw new CommunicationFailed(e);
        }
    }

    @Override
    public void settings(PluginSettings settings) throws CommunicationFailed {
        try {
            service.writeLine(settings.getPlugin());
            service.writeLine(settings.isShowOnCanvas() ? "Show on canvas" : "Hide from canvas");
        } catch (IOException e) {
            throw new CommunicationFailed(e);
        }
    }

    @Override
    public String[] analyseScreenshot(int[] pixels) throws CommunicationFailed {
        try {
            service.writeBytes(pixels);
            return service.readLines();
        } catch (IOException e) {
            throw new CommunicationFailed(e);
        }
    }
}
