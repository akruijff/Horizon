package org.mazarineblue.horizon.library.client.application.exceptions;

public class DisconnectedFailed extends Exception {
    public DisconnectedFailed(Throwable cause) {
        super("Failed to get the plugin names.", cause);
    }
}
