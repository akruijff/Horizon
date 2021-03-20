package org.mazarineblue.horizon.server.application.util;

import org.mazarineblue.horizon.server.application.ports.*;

public class ServerThrowsExceptionStub implements Server {
    @Override
    public void start(int port) {
        throw new RuntimeException();
    }

    @Override
    public void stop() {
        throw new RuntimeException();
    }
}
