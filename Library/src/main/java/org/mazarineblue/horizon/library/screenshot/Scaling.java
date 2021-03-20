package org.mazarineblue.horizon.library.screenshot;

import org.mazarineblue.horizon.library.core.*;

public interface Scaling {
    Screenshot scale(Screenshot original, Size newSize);
}
