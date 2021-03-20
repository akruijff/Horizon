package org.mazarineblue.horizon.library.client.application.entities;

import org.mazarineblue.horizon.library.core.*;

public interface Pixels {
    int[] get();

    void setPixel(Point point, Color color);
}
