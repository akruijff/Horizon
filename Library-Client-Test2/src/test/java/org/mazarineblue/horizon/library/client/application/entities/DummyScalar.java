package org.mazarineblue.horizon.library.client.application.entities;

import org.mazarineblue.horizon.library.client.application.ports.*;
import org.mazarineblue.horizon.library.core.*;

public class DummyScalar implements Scalar {
    @Override
    public Screenshot scale(Screenshot original) {
        return original;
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
