package org.mazarineblue.horizon.server.plugins;

import org.mazarineblue.horizon.library.screenshot.*;

public interface Filesystem {
    void init();
    void save(String name, Screenshot screenshot);
}
