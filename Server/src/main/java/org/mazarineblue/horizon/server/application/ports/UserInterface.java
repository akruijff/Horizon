package org.mazarineblue.horizon.server.application.ports;

import java.time.*;

public interface UserInterface extends CanvasManager {
    void connected(String name, LocalDateTime creationTime);
    void disconnected(String name);
}
