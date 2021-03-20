package org.mazarineblue.horizon.server.application.util;

import org.mazarineblue.horizon.server.application.ports.*;

public class ServerSpy implements Server {
    private int port;
    private boolean start;
    private boolean stop;

    public int getPort() {
        return port;
    }

    public boolean isStart() {
        return start;
    }

    public boolean isStop() {
        return stop;
    }

    @Override
    public void start(int port) {
        this.start = true;
        this.port = port;
    }

    @Override
    public void stop() {
        this.stop = true;
    }
}
