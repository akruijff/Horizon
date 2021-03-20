package org.mazarineblue.horizon.server.application.util;

import org.mazarineblue.horizon.library.instruction.*;
import org.mazarineblue.horizon.library.plugins.*;
import org.mazarineblue.horizon.library.screenshot.*;

public class PluginFake extends AbstractPlugin {
    private final Instruction[][] instructions;
    private int index;

    public PluginFake(Instruction[]... instructions) {
        this.instructions = instructions;
    }

    @Override
    public String name() {
        throw new UnsupportedOperationException();
    }

    @Override
    public Instruction[] analyse(Screenshot screenshot) {
        return index >= instructions.length ? null : instructions[index++];
    }
}
