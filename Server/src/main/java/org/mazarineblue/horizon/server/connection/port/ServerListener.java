package org.mazarineblue.horizon.server.connection.port;

import java.net.*;

public interface ServerListener {
    void clientConnected(Socket socket);
    void exception(Throwable e);
}
