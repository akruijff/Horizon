package org.mazarineblue.horizon.server.application;

import org.junit.jupiter.api.*;
import org.mazarineblue.horizon.server.application.ports.*;
import org.mazarineblue.horizon.server.application.util.*;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName ("The StartServer command")
public class StartServerTest {
    @Test
    @DisplayName ("starts the server")
    public void execute() {
        CallbackSpy callback = new CallbackSpy();
        ServerSpy server = new ServerSpy();
        int port = 4444;
        new StartServer(callback, server, port).execute();
        assertEquals(port, server.getPort());
        assertTrue(server.isStart());
        assertTrue(callback.isDone());
        assertNull(callback.getException());
    }

    @Test
    @DisplayName ("passes exceptions to the callback")
    public void exceptions() {
        CallbackSpy callback = new CallbackSpy();
        Server server = new ServerThrowsExceptionStub();
        int port = 4444;
        new StartServer(callback, server, port).execute();
        assertFalse(callback.isDone());
        assertEquals(RuntimeException.class, callback.getException().getClass());
    }
}
