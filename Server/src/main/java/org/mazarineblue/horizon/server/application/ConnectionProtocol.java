package org.mazarineblue.horizon.server.application;

import org.mazarineblue.horizon.server.application.exceptions.*;
import org.mazarineblue.horizon.server.application.ports.*;
import org.mazarineblue.horizon.server.application.util.*;

import java.io.*;
import java.time.*;
import java.util.*;

public class ConnectionProtocol implements Command {
    private final Callback callback;
    private final Map<String, Command> api;
    private final Connection connection;
    private final UserInterface userInterface;

    public ConnectionProtocol(Callback callback, Map<String, Command> api, Connection connection, UserInterface ui) {
        this.callback = callback;
        this.api = api;
        this.connection = connection;
        this.userInterface = ui;
    }

    @Override
    public void execute() {
        try {
            addConnection();
            handleRequest();
            callback.done();
        } catch (Exception e) {
            callback.exception(e);
        } finally {
            removeConnection();
        }
    }

    private void addConnection() {
        String name = connection.clientName();
        LocalDateTime creationTime = connection.creationTime();
        userInterface.connected(name, creationTime);
    }

    private void handleRequest() throws IOException {
        String request = receiveRequest();
        Command command = api.get(request);
        if (command != null)
            command.execute();
        else
            callback.exception(new CommandNotFoundException(request));
    }

    private String receiveRequest() throws IOException {
        return new Receive(connection).line();
    }

    private void removeConnection() {
        String name = connection.clientName();
        userInterface.disconnected(name);
    }
}
