package org.mazarineblue.horizon.client.android.ui.util;

import android.os.*;
import android.widget.*;
import org.mazarineblue.horizon.client.android.ui.*;
import org.mazarineblue.horizon.library.client.application.ports.*;

public class ToastConsole implements Console {
    @Override
    public void info(String line) {
        toast(line);
    }

    @Override
    public void error(String line) {
        toast("Exception " + line);
    }

    private static void toast(String text) {
        new Handler(Looper.getMainLooper())
                .post(() -> Toast.makeText(Config.context(), text, Toast.LENGTH_SHORT).show());
    }
}
