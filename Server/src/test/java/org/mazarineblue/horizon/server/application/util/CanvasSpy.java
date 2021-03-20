package org.mazarineblue.horizon.server.application.util;

import org.mazarineblue.horizon.server.application.ports.*;

import java.awt.event.*;
import java.awt.image.*;

public class CanvasSpy implements Canvas {
    private int addMouseListener;
    private int addMouseWheelListener;
    private int draw;
    private int scalar;

    @Override
    public void addMouseListener(MouseListener l) {
        ++addMouseListener;
    }

    @Override
    public void addMouseWheelListener(MouseWheelListener l) {
        ++addMouseWheelListener;
    }

    @Override
    public void draw(BufferedImage screenshot) {
        ++draw;
    }

    @Override
    public Scalar scalar() {
        ++scalar;
        return e -> e;
    }

    public int addMouseListenerCalledCount() {
        return addMouseListener;
    }

    public int addMouseWheelListenerCalledCount() {
        return addMouseWheelListener;
    }

    public int drawCalledCount() {
        return draw;
    }

    public int scalarCalledCount() {
        return scalar;
    }
}
