package org.mazarineblue.horizon.server.application.util;

import org.mazarineblue.horizon.server.application.ports.*;

public class CommandThrowsExceptionStub implements Command {
    @Override
    public void execute() {
        throw new RuntimeException();
    }
}
