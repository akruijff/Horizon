package org.mazarineblue.horizon.server.application;

import org.mazarineblue.horizon.server.application.ports.*;

import java.awt.event.*;
import java.awt.image.*;

public class CanvasDummy implements Canvas {
    @Override
    public void addMouseListener(MouseListener l) {
    }

    @Override
    public void addMouseWheelListener(MouseWheelListener l) {
    }

    @Override
    public void draw(BufferedImage screenshot) {
    }

    @Override
    public Scalar scalar() {
        return e -> e;
    }
}
