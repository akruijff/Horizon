package org.mazarineblue.horizon.library.core.exceptions;

import org.mazarineblue.horizon.library.core.*;

public class PointOutsideArea extends RuntimeException {
    public PointOutsideArea(Size size) {
        super("Point lies outside of the area: " + size);
    }
}
