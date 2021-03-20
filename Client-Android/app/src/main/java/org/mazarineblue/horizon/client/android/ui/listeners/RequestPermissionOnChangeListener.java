package org.mazarineblue.horizon.client.android.ui.listeners;

import android.content.*;
import androidx.preference.*;
import org.mazarineblue.horizon.client.android.ui.*;

public class RequestPermissionOnChangeListener implements Preference.OnPreferenceChangeListener {
    private final SettingsFragment settingsFragment;
    private final String permission;
    private final int requestCode;

    public RequestPermissionOnChangeListener(SettingsFragment settingsFragment, String permission, int requestCode) {
        this.settingsFragment = settingsFragment;
        this.permission = permission;
        this.requestCode = requestCode;
    }

    @Override
    public boolean onPreferenceChange(Preference preference, Object newValue) {
        settingsFragment.startActivityForResult(new Intent(permission), requestCode);
        return false;
    }
}
