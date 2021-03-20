package org.mazarineblue.horizon.server.application.ports;

import java.io.*;

public interface Server {
    void start(int port) throws IOException;
    void stop() throws IOException;
}
