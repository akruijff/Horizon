package org.mazarineblue.horizon.library.swing;

import javax.swing.*;
import java.awt.*;

import static java.awt.GridBagConstraints.*;

// To swing library?
public interface ConstructorHelper {
    void addRow(int fill, JLabel label, JComponent... components);
    void addButton(JButton button);

    class WithLabel implements ConstructorHelper {
        private final Backend helper;
        private int row = 0;

        public WithLabel(JComponent root) {
            this.helper = new Backend(root);
        }

        @Override
        public void addRow(int fill, JLabel label, JComponent... components) {
            if (components.length > 0)
                label.setLabelFor(components[0]);
            helper.addLabel(row, label);
            for (JComponent comp : components)
                helper.addRemainder(row, comp, fill);
            ++row;
        }

        @Override
        public void addButton(JButton button) {
            helper.addButton(row, button);
        }
    }

    class WithoutLabel implements ConstructorHelper {
        private final Backend helper;
        private int row = 0;

        public WithoutLabel(JComponent root) {
            this.helper = new Backend(root);
        }

        @Override
        public void addRow(int fill, JLabel label, JComponent... components) {
            if (components.length > 0)
                label.setLabelFor(components[0]);
            for (JComponent comp : components)
                helper.addRemainder(row, comp, fill);
            ++row;
        }

        @Override
        public void addButton(JButton button) {
            helper.addButton(row, button);
        }
    }

    class Backend {
        private final JComponent root;
        private final GridBagConstraints c = new GridBagConstraints();
        private int buttonPosition = 0;

        public Backend(JComponent root) {
            this.root = root;
        }

        void addLabel(int row, JLabel label) {
            c.insets = new Insets(row == 0 ? 0 : 4, 4, 4, 4);
            int old = c.anchor;
            c.anchor = NORTHEAST;
            addComponent(0, row, 1, label);
            c.anchor = old;
        }

        void addRemainder(int row, JComponent comp, int fill) {
            c.insets = new Insets(row == 0 ? 0 : 4, 4, 4, 0);
            switch (fill) {
                case NONE -> setWeights(0, 0);
                case BOTH -> setWeights(1, 1);
                case HORIZONTAL -> setWeights(1, 0);
                case VERTICAL -> setWeights(0, 1);
            }
            addComponent(1, row, REMAINDER, comp, fill);
            setWeights(0, 0);
        }

        private void setWeights(int x, int y) {
            c.weightx = x;
            c.weighty = y;
        }

        void addButton(int row, JButton button) {
            double old = c.weightx;
            c.weightx = 1;
            addComponent(++buttonPosition, row, 1, button, HORIZONTAL);
            c.weightx = old;
        }

        void addComponent(int x, int y, int width, JComponent portLabel, int fill) {
            int old = c.fill;
            c.fill = fill;
            addComponent(x, y, width, portLabel);
            c.fill = old;
        }

        private void addComponent(int x, int y, int width, JComponent portLabel) {
            c.gridx = x;
            c.gridy = y;
            c.gridwidth = width;
            root.add(portLabel, c);
        }
    }
}
