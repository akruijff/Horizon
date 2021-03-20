package org.mazarineblue.horizon.server.application.util;

import org.mazarineblue.horizon.library.instruction.*;
import org.mazarineblue.horizon.library.plugins.*;
import org.mazarineblue.horizon.library.screenshot.*;

public class PluginThrowsExceptionStub extends AbstractPlugin {
    @Override
    public String name() {
        throw new RuntimeException();
    }

    @Override
    public Instruction[] analyse(Screenshot screenshot) {
        throw new RuntimeException();
    }
}
