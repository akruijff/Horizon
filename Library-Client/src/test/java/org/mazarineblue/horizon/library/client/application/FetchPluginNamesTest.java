package org.mazarineblue.horizon.library.client.application;

import org.awaitility.*;
import org.junit.jupiter.api.*;
import org.mazarineblue.horizon.library.client.application.exceptions.*;
import org.mazarineblue.horizon.library.client.application.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mazarineblue.horizon.library.client.application.util.ConnectionX.*;

@DisplayName ("A FetchPluginNames command")
public class FetchPluginNamesTest {
    @Test
    @DisplayName ("aborts when a exception is thrown while connecting")
    public void execution_connection_failed() {
        CallbackSpy<String[]> callback = new CallbackSpy<>();
        ConnectionX connection = new ConnectionX(THROW_CONNECTION_FAILED);

        new FetchPluginNames(callback, connection).execute();

        Awaitility.await().until(() -> callback.getThrowable() != null);
        assertTrue(connection.isConnectedCalled());
        assertEquals(ConnectionFailed.class, callback.getThrowable().getClass());
        assertFalse(connection.isFetchPluginNamesCalled());
        assertFalse(connection.isDisconnectedCalled());
        assertNull(callback.getDone());
    }

    @Test
    @DisplayName ("the exception is passed to the callback when a exception is thrown while disconnecting")
    public void execution_disconnected_failed() {
        String[] args = new String[]{"foo", "bar"};
        CallbackSpy<String[]> callback = new CallbackSpy<>();
        ConnectionX connection = new ConnectionX(THROW_DISCONNECTED_FAILED, args);

        new FetchPluginNames(callback, connection).execute();

        Awaitility.await().until(() -> callback.getThrowable() != null);
        assertTrue(connection.isConnectedCalled());
        assertTrue(connection.isFetchPluginNamesCalled());
        assertTrue(connection.isDisconnectedCalled());
        assertEquals(DisconnectedFailed.class, callback.getThrowable().getClass());
        assertNull(callback.getDone());
    }

    @Test
    @DisplayName ("closes the connection when a exception is thrown while retrieving the plugin names")
    public void execution_writing_failed() {
        CallbackSpy<String[]> callback = new CallbackSpy<>();
        ConnectionX connection = new ConnectionX(THROW_FETCH_PLUGIN_NAMES_FAILED);

        new FetchPluginNames(callback, connection).execute();

        Awaitility.await().until(() -> callback.getThrowable() != null);
        assertTrue(connection.isConnectedCalled());
        assertTrue(connection.isFetchPluginNamesCalled());
        assertEquals(CommunicationFailed.class, callback.getThrowable().getClass());
        assertTrue(connection.isDisconnectedCalled());
    }

    @Test
    @DisplayName ("passes the plugin names to the specified callback")
    public void execution_normal() {
        String[] args = new String[]{"foo", "bar"};
        CallbackSpy<String[]> callback = new CallbackSpy<>();
        ConnectionX connection = new ConnectionX(args);

        new FetchPluginNames(callback, connection).execute();

        Awaitility.await().until(callback::isDone);
        assertEquals(args, callback.getDone());
    }
}
