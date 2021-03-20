package org.mazarineblue.horizon.library.android;

import android.content.*;
import android.content.res.*;
import org.mazarineblue.horizon.library.plugins.*;
import org.mazarineblue.horizon.library.screenshot.*;

import static android.graphics.BitmapFactory.*;

class AndroidConfig implements Config {
    private Context context;

    AndroidConfig(Context context) {
        this.context = context;
    }

    @Override
    public Screenshot screenshot(String name) {
        return Screenshot.create(fromSource(context, name));
    }

    private Screenshot.Source fromSource(Context context, String name) {
        return fromSource(context.getResources(), Integer.parseInt(name));
    }

    private static Screenshot.Source fromSource(Resources resources, int id) {
        return new BitmapScreenshotSource(decodeResource(resources, id));
    }
}
