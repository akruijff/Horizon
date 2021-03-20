package org.mazarineblue.horizon.server.application.util;

import org.mazarineblue.horizon.library.instruction.*;
import org.mazarineblue.horizon.server.application.ports.*;

import java.awt.image.*;
import java.time.*;

public class ConnectionSpy implements Connection {
    private String[] lines;
    private Instruction[] instructions;

    public String[] getLines() {
        return lines;
    }

    public Instruction[] getInstructions() {
        return instructions;
    }

    @Override
    public String clientName() {
        throw new UnsupportedOperationException();
    }

    @Override
    public LocalDateTime creationTime() {
        throw new UnsupportedOperationException();
    }

    @Override
    public BufferedImage receiveScreenshot() {
        throw new UnsupportedOperationException();
    }

    @Override
    public String receiveLine() {
        throw new UnsupportedOperationException();
    }

    @Override
    public void send(String[] lines) {
        this.lines = lines;
    }

    @Override
    public void send(Instruction[] instructions) {
        this.instructions = instructions;
    }
}
