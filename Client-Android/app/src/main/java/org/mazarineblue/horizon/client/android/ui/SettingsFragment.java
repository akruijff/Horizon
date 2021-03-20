package org.mazarineblue.horizon.client.android.ui;

import android.content.*;
import android.os.*;
import android.provider.*;
import androidx.appcompat.app.*;
import androidx.preference.*;
import org.mazarineblue.horizon.android.R;
import org.mazarineblue.horizon.client.android.screenshots.captor.*;
import org.mazarineblue.horizon.client.android.ui.listeners.*;
import org.mazarineblue.horizon.client.android.ui.util.*;
import org.mazarineblue.horizon.library.client.application.*;
import org.mazarineblue.horizon.library.client.application.ports.*;
import org.mazarineblue.horizon.library.client.connection.*;
import timber.log.*;

public class SettingsFragment extends PreferenceFragmentCompat {
    private static final int ACCESSIBILITY_PERMISSION = 100;
    private static final int OVERLAY_PERMISSION = 200;
    public static final int SCREENSHOTS_PERMISSION = 300;

    private final Handler handler = new Handler(Looper.getMainLooper());
    private AlertDialog.Builder builder;
    private Plugins plugins;
    private Preference go;

    interface Callback {
        void done(String[] value);
    }

    @Override
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        builder = new AlertDialog.Builder(getContext());
    }

    @Override
    @SuppressWarnings ("ConstantConditions") // If any preferences are null, then we need to fix the interface
    public void onCreatePreferences(Bundle savedInstanceState, String rootKey) {
        setPreferencesFromResource(R.xml.settings, rootKey);

        // <editor-fold defaultstate="collapsed" desc="setupTargetPlugin">
        ListPreference targetListPreference = findPreference(getString(R.string.target_plugin_key));
        MyListPreference targetPlugin = new MyListPreference(requireContext(), targetListPreference);
        plugins = () -> {
            targetPlugin.clear();
            fetchPlugins(targetPlugin::set);
            return true;
        };
        plugins.fetch();
        //</editor-fold>

        setupTargetAppListPreference();
        setupGoButton();

        setupServerHostTextPreference();
        setupServerPortTextPreference();

        setupAccessibilityPermissionSwitchPreference();
        setupOverlayPermissionSwitchPreference();
        setupScreenshotPermissionSwitchPreference();
    }

    private void fetchPlugins(Callback callback) {
        FetchPluginCallback extendedCallback = new FetchPluginCallback(callback);
        Connection connection = new ConnectionToServer(
                Config.getStringPreference(getString(R.string.server_key), "localhost"),
                Config.getIntegerPreference(getString(R.string.port_key), 4444));
        new FetchPluginNames(extendedCallback, connection).execute();
    }

    private class FetchPluginCallback implements Command.Callback<String[]> {
        private final Callback callback;

        public FetchPluginCallback(Callback callback) {
            this.callback = callback;
        }

        @Override
        public void done(String[] value) {
            callback.done(value);
        }

        @Override
        public void exception(Throwable e) {
            handler.post(() -> handleException(e));
        }

        private void handleException(Throwable e) {
            showException(e.getMessage());
            Timber.e(e);
        }

        private void showException(String message) {
            AlertDialog alert = builder.create();
            alert.setTitle("Error");
            alert.setMessage(message);
            alert.setButton(AlertDialog.BUTTON_NEUTRAL, "OK", (dialog, which) -> alert.dismiss());
            alert.show();
        }
    }

    private void setupTargetAppListPreference() {
        ListPreference targetAppPreference = findPreference(getString(R.string.target_app_key));
        MyListPreference targetApp = new MyListPreference(requireContext(), targetAppPreference);
        targetApp.setAppsMatching(info -> !MyListPreference.isSystemApplication(info));
    }

    //<editor-fold defaultstate="collapsed" desc="Listeners">
    private void setupGoButton() {
        go = findPreference(getString(R.string.target_go_key));
        go.setOnPreferenceClickListener(preference -> launchTargetApp());
        go.setEnabled(Config.getAccessibilityPermission().isGranted()
                && Config.getOverlayPermission().isGranted()
                && Config.getScreenshotPermission().isGranted());
    }

    private boolean launchTargetApp() {
        String target = Config.getStringPreference(getString(R.string.target_app_key), null);
        Intent intent = requireActivity().getPackageManager().getLaunchIntentForPackage(target);
        startActivity(intent);
        return true;
    }

    private interface Plugins {
        boolean fetch();
    }

    private void setupServerHostTextPreference() {
        EditTextPreference server = findPreference(getString(R.string.server_key));
        server.setOnPreferenceChangeListener((preference, newValue) -> plugins.fetch());
    }

    private void setupServerPortTextPreference() {
        EditTextPreference port = findPreference(getString(R.string.port_key));
        port.setOnPreferenceChangeListener(
                new MultiplePreferenceChangeListener(
                        new MultiplePreferenceChangeListener.ChangeWhenAllTrue(),
//                        Validation.integerValidation(getActivity(),
                        (preference, newValue) -> plugins.fetch()
                ));
    }

    private void setupAccessibilityPermissionSwitchPreference() {
        SwitchPreferenceCompat accessibility = findPreference(getString(R.string.accessibility_key));
        accessibility.setChecked(Config.getAccessibilityPermission().isGranted());
        accessibility.setOnPreferenceChangeListener(new RequestPermissionOnChangeListener(this,
                Settings.ACTION_ACCESSIBILITY_SETTINGS,
                ACCESSIBILITY_PERMISSION
        ));
    }

    private void setupOverlayPermissionSwitchPreference() {
        SwitchPreferenceCompat overlay = findPreference(getString(R.string.overlay_key));
        overlay.setChecked(Config.getOverlayPermission().isGranted());
        overlay.setOnPreferenceChangeListener(new RequestPermissionOnChangeListener(this,
                Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                OVERLAY_PERMISSION
        ));
    }

    private void setupScreenshotPermissionSwitchPreference() {
        SwitchPreferenceCompat screenshots = findPreference(getString(R.string.screenshots_key));
        screenshots.setChecked(Config.getScreenshotPermission().isGranted());
        RequestScreenshotPermissionOnChangeListener takeScreenshots = new RequestScreenshotPermissionOnChangeListener(this);
        screenshots.setOnPreferenceChangeListener(takeScreenshots);
    }
    //</editor-fold>

    @Override
    @SuppressWarnings ("ConstantConditions") // If any preferences are null, then we need to fix the interface
    public void onActivityResult(int requestCode, int resultCode, Intent intent) {
        switch (requestCode) {
            case ACCESSIBILITY_PERMISSION:
                SwitchPreferenceCompat accessibility = findPreference(getString(R.string.accessibility_key));
                accessibility.setChecked(Config.getAccessibilityPermission().isGranted());
                break;
            case OVERLAY_PERMISSION:
                SwitchPreferenceCompat overlay = findPreference(getString(R.string.overlay_key));
                overlay.setChecked(Config.getOverlayPermission().isGranted());
                break;
            case SCREENSHOTS_PERMISSION:
                // The screenshot permission depends on the captor being created
                ScreenshotsCaptorBuilder.createCaptor(requireActivity(), resultCode, intent);
                SwitchPreferenceCompat screenshots = findPreference(getString(R.string.screenshots_key));
                screenshots.setChecked(Config.getScreenshotPermission().isGranted());
                break;
        }
        // The screenshot permission depends on the captor being created
        go.setEnabled(Config.getAccessibilityPermission().isGranted()
                && Config.getOverlayPermission().isGranted()
                && Config.getScreenshotPermission().isGranted());
    }
}
