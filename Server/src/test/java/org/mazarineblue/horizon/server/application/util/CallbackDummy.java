package org.mazarineblue.horizon.server.application.util;

import org.mazarineblue.horizon.server.application.ports.*;

public class CallbackDummy implements Command.Callback {
    @Override
    public void done() {
    }

    @Override
    public void exception(Throwable e) {
    }
}
