package org.mazarineblue.horizon.library.swing;

import java.awt.*;
import java.awt.event.*;

public class ContentChanged {
    public static void addToComponent(Component component, ContentChanged.Listener l) {
        ContentChanged.Register r = new ContentChanged.Register(l);
        component.addFocusListener(r);
        component.addKeyListener(r);
    }

    public interface Listener {
        void contentChanged();
    }

    public static class Register implements FocusListener, KeyListener {
        private boolean changed = false;
        private final Listener listener;

        public Register(Listener l) {
            this.listener = l;
        }

        @Override
        public void keyTyped(KeyEvent e) {
            changed = true;
        }

        @Override
        public void focusLost(FocusEvent e) {
            if (changed)
                listener.contentChanged();
            changed = false;
        }

        @Override
        public void focusGained(FocusEvent e) {
        }

        @Override
        public void keyPressed(KeyEvent e) {
        }

        @Override
        public void keyReleased(KeyEvent e) {
        }
    }

    private ContentChanged() {
    }
}
