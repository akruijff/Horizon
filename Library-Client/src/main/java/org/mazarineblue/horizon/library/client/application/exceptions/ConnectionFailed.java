package org.mazarineblue.horizon.library.client.application.exceptions;

public class ConnectionFailed extends Exception {
    public ConnectionFailed(Throwable cause) {
        super("Could not connect to server.", cause);
    }
}
