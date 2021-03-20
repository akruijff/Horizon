package org.mazarineblue.horizon.library.screenshot.util;

import org.mazarineblue.horizon.library.screenshot.*;

public class FactorySpy implements Screenshot.Factory<Dummy> {
    public int width;
    public int height;
    public int[] pixels;

    @Override
    public Dummy create(int width, int height, int[] pixels) {
        this.width = width;
        this.height = height;
        this.pixels = pixels;
        return new Dummy();
    }
}
