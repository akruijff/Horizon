package org.mazarineblue.horizon.server.application.util;

import org.mazarineblue.horizon.server.application.ports.*;

import java.time.*;

public class CommandSpy implements Command {
    private LocalDateTime execute;

    public boolean isExecute() {
        return execute != null;
    }

    public LocalDateTime time() {
        return execute;
    }

    @Override
    public void execute() {
        execute = LocalDateTime.now();
    }
}
