package org.mazarineblue.horizon.library.client.application.scalars;

import org.mazarineblue.horizon.library.client.application.entities.*;
import org.mazarineblue.horizon.library.core.*;
import org.mazarineblue.horizon.library.screenshot.*;

public class FloatScalar implements Scalar {
    private final float f;

    public FloatScalar(float f) {
        this.f = f;
    }

    @Override
    public Screenshot scale(Screenshot screenshot) {
        int newWidth = Math.round(screenshot.size().width() * f);
        int newHeight = Math.round(screenshot.size().height() * f);
        return screenshot.scale(new Size(newWidth, newHeight));
    }

    @Override
    public Point scale(Point original) {
        return new Point(Math.round(original.x() * f), Math.round(original.y() * f));
    }

    @Override
    public Size scale(Size original) {
        return new Size(Math.round(original.width() * f), Math.round(original.height() * f));
    }
}
