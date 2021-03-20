package org.mazarineblue.horizon.server.application.util;

import org.mazarineblue.horizon.server.application.ports.*;

import java.awt.image.*;
import java.io.*;

public class Receive {
    private final Connection connection;

    public Receive(Connection connection) {
        this.connection = connection;
    }

    public String pluginName() throws IOException {
        return connection.receiveLine();
    }

    public boolean ShowOnCanvas() throws IOException {
        return connection.receiveLine().equals("Show on canvas");
    }

    public String line() throws IOException {
        return connection.receiveLine();
    }

    public BufferedImage screenshot() throws IOException {
        return connection.receiveScreenshot();
    }
}
