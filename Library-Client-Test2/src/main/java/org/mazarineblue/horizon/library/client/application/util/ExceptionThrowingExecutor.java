package org.mazarineblue.horizon.library.client.application.util;

import org.mazarineblue.horizon.library.client.application.entities.*;
import org.mazarineblue.horizon.library.client.application.ports.*;
import org.mazarineblue.horizon.library.core.*;
import org.mazarineblue.horizon.library.instruction.*;

import java.util.*;
import java.util.function.*;

public class ExceptionThrowingExecutor implements Executor {
    private Supplier<RuntimeException> supplier;

    public ExceptionThrowingExecutor(Supplier<RuntimeException> supplier) {
        this.supplier = supplier;
    }

    @Override
    public void noop() {
        throw supplier.get();
    }

    @Override
    public void tap(Point point) {
        throw supplier.get();
    }

    @Override
    public void longPress(Point point) {
        throw supplier.get();
    }

    @Override
    public void swipe(Swipe swipe) {
        throw supplier.get();
    }

    @Override
    public void pinch(Swipe swipe, Swipe swipe1) {
        throw supplier.get();
    }

    @Override
    public void clear() {
        throw supplier.get();
    }

    @Override
    public void draw(List<Figure> figures) {
        throw supplier.get();
    }
}
