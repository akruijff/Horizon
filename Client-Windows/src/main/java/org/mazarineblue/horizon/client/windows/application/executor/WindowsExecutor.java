package org.mazarineblue.horizon.client.windows.application.executor;

import org.mazarineblue.horizon.library.client.application.entities.*;
import org.mazarineblue.horizon.library.client.application.ports.*;
import org.mazarineblue.horizon.library.core.*;
import org.mazarineblue.horizon.library.instruction.*;

import java.util.*;

public class WindowsExecutor implements Executor {
    @Override
    public void noop() {
        throw new UnsupportedOperationException();
    }

    @Override
    public void tap(Point point) {
        throw new UnsupportedOperationException();
    }

    @Override
    public void longPress(Point point) {
        throw new UnsupportedOperationException();
    }

    @Override
    public void swipe(Swipe swipe) {
        throw new UnsupportedOperationException();
    }

    @Override
    public void pinch(Swipe swipe, Swipe swipe2) {
        throw new UnsupportedOperationException();
    }

    @Override
    public void clear() {
        throw new UnsupportedOperationException();
    }

    @Override
    public void draw(List<Figure> figures) {
        throw new UnsupportedOperationException();
    }
}
