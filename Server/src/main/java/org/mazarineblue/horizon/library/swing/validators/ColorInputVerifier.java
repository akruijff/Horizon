package org.mazarineblue.horizon.library.swing.validators;

import javax.swing.*;
import java.awt.*;

public abstract class ColorInputVerifier extends InputVerifier {
    private final Color err;
    private Color background;

    public ColorInputVerifier(Color err) {
        this.err = err;
    }

    @Override
    public final boolean verify(JComponent input) {
        JTextField text = (JTextField) input;
        if (background == null)
            background = text.getBackground();
        if (doVerify(input)) {
            text.setBackground(background);
            return true;
        } else {
            text.setBackground(err);
            return false;
        }
    }

    protected abstract boolean doVerify(JComponent input);
}
