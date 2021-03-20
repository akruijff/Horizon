package org.mazarineblue.horizon.library.client.application.util;

import org.mazarineblue.horizon.library.client.application.ports.*;
import org.mazarineblue.horizon.library.screenshot.*;

public class ScreenshotCaptorStub implements ScreenshotCaptor {
    private final Screenshot screenshot;

    public ScreenshotCaptorStub(Screenshot screenshot) {
        this.screenshot = screenshot;
    }

    @Override
    public void check() {
    }

    @Override
    public Screenshot takeScreenshot() {
        return screenshot;
    }
}
