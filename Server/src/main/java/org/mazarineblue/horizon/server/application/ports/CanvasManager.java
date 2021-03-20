package org.mazarineblue.horizon.server.application.ports;

public interface CanvasManager {
    Canvas setup(String clientName);
    void teardown(String clientName);
}
