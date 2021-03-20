package org.mazarineblue.horizon.library.client.connection;

import org.junit.jupiter.api.*;
import org.mazarineblue.horizon.library.client.application.exceptions.*;
import org.mazarineblue.horizon.library.client.application.ports.*;
import org.mazarineblue.horizon.library.client.application.util.*;
import org.mazarineblue.horizon.library.client.connection.util.*;

import static org.awaitility.Awaitility.*;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class ConnectionTest {
    @Test
    public void An_exception_is_thrown_when_there_is_no_server() throws Exception {
        Assertions.assertThrows(ConnectionFailed.class, () -> {
            new ConnectionToServer("localhost", 4444).connect();
        });
    }

    @Test
    public void An_connection_can_be_disconnected_even_when_there_is_no_connection_established() throws Exception {
        new ConnectionToServer("localhost", 4444).disconnected();
    }

    @Test
    public void The_request_for_the_plugin_names_results_in_the_names_returned() throws Exception {
        CallbackSpy<String> callback = new CallbackSpy<>();
        try (Server<String> server = new Server<>(callback, 4444)) {
            server.doTask(stream -> {
                String line = stream.readLine();
                stream.writeLines(new String[]{"first line", "second line"});
                return line;
            });

            Connection connection = new ConnectionToServer("localhost", 4444);
            connection.connect();
            String[] actual = connection.fetchPluginNames();
            connection.disconnected();

            await().until(callback::isDone);
            assertEquals("1.0 list plugin names", callback.getDone());
            assertArrayEquals(new String[]{"first line", "second line"}, actual);
        }
    }

    @Test
    public void The_server_received_the_startMonitor_command_when_it_is_called() throws Exception {
        CallbackSpy<String> callback = new CallbackSpy<>();
        try (Server<String> server = new Server<>(callback, 4444)) {
            server.doTask(TestStreamService::readLine);

            Connection connection = new ConnectionToServer("localhost", 4444);
            connection.connect();
            connection.startMonitor();
            connection.disconnected();

            await().until(callback::isDone);
            assertEquals("1.0 monitor", callback.getDone());
        }
    }

    @Test
    public void The_server_received_the_plugin_when_the_plugin_is_set_by_the_client() throws Exception {
        CallbackSpy<String> callback = new CallbackSpy<>();
        try (Server<String> server = new Server<>(callback, 4444)) {
            server.doTask(TestStreamService::readLine);

            Connection connection = new ConnectionToServer("localhost", 4444);
            connection.connect();
            connection.setSettings(new PluginSettings().setPlugin("plugin"));
            connection.disconnected();

            await().until(callback::isDone);
            assertEquals("plugin", callback.getDone());
        }
    }

    @Test
    public void A_screenshot_send_results_in_instructions_received() throws Exception {
        CallbackSpy<byte[]> callback = new CallbackSpy<>();
        try (Server<byte[]> server = new Server<>(callback, 4444)) {
            server.doTask(stream -> {
                byte[] arr = stream.readBytes();
                stream.writeLines(new String[]{"first line", "second line"});
                return arr;
            });

            Connection connection = new ConnectionToServer("localhost", 4444);
            connection.connect();
            String[] actual = connection.analyseScreenshot(new byte[]{1, 2, 3, 4});
            connection.disconnected();

            await().until(callback::isDone);
            assertArrayEquals(new byte[]{1, 2, 3, 4}, callback.getDone());
            assertArrayEquals(new String[]{"first line", "second line"}, actual);
        }
    }
}
