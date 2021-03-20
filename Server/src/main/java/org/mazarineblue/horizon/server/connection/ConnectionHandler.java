package org.mazarineblue.horizon.server.connection;

import org.mazarineblue.horizon.library.instruction.*;
import org.mazarineblue.horizon.server.application.ports.*;

import java.awt.image.*;
import java.io.*;
import java.net.*;
import java.time.*;
import java.util.*;

public class ConnectionHandler implements Connection {
    private final ConnectionService service;
    private final LocalDateTime creationTime;

    public ConnectionHandler(Socket socket) throws IOException {
        service = new ConnectionService(socket);
        creationTime = LocalDateTime.now();
    }

    @Override
    public String clientName() {
        return service.clientName();
    }

    @Override
    public LocalDateTime creationTime() {
        return creationTime;
    }

    @Override
    public String receiveLine() throws IOException {
        return service.readLine();
    }

    @Override
    public void send(Instruction[] instructions) throws IOException {
        String[] lines = Arrays.stream(instructions)
                .map(Instruction::toString)
                .toArray(value -> new String[instructions.length]);
        service.writeLines(lines);
    }

    @Override
    public void send(String[] lines) throws IOException {
        service.writeLines(lines);
    }

    @Override
    public BufferedImage receiveScreenshot() throws IOException {
        return service.readBitmap();
    }
}
