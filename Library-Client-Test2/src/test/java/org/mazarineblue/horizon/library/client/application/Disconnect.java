package org.mazarineblue.horizon.library.client.application;

import org.mazarineblue.horizon.library.client.application.exceptions.*;
import org.mazarineblue.horizon.library.client.application.ports.*;

public class Disconnect implements Command {
    private final Callback<?> callback;
    private final Connection connection;

    public Disconnect(Callback<?> callback, Connection connection) {
        this.callback = callback;
        this.connection = connection;
    }

    @Override
    public void execute() {
        try {
            connection.disconnected();
            callback.done(null);
        } catch (DisconnectedFailed e) {
            callback.exception(e);
        }
    }
}
