package org.mazarineblue.horizon.server.application.util;

import org.mazarineblue.horizon.library.instruction.*;
import org.mazarineblue.horizon.server.application.ports.*;

import java.awt.image.*;
import java.time.*;

public class ConnectionStub implements Connection {
    private final String request;

    public ConnectionStub(String request) {
        this.request = request;
    }

    @Override
    public String clientName() {
        return "client name";
    }

    @Override
    public LocalDateTime creationTime() {
        return LocalDateTime.now();
    }

    @Override
    public BufferedImage receiveScreenshot() {
        throw new UnsupportedOperationException();
    }

    @Override
    public String receiveLine() {
        return request;
    }

    @Override
    public void send(String[] lines) {
        throw new UnsupportedOperationException();
    }

    @Override
    public void send(Instruction[] instructions) {
        throw new UnsupportedOperationException();
    }
}
