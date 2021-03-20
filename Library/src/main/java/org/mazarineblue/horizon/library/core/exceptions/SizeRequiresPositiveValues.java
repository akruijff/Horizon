package org.mazarineblue.horizon.library.core.exceptions;

import org.mazarineblue.horizon.library.core.*;

public class SizeRequiresPositiveValues extends RuntimeException {
    public SizeRequiresPositiveValues(Size size) {
        this(size.width(), size.height());
    }

    public SizeRequiresPositiveValues(int width, int height) {
        super("The width and height must be zero or larger: width=" + width + ", height" + height);
    }
}
