package org.mazarineblue.horizon.plugin.com.easybrain.nonogram;

import android.content.*;
import android.os.*;

public class MainService extends HorizonService {
    public MainService() {
        super(NonogramPlugin::new);
    }

    @Override
    public IBinder onBind(Intent intent) {
//        android.os.Debug.waitForDebugger();
        return super.onBind(intent);
    }
}
