package org.mazarineblue.horizon.library.client.application.scalars;

import org.mazarineblue.horizon.library.client.application.entities.*;
import org.mazarineblue.horizon.library.core.*;
import org.mazarineblue.horizon.library.screenshot.*;

public class DummyScalar implements Scalar {
    @Override
    public Screenshot scale(Screenshot screenshot) {
        return screenshot;
    }

    @Override
    public Point scale(Point original) {
        return original;
    }

    @Override
    public Size scale(Size original) {
        return original;
    }
}
