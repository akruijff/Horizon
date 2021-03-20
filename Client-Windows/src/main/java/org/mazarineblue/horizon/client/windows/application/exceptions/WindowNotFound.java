package org.mazarineblue.horizon.client.windows.application.exceptions;

public class WindowNotFound extends RuntimeException {
    public WindowNotFound(String title) {
        super("Window not found: " + title);
    }
}
