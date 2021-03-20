package org.mazarineblue.horizon.library.client.application.exceptions;

public class CaptureScreenshotFailed extends Exception {
    public CaptureScreenshotFailed(Throwable cause) {
        super("Failed to capture a screenshot", cause);
    }
}
