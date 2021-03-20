package org.mazarineblue.horizon.server.application.util;

import org.mazarineblue.horizon.server.application.ports.*;

public class SleepCommand implements Command {
    private final long millis;

    public SleepCommand(long millis) {
        this.millis = millis;
    }

    @Override
    public void execute() {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            // Best effort
        }
    }
}
