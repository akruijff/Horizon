package org.mazarineblue.horizon.client.android.ui.permissions;

import android.content.*;
import android.os.*;
import android.provider.*;

public class OverlayPermission implements Permission {
    private final Context context;

    public OverlayPermission(Context context) {
        this.context = context;
    }

    @Override
    public boolean isGranted() {
        return !isMarshmallowOrHigher() || Settings.canDrawOverlays(context);
    }

    private static boolean isMarshmallowOrHigher() {
        return Build.VERSION.SDK_INT >= Build.VERSION_CODES.M;
    }
}
