package org.mazarineblue.horizon.library.client.application.ports;

import org.mazarineblue.horizon.library.client.application.exceptions.*;
import org.mazarineblue.horizon.library.screenshot.*;

public interface ScreenshotCaptor {
    void check();

    Screenshot takeScreenshot() throws CaptureScreenshotFailed;

//    int density();
}
