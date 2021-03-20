package org.mazarineblue.horizon.server.ui.main;

import org.mazarineblue.horizon.server.application.ports.Canvas;
import org.mazarineblue.horizon.server.application.ports.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.*;

public class CanvasPanel extends JPanel implements Canvas {
    private final MyScalar scalar = new MyScalar();
    private BufferedImage current;

    @Override
    public void draw(BufferedImage screenshot) {
        current = screenshot;
        repaint();
    }

    @Override
    public Scalar scalar() {
        return scalar;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (current == null)
            return;
        synchronized (scalar) {
            scalar.old = new MyDimension(current.getWidth(), current.getHeight());
            scalar.scaled = getWidth() * scalar.old.height < getHeight() * scalar.old.width
                    ? new MyDimension(getWidth(), getWidth() * scalar.old.height / scalar.old.width)
                    : new MyDimension(getHeight() * scalar.old.width / scalar.old.height, getHeight());
        }
        Image scaled = scalar.scale(current);
        g.drawImage(scaled, 0, 0, this);
    }

    private static class MyScalar implements Scalar {
        private MyDimension old;
        private MyDimension scaled;

        @Override
        public synchronized MouseEvent scale(MouseEvent e) {
            return new MouseEvent(
                    (Component) e.getSource(),
                    e.getID(),
                    e.getWhen(),
                    e.getModifiersEx(),
                    Math.round(e.getX() * old.width / (float) scaled.width),
                    Math.round(e.getY() * old.height / (float) scaled.height),
                    e.getClickCount(),
                    e.isPopupTrigger(),
                    e.getButton());
        }

        private Image scale(BufferedImage current) {
            return current.getScaledInstance(scaled.width, scaled.height, Image.SCALE_SMOOTH);
        }
    }

    public static class MyDimension {
        private final int width;
        private final int height;

        public MyDimension(int width, int height) {
            this.width = width;
            this.height = height;
        }
    }
}
