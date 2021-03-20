package org.mazarineblue.horizon.server.application;

import org.junit.jupiter.api.*;
import org.mazarineblue.horizon.server.application.ports.*;
import org.mazarineblue.horizon.server.application.util.*;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName ("The ListPluginNames command")
public class ListPluginNamesTest {
    @Test
    @DisplayName ("returns a list of available plugins")
    public void listPlugins() {
        String[] pluginNames = {"first", "second"};
        CallbackSpy callback = new CallbackSpy();
        ConnectionSpy connection = new ConnectionSpy();
        PluginRegistry registry = new PluginRegistryStub(pluginNames);
        new ListPluginNames(callback, connection, registry).execute();

        assertArrayEquals(pluginNames, connection.getLines());
        assertTrue(callback.isDone());
        assertNull(callback.getException());
    }

    @Nested
    @DisplayName ("passes any exceptions to the callback")
    public class PassesExceptionsToCallback {
        @Test
        @DisplayName ("from the registry-")
        public void exceptionsByRegistry() {
            CallbackSpy callback = new CallbackSpy();
            PluginRegistry registry = new PluginRegistryThrowsExceptionStub();
            new ListPluginNames(callback, null, registry).execute();

            assertFalse(callback.isDone());
            assertEquals(RuntimeException.class, callback.getException().getClass());
        }

        @Test
        @DisplayName ("from the connection")
        public void exceptionsByConnection() {
            String[] pluginNames = {"first", "second"};
            CallbackSpy callback = new CallbackSpy();
            Connection connection = new ConnectionThrowsExceptionStub();
            PluginRegistry registry = new PluginRegistryStub(pluginNames);
            new ListPluginNames(callback, connection, registry).execute();

            assertFalse(callback.isDone());
            assertEquals(RuntimeException.class, callback.getException().getClass());
        }
    }
}
