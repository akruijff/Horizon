package org.mazarineblue.horizon.library.client.connection.exceptions;

public class HostnameRequired extends RuntimeException {
    public HostnameRequired() {
        super("A hostname is required");
    }
}
