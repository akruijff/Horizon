package org.mazarineblue.horizon.plugin.com.easybrain.nonogram.ui;

import org.mazarineblue.horizon.lib.screenshot.*;

public class Screen1280x720 implements Screen {
    private static final int HEART = 0xffFF2632;
    private static final int GRID_BORDER = 0xffFFFFFF;
    private final Screenshot screenshot;

    public Screen1280x720(Screenshot screenshot) {
        this.screenshot = screenshot;
    }

    @Override
    public boolean isGame() {
        int pixel = screenshot.pixel(294, 167);
        return pixel == HEART;
    }

    @Override
    public ScreenGrid grid() {
        int large1 = screenshot.pixel(322, 375);
        int large2 = screenshot.pixel(513, 375);
        if (large1 == GRID_BORDER && large2 == GRID_BORDER)
            return new LargeScreenGrid1280x720(screenshot);
        throw new UnsupportedOperationException();
    }
}
