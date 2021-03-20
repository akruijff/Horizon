package org.mazarineblue.horizon.server.application.util;

import org.mazarineblue.horizon.library.instruction.*;
import org.mazarineblue.horizon.server.application.ports.*;

import java.awt.image.*;
import java.time.*;

public class ConnectionThrowsExceptionStub implements Connection {
    @Override
    public String clientName() {
        throw new RuntimeException();
    }

    @Override
    public LocalDateTime creationTime() {
        throw new RuntimeException();
    }

    @Override
    public BufferedImage receiveScreenshot() {
        throw new RuntimeException();
    }

    @Override
    public String receiveLine() {
        throw new RuntimeException();
    }

    @Override
    public void send(String[] lines) {
        throw new RuntimeException();
    }

    @Override
    public void send(Instruction[] instructions) {
        throw new RuntimeException();
    }
}
