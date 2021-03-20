package org.mazarineblue.horizon.library.client.connection;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.*;
import org.junit.jupiter.params.provider.*;
import org.mazarineblue.horizon.library.client.application.*;
import org.mazarineblue.horizon.library.client.application.exceptions.*;
import org.mazarineblue.horizon.library.client.application.ports.*;
import org.mazarineblue.horizon.library.client.application.util.*;
import org.mazarineblue.horizon.library.client.connection.exceptions.*;
import org.mazarineblue.horizon.library.client.connection.util.*;

import static org.awaitility.Awaitility.*;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName ("A connection")
public class ConnectionToServerTest {
    @Test
    @DisplayName ("throws an exception when there is no server")
    public void connect_noHostname() {
        Assertions.assertThrows(HostnameRequired.class, () -> {
            Connection connection = new ConnectionToServer(null, 4444);
            connection.connect();
        });
    }

    @Test
    @DisplayName ("throws an exception when there is no server")
    public void connect_noServer() {
        Assertions.assertThrows(ConnectionFailed.class, () -> {
            Connection connection = new ConnectionToServer("localhost", 4444);
            connection.connect();
        });
    }

    @Test
    public void disconnect_exception() {
        Assertions.assertThrows(DisconnectedFailed.class, () -> {
            ConnectionToServer connection = new ConnectionToServer(new ExceptionThrowingStreamService());
            connection.disconnect();
        });
    }

    @Test
    @DisplayName ("can disconnect even when there is in no connection established")
    public void disconnect() throws Exception {
        Connection connection = new ConnectionToServer("localhost", 4444);
        connection.disconnect();
    }

    @Test
    public void fetchPluginNames_exception() {
        Assertions.assertThrows(CommunicationFailed.class, () -> {
            ConnectionToServer connection = new ConnectionToServer(new ExceptionThrowingStreamService());
            connection.fetchPluginNames();
        });
    }

    @Test
    @DisplayName ("returns the plugin names")
    public void fetchPluginNames() throws Exception {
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
            connection.disconnect();

            await().until(callback::isDone);
            assertEquals("1.0 list plugin names", callback.getDone());
            assertArrayEquals(new String[]{"first line", "second line"}, actual);
        }
    }

    @Test
    public void startMonitor_exception() {
        Assertions.assertThrows(CommunicationFailed.class, () -> {
            ConnectionToServer connection = new ConnectionToServer(new ExceptionThrowingStreamService());
            connection.monitor();
        });
    }

    @Test
    @DisplayName ("sends the start monitor instruction")
    public void startMonitor() throws Exception {
        CallbackSpy<String> callback = new CallbackSpy<>();
        try (Server<String> server = new Server<>(callback, 4444)) {
            server.doTask(TestStreamService::readLine);

            Connection connection = new ConnectionToServer("localhost", 4444);
            connection.connect();
            connection.monitor();
            connection.disconnect();

            await().until(callback::isDone);
            assertEquals("1.0 monitor", callback.getDone());
        }
    }

    @Test
    public void settings_exception() {
        Assertions.assertThrows(CommunicationFailed.class, () -> {
            ConnectionToServer connection = new ConnectionToServer(new ExceptionThrowingStreamService());
            connection.settings(new PluginSettings());
        });
    }

    @ParameterizedTest
    @DisplayName("sends the settings")
    @CsvSource (value = {
            "false, Hide from canvas",
            "true, Show on canvas"})
    public void settings(boolean showOnCanvas, String showOnCanvasValue) throws Exception {
        CallbackSpy<String[]> callback = new CallbackSpy<>();
        try (Server<String[]> server = new Server<>(callback, 4444)) {
            server.doTask(stream -> {
                String[] arr = new String[2];
                for (int i = 0, n = arr.length; i < n; ++i)
                    arr[i] = stream.readLine();
                return arr;
            });

            Connection connection = new ConnectionToServer("localhost", 4444);
            connection.connect();
            connection.settings(new PluginSettings()
                    .setPlugin("plugin")
                    .setShowOnCanvas(showOnCanvas));
            connection.disconnect();

            await().until(callback::isDone);
            String[] arr = callback.getDone();
            assertEquals("plugin", arr[0]);
            assertEquals(showOnCanvasValue, arr[1]);
        }
    }

    @Test
    public void analyseScreenshot_exception() {
        Assertions.assertThrows(CommunicationFailed.class, () -> {
            ConnectionToServer connection = new ConnectionToServer(new ExceptionThrowingStreamService());
            connection.analyseScreenshot(new int[0]);
        });
    }

    @Test
    @DisplayName ("returns instructions based on the screenshot")
    public void analyseScreenshot() throws Exception {
        CallbackSpy<byte[]> callback = new CallbackSpy<>();
        try (Server<byte[]> server = new Server<>(callback, 4444)) {
            server.doTask(stream -> {
                byte[] arr = stream.readBytes();
                stream.writeLines(new String[]{"first line", "second line"});
                return arr;
            });

            Connection connection = new ConnectionToServer("localhost", 4444);
            connection.connect();
            String[] actual = connection.analyseScreenshot(new int[]{1, 2, 3, 4});
            connection.disconnect();

            await().until(callback::isDone);
            assertArrayEquals(new byte[]{1, 2, 3, 4}, callback.getDone());
            assertArrayEquals(new String[]{"first line", "second line"}, actual);
        }
    }
}
