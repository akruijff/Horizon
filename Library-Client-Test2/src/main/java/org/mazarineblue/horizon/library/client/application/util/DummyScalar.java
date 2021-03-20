package org.mazarineblue.horizon.library.client.application.util;

import org.mazarineblue.horizon.library.client.application.entities.*;
import org.mazarineblue.horizon.library.client.application.ports.*;
import org.mazarineblue.horizon.library.core.*;

class DummyScalar implements Scalar {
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
