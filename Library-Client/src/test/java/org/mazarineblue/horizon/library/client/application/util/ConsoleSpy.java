package org.mazarineblue.horizon.library.client.application.util;

import org.mazarineblue.horizon.library.client.application.ports.*;

import java.util.*;

public class ConsoleSpy implements Console {
    private List<String> info = new ArrayList<>();
    private List<String> errors = new ArrayList<>();

    @Override
    public void info(String line) {
        this.info.add(line);
    }

    @Override
    public void error(String line) {
        this.errors.add(line);
    }

    public List<String> info() {
        return info;
    }

    public List<String> errors() {
        return errors;
    }
}
