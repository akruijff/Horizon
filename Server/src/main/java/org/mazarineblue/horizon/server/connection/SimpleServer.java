package org.mazarineblue.horizon.server.connection;

import org.mazarineblue.horizon.server.connection.port.*;

import java.io.*;
import java.net.*;

class SimpleServer {
    private final ServerListener listener;
    private final ServerSocket serverSocket;
    private final Thread thread;
    private boolean run = false;

    public SimpleServer(int port, ServerListener listener) throws IOException {
        this.listener = listener;
        this.serverSocket = new ServerSocket(port);
        thread = new Thread(this::run);
        thread.setUncaughtExceptionHandler((t, e) -> listener.exception(e));
    }

    private void run() {
        while (run)
            try {
                listener.clientConnected(serverSocket.accept());
            } catch (IOException e) {
                // This means the socket is closed
            }
    }

    public void start() {
        run = true;
        thread.start();
    }

    public void close() throws IOException {
        run = false;
        serverSocket.close();
    }
}
