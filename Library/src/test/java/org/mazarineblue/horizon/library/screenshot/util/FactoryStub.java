package org.mazarineblue.horizon.library.screenshot.util;

import org.mazarineblue.horizon.library.screenshot.*;

public class FactoryStub implements Screenshot.Factory<Dummy> {
    public final Dummy dummy;

    public FactoryStub(Dummy dummy) {
        this.dummy = dummy;
    }

    @Override
    public Dummy create(int width, int height, int[] pixels) {
        return dummy;
    }
}
