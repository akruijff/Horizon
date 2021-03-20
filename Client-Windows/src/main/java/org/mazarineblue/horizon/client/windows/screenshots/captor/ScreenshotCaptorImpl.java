package org.mazarineblue.horizon.client.windows.screenshots.captor;

import org.mazarineblue.horizon.library.client.application.exceptions.*;
import org.mazarineblue.horizon.library.client.application.ports.*;
import org.mazarineblue.horizon.library.screenshot.*;
import org.mazarineblue.horizon.library.server.*;

import java.awt.image.*;

public class ScreenshotCaptorImpl implements ScreenshotCaptor {
    public ScreenshotCaptorImpl(String window) {
        this.window = window;
    }

    private final String window;

    @Override
    public Screenshot takeScreenshot() throws CaptureScreenshotFailed {
        try {
            BufferedImage image = Window.get(window).captureScreenshot();
            return Screenshot.create(new BufferedImageScreenshotSource(image));
        } catch(Exception e) {
            throw new CaptureScreenshotFailed(e);
        }
    }
}
