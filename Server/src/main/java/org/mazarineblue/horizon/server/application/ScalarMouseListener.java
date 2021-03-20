package org.mazarineblue.horizon.server.application;

import org.mazarineblue.horizon.server.application.ports.*;

import java.awt.event.*;

public class ScalarMouseListener implements MouseListener {
    private final MouseListener adaptee;
    private final Scalar scalar;

    public ScalarMouseListener(MouseListener adaptee, Scalar scalar) {
        this.adaptee = adaptee;
        this.scalar = scalar;
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        adaptee.mouseClicked(scalar.scale(e));
    }

    @Override
    public void mousePressed(MouseEvent e) {
        adaptee.mousePressed(scalar.scale(e));
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        adaptee.mouseReleased(scalar.scale(e));
    }

    @Override
    public void mouseEntered(MouseEvent e) {
        adaptee.mouseEntered(scalar.scale(e));
    }

    @Override
    public void mouseExited(MouseEvent e) {
        adaptee.mouseExited(scalar.scale(e));
    }
}
