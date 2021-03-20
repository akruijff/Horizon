package org.mazarineblue.horizon.server.application;

import org.mazarineblue.horizon.server.application.ports.*;

public class StopServer implements Command {
    private final Callback callback;
    private final Server server;

    public StopServer(Callback callback, Server server) {
        this.callback = callback;
        this.server = server;
    }

    @Override
    public void execute() {
        try {
            server.stop();
            callback.done();
        } catch (Exception e) {
            callback.exception(e);
        }
    }
}
