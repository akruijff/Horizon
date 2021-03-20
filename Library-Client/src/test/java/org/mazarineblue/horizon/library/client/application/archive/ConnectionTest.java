package org.mazarineblue.horizon.library.client.application.archive;

import org.junit.jupiter.api.*;
import org.mazarineblue.horizon.library.client.application.exceptions.*;
import org.mazarineblue.horizon.library.client.application.ports.*;
import org.mazarineblue.horizon.library.client.application.util.*;

import static org.junit.jupiter.api.Assertions.*;

public class ConnectionTest {
    @Test
    public void When_no_exception_is_thrown_by_connection_then_connection_and_callback_are_called() {
        CallbackSpy<?> callback = new CallbackSpy<>();
        ConnectionX connection = new ConnectionX(bytes -> new String[]{""});
        new Connect(callback, connection).execute();

        assertTrue(connection.isConnectedCalled());
        assertTrue(callback.isDone());
        assertNull(callback.getThrowable());
    }

    @Test
    public void When_exception_is_thrown_by_connection_then_callback_receives_that_exception() {
        CallbackSpy<?> callback = new CallbackSpy<>();
        Connection connection = new ExceptionThrowingConnectionStub();
        new Connect(callback, connection).execute();

        assertFalse(callback.isDone());
        assertEquals(ConnectionFailed.class, callback.getThrowable().getClass());
    }
}
