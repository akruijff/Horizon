package org.mazarineblue.horizon.server.application.util;

import org.mazarineblue.horizon.server.application.ports.*;

public class CompoundCommand implements Command {
    private final Command[] commands;
    public CompoundCommand(Command... commands) {
        this.commands = commands;
    }

    @Override
    public void execute() {
        for (Command c : commands)
            c.execute();
    }
}
