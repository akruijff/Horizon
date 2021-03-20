package org.mazarineblue.horizon.server.application;

import org.mazarineblue.horizon.server.application.ports.*;

public class StartServer implements Command {
    private final Callback callback;
    private final Server server;
    private final int port;

    public StartServer(Callback callback, Server server, int port) {
        this.callback = callback;
        this.server = server;
        this.port = port;
    }

    public void execute() {
        try {
            server.start(port);
            callback.done();
        } catch (Exception e) {
            callback.exception(e);
        }
    }
}
