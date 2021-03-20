package org.mazarineblue.horizon.server;

import org.mazarineblue.horizon.server.application.*;
import org.mazarineblue.horizon.server.application.ports.*;
import org.mazarineblue.horizon.server.connection.*;
import org.mazarineblue.horizon.server.connection.port.*;

import java.io.*;
import java.net.*;
import java.util.*;

class ConnectionProtocolRunnable implements SocketRunnable {
    private final ConnectionProtocol.Callback callback;
    private final PluginRegistry registry;
    private final UserInterface userInterface;
    private Command command;

    ConnectionProtocolRunnable(ConnectionProtocol.Callback callback, UserInterface userInterface, PluginRegistry registry) {
        this.callback = callback;
        this.registry = registry;
        this.userInterface = userInterface;
    }

    @Override
    public void initialize(Socket socket) {
        try {
            Connection connection = new ConnectionHandler(socket);
            command = new ConnectionProtocol(callback, api(connection), connection, userInterface);
        } catch (IOException e) {
            throw new UnsupportedOperationException(e);
        }
    }

    private Map<String, Command> api(Connection connection) {
        Map<String, Command> handles = new HashMap<>();
        handles.put("1.0 list plugin names", new ListPluginNames(callback, connection, registry));
        handles.put("1.0 monitor", new MonitorApp(callback, connection, registry, userInterface));
        return handles;
    }

    @Override
    public void run() {
        command.execute();
    }

    @Override
    public void exception(Throwable e) {
        callback.exception(e);
    }
}
