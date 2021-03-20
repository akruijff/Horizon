package org.mazarineblue.horizon.library.client.application.ports;

import org.mazarineblue.horizon.library.client.application.*;
import org.mazarineblue.horizon.library.client.application.exceptions.*;

public interface Connection {
    void check();
    void connect() throws ConnectionFailed;
    void disconnect() throws DisconnectedFailed;
    String[] fetchPluginNames() throws CommunicationFailed;
    void monitor() throws CommunicationFailed;

    void settings(PluginSettings settings) throws CommunicationFailed;

    String[] analyseScreenshot(int[] pixels) throws CommunicationFailed;
}
