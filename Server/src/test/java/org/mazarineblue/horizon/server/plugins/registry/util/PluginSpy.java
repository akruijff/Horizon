package org.mazarineblue.horizon.server.plugins.registry.util;

import com.google.auto.service.*;
import org.mazarineblue.horizon.library.instruction.*;
import org.mazarineblue.horizon.library.plugins.*;
import org.mazarineblue.horizon.library.screenshot.*;

@AutoService (Plugin.class)
public class PluginSpy extends AbstractPlugin {
    public static final String NAME = "my provider";
    public static final String NON_EXISTING_NAME = "no provider";
    private static int callCount;

    public static void clean() {
        callCount = 0;
    }

    public static int callCount() {
        return callCount;
    }

    @Override
    public String name() {
        return NAME;
    }

    @Override
    public Instruction[] analyse(Screenshot screenshot) {
        ++callCount;
        return new Instruction[0];
    }
}
