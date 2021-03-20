package org.mazarineblue.horizon.library.client.connection.util;

import org.mazarineblue.horizon.library.client.application.ports.*;
import org.mazarineblue.horizon.library.client.connection.*;

import java.io.*;
import java.net.*;

public class Server<T> implements AutoCloseable {
    private final Command.Callback<T> callback;
    private final ServerSocket serverSocket;

    public Server(Command.Callback<T> callback, int port) throws IOException {
        this.callback = callback;
        serverSocket = new ServerSocket(port);
    }

    public void doTask(Task<T> task) {
        new Thread(() -> run(task)).start();
    }

    private void run(Task<T> task) {
        try {
            Socket socket = serverSocket.accept();
            TestStreamService stream = new TestStreamService(socket);
            T value = task.execute(stream);
            callback.done(value);
        } catch (Exception e) {
            callback.exception(e);
        }
    }

    public interface Task<T> {
        T execute(TestStreamService stream) throws Exception;
    }

    @Override
    public void close() throws Exception {
        serverSocket.close();
    }
}
