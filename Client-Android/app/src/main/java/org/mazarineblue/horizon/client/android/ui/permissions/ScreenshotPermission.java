package org.mazarineblue.horizon.client.android.ui.permissions;

import org.mazarineblue.horizon.client.android.screenshots.captor.*;

public class ScreenshotPermission implements Permission {
    @Override
    public boolean isGranted() {
        return ScreenshotsCaptorBuilder.captor != null;
    }
}
