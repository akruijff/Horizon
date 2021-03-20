package org.mazarineblue.horizon.server.application.exceptions;

public class CommandNotFoundException extends Throwable {
    public CommandNotFoundException(String command) {
        super("Command not found: " + command);
    }
}
