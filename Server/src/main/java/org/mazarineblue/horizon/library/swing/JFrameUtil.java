package org.mazarineblue.horizon.library.swing;

import javax.swing.*;

public class JFrameUtil {
    public static void show(JFrame frame, int frameOperation) {
        frame.setDefaultCloseOperation(frameOperation);
        frame.pack();
        frame.setVisible(true);
    }
}
