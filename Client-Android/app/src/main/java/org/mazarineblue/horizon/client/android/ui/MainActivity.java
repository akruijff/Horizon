package org.mazarineblue.horizon.client.android.ui;

import android.os.*;
import androidx.appcompat.app.*;
import androidx.preference.*;
import org.mazarineblue.horizon.android.R;

import static java.util.Objects.*;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.settings_activity);
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.settings, new SettingsFragment())
                .commit();

        Config.setContext(this);
        Config.setSettings(PreferenceManager.getDefaultSharedPreferences(this));
        Config.setupPermissions(this, MainService.class);

        requireNonNull(getSupportActionBar()).setDisplayHomeAsUpEnabled(true);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (isFinishing())
            Config.destroy();
    }
}