package org.mazarineblue.horizon.server.connection;

import org.mazarineblue.horizon.server.application.ports.*;
import org.mazarineblue.horizon.server.connection.port.*;

import java.io.*;

public class ServerHandler implements Server {
    private final SocketRunnable runnable;
    private RunnerServer server;

    public ServerHandler(SocketRunnable runnable) {
        this.runnable = runnable;
    }

    @Override
    public void start(int port) throws IOException {
        server = new RunnerServer(port, runnable);
        server.start();
    }

    @Override
    public void stop() throws IOException {
        if (server != null) {
            server.close();
            server = null;
        }
    }
}
