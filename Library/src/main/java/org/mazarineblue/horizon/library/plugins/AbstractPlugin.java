package org.mazarineblue.horizon.library.plugins;

public abstract class AbstractPlugin implements Plugin {
    protected Config config;

    public String description() {
        return "";
    }

    @Override
    public void init(Config config) {
        this.config = config;
    }
}
