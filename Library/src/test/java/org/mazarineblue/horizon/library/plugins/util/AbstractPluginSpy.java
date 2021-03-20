package org.mazarineblue.horizon.library.plugins.util;

import org.mazarineblue.horizon.library.instruction.*;
import org.mazarineblue.horizon.library.plugins.*;
import org.mazarineblue.horizon.library.screenshot.*;

public class AbstractPluginSpy extends AbstractPlugin {
    @Override
    public String name() {
        throw new UnsupportedOperationException();
    }

    @Override
    public Instruction[] analyse(Screenshot screenshot) {
        return new Instruction[0];
    }

    public Config config() {
        return config;
    }
}
