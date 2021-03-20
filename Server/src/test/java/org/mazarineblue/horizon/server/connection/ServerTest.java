package org.mazarineblue.horizon.server.connection;

import org.awaitility.*;
import org.junit.jupiter.api.*;
import org.mazarineblue.horizon.server.connection.port.*;

import java.io.*;
import java.net.*;
import java.util.concurrent.atomic.*;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName ("A server")
public class ServerTest {
    private static final int PORT = 4444;

    private ServerHandler handler;
    private Socket socket;
    private SocketRunnableSpy spy;
    private long mainThreadId;

    @BeforeEach
    public void setup() {
        mainThreadId = Thread.currentThread().getId();
        handler = new ServerHandler(spy = new SocketRunnableSpy());
    }

    @AfterEach
    public void teardown() {
        closeServer();
        closeSocket();
        spy = null;
        mainThreadId = 0;
    }

    private void closeServer() {
        try {
            if (handler != null)
                handler.stop();
        } catch (IOException e) {
            // Nothing to do here
        } finally {
            handler = null;
        }
    }

    private void closeSocket() {
        try {
            if (socket != null)
                socket.close();
        } catch (IOException e) {
            // Nothing to do here
        } finally {
            socket = null;
        }
    }

    @Test
    @DisplayName ("does not call the callback when started but no client connects")
    public void The_server_callback_is_not_called_when_no_clients_connects_after_the_server_is_started() throws IOException {
        handler.start(PORT);
        assertFalse(spy.called.get());
    }

    @Test
    @DisplayName ("call the callback when started and client connects")
    public void clientConnected() throws IOException {
        handler.start(PORT);
        socket = new Socket("localhost", PORT);
        Awaitility.await().untilTrue(spy.called);
        assertTrue(spy.called.get());
        assertNotEquals(mainThreadId, spy.serverThreadId);
        assertNotEquals(mainThreadId, spy.clientThreadId);
        assertNotEquals(spy.serverThreadId, spy.clientThreadId);
    }

    @Test
    @DisplayName ("throws an exception when a client connects but the server is not started")
    public void The_server_callback_is_not_called_when_a_client_connects_and_the_server_is_not_started() {
        assertThrows(IOException.class, () -> new Socket("localhost", PORT));
    }

    static class SocketRunnableSpy implements SocketRunnable {
        final AtomicBoolean initialized = new AtomicBoolean();
        final AtomicBoolean called = new AtomicBoolean();
        long serverThreadId;
        long clientThreadId;

        @Override
        public void initialize(Socket socket) {
            serverThreadId = Thread.currentThread().getId();
            initialized.set(true);
        }

        @Override
        public void run() {
            clientThreadId = Thread.currentThread().getId();
            called.set(true);
        }

        @Override
        public void exception(Throwable e) {
            throw new UnsupportedOperationException(e);
        }
    }
}
