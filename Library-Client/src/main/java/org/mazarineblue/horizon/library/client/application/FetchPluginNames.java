package org.mazarineblue.horizon.library.client.application;

import org.mazarineblue.horizon.library.client.application.exceptions.*;
import org.mazarineblue.horizon.library.client.application.ports.*;

public class FetchPluginNames implements Command {
    private final Callback<String[]> callback;
    private final Connection connection;

    public FetchPluginNames(Callback<String[]> callback, Connection connection) {
        this.callback = callback;
        this.connection = connection;
    }

    @Override
    public void execute() {
        Thread thread = new Thread(this::doInBackground);
        thread.start();
    }

    private void doInBackground() {
        try {
            connection.connect();
            try {
                String[] plugins = connection.fetchPluginNames();
                connection.disconnect();
                callback.done(plugins);
            } catch (CommunicationFailed e) {
                connection.disconnect();
                throw e;
            }
        } catch (Exception e) {
            callback.exception(e);
        }
    }
}
