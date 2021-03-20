package org.mazarineblue.horizon.client.android.ui.listeners;

import androidx.preference.*;
import org.mazarineblue.horizon.client.android.screenshots.captor.*;
import org.mazarineblue.horizon.client.android.ui.*;

public class RequestScreenshotPermissionOnChangeListener implements Preference.OnPreferenceChangeListener {
    private final SettingsFragment settingsFragment;

    public RequestScreenshotPermissionOnChangeListener(SettingsFragment settingsFragment) {
        this.settingsFragment = settingsFragment;
    }

    @Override
    public boolean onPreferenceChange(Preference preference, Object newValue) {
        if ((Boolean) newValue) {
            createScreenshotTaker();
            return false;
        } else {
            cleanup();
            return true;
        }
    }

    private void createScreenshotTaker() {
        settingsFragment.startActivityForResult(ScreenshotsCaptorBuilder.intent(settingsFragment.requireActivity()), SettingsFragment.SCREENSHOTS_PERMISSION);
    }

    private void cleanup() {
        ScreenshotsCaptorBuilder.clean();
    }
}
