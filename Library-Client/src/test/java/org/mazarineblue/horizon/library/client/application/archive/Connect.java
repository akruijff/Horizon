package org.mazarineblue.horizon.library.client.application.archive;

import org.mazarineblue.horizon.library.client.application.exceptions.*;
import org.mazarineblue.horizon.library.client.application.ports.*;

public class Connect implements Command {
    private final Callback<?> callback;
    private final Connection connection;

    public Connect(Callback<?> callback, Connection connection) {
        this.callback = callback;
        this.connection = connection;
    }

    @Override
    public void execute() {
        try {
            connection.connect();
            callback.done(null);
        } catch (ConnectionFailed e) {
            callback.exception(e);
        }
    }
}
