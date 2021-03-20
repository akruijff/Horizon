package org.mazarineblue.horizon.server.plugins;

import org.mazarineblue.horizon.library.screenshot.*;

import java.util.*;

public class MemoryFilesystem implements Filesystem {
    private Map<String, Screenshot> files = new HashMap<>();

    @Override
    public void init() {
    }

    @Override
    public void save(String name, Screenshot screenshot) {
        files.put(name, screenshot);
    }

    public List<String> list() {
        return new ArrayList<>(files.keySet());
    }

    public Screenshot get(String name) {
        return files.get(name);
    }
}
