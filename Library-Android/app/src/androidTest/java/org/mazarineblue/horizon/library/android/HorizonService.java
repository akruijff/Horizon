package org.mazarineblue.horizon.library.android;

import android.app.*;
import android.content.*;
import android.os.*;
import org.mazarineblue.horizon.library.plugins.*;

import java.util.function.*;

public class HorizonService extends Service {
    private final Supplier<Plugin> supplier;

    public HorizonService(Supplier<Plugin> supplier) {
        this.supplier = supplier;
    }

    @Override
    public IBinder onBind(Intent intent) {
        Plugin plugin = supplier.get();
        plugin.init(new AndroidConfig(this));
        Messenger messenger = new Messenger(new IncomingHandler(plugin));
        return messenger.getBinder();
    }
}
