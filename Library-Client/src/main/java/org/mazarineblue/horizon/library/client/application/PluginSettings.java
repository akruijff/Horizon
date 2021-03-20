package org.mazarineblue.horizon.library.client.application;

import org.mazarineblue.horizon.library.client.application.exceptions.*;

public class PluginSettings {
    private final String plugin;
    private final boolean showOnCanvas;

    private PluginSettings(String plugin, boolean showOnCanvas) {
        this.plugin = plugin;
        this.showOnCanvas = showOnCanvas;
    }

    public PluginSettings() {
        this.plugin = null;
        showOnCanvas = false;
    }

    public void check() {
        if (plugin == null)
            throw new PluginRequired();
    }

    public PluginSettings setPlugin(String plugin) {
        return new PluginSettings(plugin, showOnCanvas);
    }

    public String getPlugin() {
        return plugin;
    }

    public PluginSettings setShowOnCanvas(boolean showOnCanvas) {
        return new PluginSettings(plugin, showOnCanvas);
    }

    public boolean isShowOnCanvas() {
        return showOnCanvas;
    }
}
