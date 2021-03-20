package org.mazarineblue.horizon.plugin.com.easybrain.nonogram;

import android.content.*;

import static android.graphics.BitmapFactory.*;

public class Config {
    private final Screenshot gameStartedSelector;
    private final Screenshot gridSelector;
    private final Screenshot[] cellSelectors;

    public Config(Context context) {
        this.gameStartedSelector = fetchScreenshot(context, R.drawable.game_started_selector);
        this.gridSelector = fetchScreenshot(context, R.drawable.grid_selector);
        this.cellSelectors = fetchScreenshots(context,
                R.drawable.cell1_selector,
                R.drawable.cell2_selector,
                R.drawable.cell3_selector,
                R.drawable.cell4_selector,
                R.drawable.cell5_selector);
    }

    private Screenshot fetchScreenshot(Context context, int id) {
        return Screenshot.create(
                new BitmapScreenshotSource(decodeResource(context.getResources(), id)));
    }

    private Screenshot[] fetchScreenshots(Context context, int... ids) {
        final Screenshot[] arr = new Screenshot[ids.length];
        for (int i = 0, n = ids.length; i < n; ++i)
            arr[i] = Screenshot.create(
                    new BitmapScreenshotSource(decodeResource(context.getResources(), ids[i])));
        return arr;
    }
}
