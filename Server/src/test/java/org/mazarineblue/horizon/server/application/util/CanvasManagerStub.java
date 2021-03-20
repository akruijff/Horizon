package org.mazarineblue.horizon.server.application.util;

import org.mazarineblue.horizon.server.application.ports.*;

public class CanvasManagerStub implements CanvasManager {
    private final Canvas canvas;

    public CanvasManagerStub(Canvas canvas) {
        this.canvas = canvas;
    }

    @Override
    public Canvas setup(String clientName) {
        return canvas;
    }

    @Override
    public void teardown(String clientName) {
    }
}
