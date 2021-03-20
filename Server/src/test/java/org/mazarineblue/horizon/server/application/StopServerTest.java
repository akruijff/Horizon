package org.mazarineblue.horizon.server.application;

import org.junit.jupiter.api.*;
import org.mazarineblue.horizon.server.application.ports.*;
import org.mazarineblue.horizon.server.application.util.*;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName ("The StopServer command")
public class StopServerTest {
    @Test
    @DisplayName ("stops the server")
    public void execute() {
        CallbackSpy callback = new CallbackSpy();
        ServerSpy server = new ServerSpy();
        new StopServer(callback, server).execute();
        assertTrue(server.isStop());
        assertTrue(callback.isDone());
        assertNull(callback.getException());
    }

    @Test
    @DisplayName ("passes exceptions to the callback")
    public void exceptions() {
        CallbackSpy callback = new CallbackSpy();
        Server server = new ServerThrowsExceptionStub();
        new StopServer(callback, server).execute();
        assertFalse(callback.isDone());
        assertEquals(RuntimeException.class, callback.getException().getClass());
    }
}
