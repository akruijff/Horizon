package org.mazarineblue.horizon.server.application.ports;

import java.awt.event.*;
import java.awt.image.*;

@SuppressWarnings ("EmptyMethod")
public interface Canvas {
    void addMouseListener(MouseListener l);
    void addMouseWheelListener(MouseWheelListener l);
    void draw(BufferedImage screenshot);
    Scalar scalar();
}
