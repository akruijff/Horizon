package org.mazarineblue.horizon.server.connection;

import org.mazarineblue.horizon.server.connection.port.*;

import java.io.*;
import java.net.*;

public class RunnerServer {
    private final SimpleServer server;

    RunnerServer(int port, SocketRunnable runnable) throws IOException {
        this.server = new SimpleServer(port, new RunnerServerListener(runnable));
    }

    public void start() {
        server.start();
    }

    public void close() throws IOException {
        server.close();
    }

    private static class RunnerServerListener implements ServerListener {
        private final SocketRunnable runnable;

        public RunnerServerListener(SocketRunnable runnable) {
            this.runnable = runnable;
        }

        @Override
        public void clientConnected(Socket socket) {
            runnable.initialize(socket);
            Thread thread = new Thread(runnable);
            thread.setUncaughtExceptionHandler((t, e) -> runnable.exception(e));
            thread.start();
        }

        @Override
        public void exception(Throwable e) {
            runnable.exception(e);
        }
    }
}
