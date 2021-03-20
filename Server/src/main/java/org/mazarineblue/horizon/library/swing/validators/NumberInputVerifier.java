package org.mazarineblue.horizon.library.swing.validators;

import javax.swing.*;
import java.awt.*;

public class NumberInputVerifier extends ColorInputVerifier {
    public NumberInputVerifier(Color err) {
        super(err);
    }

    @Override
    protected boolean doVerify(JComponent input) {
        try {
            JTextField text = (JTextField) input;
            Integer.parseInt(text.getText());
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
