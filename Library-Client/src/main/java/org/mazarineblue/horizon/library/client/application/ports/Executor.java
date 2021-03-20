package org.mazarineblue.horizon.library.client.application.ports;

import org.mazarineblue.horizon.library.client.application.entities.*;
import org.mazarineblue.horizon.library.core.*;
import org.mazarineblue.horizon.library.instruction.*;

import java.util.*;

public interface Executor {
    void noop();

    void tap(Point point);

    void longPress(Point point);

    void swipe(Swipe swipe);

    void pinch(Swipe swipe, Swipe swipe2);

    void clear();

    void draw(List<Figure> figures);
}
