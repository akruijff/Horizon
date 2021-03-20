package org.mazarineblue.horizon.client.windows.ui.main;

import java.util.*;

public class Container {
    public static String HOST = "host";
    public static String PORT = "port";
    public static String PLUGIN = "plugin";
    public static String TARGET = "target";
    public static String SHOW_ON_CANVAS = "show on canvas";

    private final Map<String, Object> map = new HashMap<>();
    private Object resultValue;

    public String getString(String key) {
        return (String) map.get(key);
    }

    public Container set(String key, Object value) {
        Container container = new Container();
        container.map.putAll(Container.this.map);
        container.map.put(key, value);
        return container;
    }

    public int getInt(String key) {
        return (Integer) map.get(key);
    }

    public boolean getBoolean(String key) {
        return (Boolean) map.get(key);
    }

    public void setResult(Object value) {
        this.resultValue = value;
    }

    public <T> T getResult(Class<T> type) {
        return type.cast(resultValue);
    }
}
