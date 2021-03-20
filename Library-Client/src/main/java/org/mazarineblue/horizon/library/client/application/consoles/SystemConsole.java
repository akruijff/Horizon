package org.mazarineblue.horizon.library.client.application.consoles;

import org.mazarineblue.horizon.library.client.application.ports.*;

public class SystemConsole implements Console {
    @Override
    public void info(String line) {
        System.err.println("INFO: " + line);
    }

    @Override
    public void error(String line) {
        System.err.println("ERROR: " + line);
    }
}
