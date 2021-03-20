package org.mazarineblue.horizon.server.connection.port;

import java.net.*;

public interface SocketRunnable extends Runnable {
    void initialize(Socket socket);
    void exception(Throwable e);
}
