package org.mazarineblue.horizon.library.plugins;

import org.mazarineblue.horizon.library.instruction.*;
import org.mazarineblue.horizon.library.screenshot.*;

public interface Plugin {
    String name();
    String description();
    Instruction[] analyse(Screenshot screenshot);
    void init(Config config);
}
