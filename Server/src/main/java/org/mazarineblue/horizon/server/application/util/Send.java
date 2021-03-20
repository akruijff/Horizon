package org.mazarineblue.horizon.server.application.util;

import org.mazarineblue.horizon.library.instruction.*;
import org.mazarineblue.horizon.server.application.ports.*;

import java.io.*;

public class Send {
    private final Connection connection;

    public Send(Connection connection) {
        this.connection = connection;
    }

    public void lines(String[] lines) throws IOException {
        connection.send(lines);
    }

    public void instructions(Instruction[] instructions) throws IOException {
        connection.send(instructions);
    }
}
