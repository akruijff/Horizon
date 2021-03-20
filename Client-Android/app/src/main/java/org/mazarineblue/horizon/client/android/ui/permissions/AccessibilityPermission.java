package org.mazarineblue.horizon.client.android.ui.permissions;

import android.app.*;
import android.content.*;
import android.provider.*;
import timber.log.*;

public class AccessibilityPermission implements Permission {
    private final Activity activity;
    private final Class<?> type;

    public AccessibilityPermission(Activity activity, Class<?> type) {
        this.activity = activity;
        this.type = type;
    }

    @Override
    public boolean isGranted() {
        return isGranted(activity, type);
    }

    public static boolean isGranted(Activity activity, Class<?> type) {
        if (!isAccessibilityEnabled(activity))
            return false;
        return isGranted(activity.getContentResolver(), activity.getPackageName(), type.getCanonicalName());
    }

    private static boolean isGranted(ContentResolver contentResolver, String packageName, String name) {
        String settings = Settings.Secure.getString(contentResolver, Settings.Secure.ENABLED_ACCESSIBILITY_SERVICES);
        if (settings == null)
            return false;
        String target = packageName + "/" + name;
        return settingsContainTarget(settings, target);
    }

    private static boolean isAccessibilityEnabled(Activity activity) {
        try {
            return Settings.Secure.getInt(activity.getContentResolver(), Settings.Secure.ACCESSIBILITY_ENABLED) == 1;
        } catch (Settings.SettingNotFoundException e) {
            Timber.d("Error finding setting, default accessibility to not found: %s", e.getMessage());
            return false;
        }
    }

    private static boolean settingsContainTarget(String settings, String target) {
        return listContainsTarget(settings.split(":"), target);
    }

    private static boolean listContainsTarget(String[] list, String target) {
        for (String str : list)
            if (str.equalsIgnoreCase(target))
                return true;
        return false;
    }
}
