package org.mazarineblue.horizon.library.client.application.entities;

import org.mazarineblue.horizon.library.core.*;
import org.mazarineblue.horizon.library.screenshot.*;

public interface Scalar {
    Screenshot scale(Screenshot screenshot);
    Point scale(Point original);
    Size scale(Size original);
}
