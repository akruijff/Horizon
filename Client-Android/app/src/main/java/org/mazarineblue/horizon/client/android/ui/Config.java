package org.mazarineblue.horizon.client.android.ui;

import android.app.*;
import android.content.*;
import org.mazarineblue.horizon.client.android.ui.permissions.*;

public class Config {
    private static Context context;
    private static SharedPreferences settings;
    private static Permission accessibilityPermission;
    private static Permission overlayPermission;
    private static Permission screenshotPermission;

    public static void setContext(Context c) {
        context = c;
    }

    public static void setSettings(SharedPreferences preference) {
        settings = preference;
    }

    public static void setupPermissions(Activity activity, Class<?> type) {
        accessibilityPermission = new AccessibilityPermission(activity, type);
        overlayPermission = new OverlayPermission(activity);
        screenshotPermission = new ScreenshotPermission();
    }

    public static void destroy() {
        context = null;
        settings = null;
        accessibilityPermission = null;
        overlayPermission = null;
        screenshotPermission = null;
    }

    public static Context context() {
        return context;
    }

    public static String getStringPreference(String key, String defaultValue) {
        return settings.getString(key, defaultValue);
    }

    public static boolean getBooleanPreference(String key, boolean defaultValue) {
        return settings.getBoolean(key, defaultValue);
    }

    public static int getIntegerPreference(String key, int defaultValue) {
        return Integer.parseInt(settings.getString(key, Integer.toString(defaultValue)));
    }

    public static Permission getAccessibilityPermission() {
        return accessibilityPermission;
    }

    public static Permission getOverlayPermission() {
        return overlayPermission;
    }

    public static Permission getScreenshotPermission() {
        return screenshotPermission;
    }
}