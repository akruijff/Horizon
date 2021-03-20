package org.mazarineblue.horizon.library.client.application;

import org.junit.jupiter.api.*;
import org.mazarineblue.horizon.library.client.application.exceptions.*;
import org.mazarineblue.horizon.library.client.application.ports.*;
import org.mazarineblue.horizon.library.client.application.util.*;

import static org.awaitility.Awaitility.*;
import static org.junit.jupiter.api.Assertions.*;

public class FetchPluginNamesTest {
    @Test
    public void When_no_exception_is_thrown_by_connection_then_connection_receives_a_message() {
        CallbackSpy<String[]> callback = new CallbackSpy<>();
        ConnectionSpy connection = new ConnectionSpy();
        new FetchPluginNames(callback, connection).execute();

        await().until(callback::isDone);
        assertTrue(connection.isFetchPluginNamesCalled());
        assertNull(callback.getThrowable());

    }

    @Test
    public void When_no_exception_is_thrown_by_connection_then_connection_returns_messages() {
        String[] expected = {"first", "second"};
        CallbackSpy<String[]> callback = new CallbackSpy<>();
        Connection connection = new ConnectionStub(expected);
        new FetchPluginNames(callback, connection).execute();

        await().until(callback::isDone);
        assertArrayEquals(expected, callback.getDone());
        assertNull(callback.getThrowable());
    }

    @Test
    public void When_exception_is_thrown_by_connection_then_callback_receives_that_exception() {
        CallbackSpy<String[]> callback = new CallbackSpy<>();
        Connection connection = new ExceptionThrowingConnectionStub();
        new FetchPluginNames(callback, connection).execute();

        await().until(() -> callback.getThrowable() != null);
        assertFalse(callback.isDone());
        assertEquals(ConnectionFailed.class, callback.getThrowable().getClass());
    }
}
