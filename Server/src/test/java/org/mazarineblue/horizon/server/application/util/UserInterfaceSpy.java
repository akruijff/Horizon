package org.mazarineblue.horizon.server.application.util;

import org.mazarineblue.horizon.server.application.ports.*;

import java.time.*;

public class UserInterfaceSpy implements UserInterface {
    private LocalDateTime connected;
    private LocalDateTime disconnected;

    public boolean isConnected() {
        return connected != null;
    }

    public LocalDateTime connected() {
        return connected;
    }

    public boolean isDisconnected() {
        return disconnected != null;
    }

    public LocalDateTime disconnected() {
        return disconnected;
    }

    @Override
    public void connected(String name, LocalDateTime creationTime) {
        connected = LocalDateTime.now();
    }

    @Override
    public void disconnected(String name) {
        disconnected = LocalDateTime.now();
    }

    @Override
    public Canvas setup(String clientName) {
        throw new UnsupportedOperationException();
    }

    @Override
    public void teardown(String clientName) {
        throw new UnsupportedOperationException();
    }
}
