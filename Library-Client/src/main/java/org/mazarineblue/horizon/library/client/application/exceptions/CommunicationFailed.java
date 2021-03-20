package org.mazarineblue.horizon.library.client.application.exceptions;

public class CommunicationFailed extends Exception {
    public CommunicationFailed(Throwable cause) {
        super("Failed to get the plugin names.", cause);
    }
}
