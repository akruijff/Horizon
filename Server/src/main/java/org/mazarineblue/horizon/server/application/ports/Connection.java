package org.mazarineblue.horizon.server.application.ports;

import org.mazarineblue.horizon.library.instruction.*;

import java.awt.image.*;
import java.io.*;
import java.time.*;

public interface Connection {
    String clientName();
    LocalDateTime creationTime();

    BufferedImage receiveScreenshot() throws IOException;
    String receiveLine() throws IOException;
    void send(String[] lines) throws IOException;
    void send(Instruction[] instructions) throws IOException;
}
