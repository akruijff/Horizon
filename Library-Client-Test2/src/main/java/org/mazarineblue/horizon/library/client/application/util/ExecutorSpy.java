package org.mazarineblue.horizon.library.client.application.util;

import org.mazarineblue.horizon.library.client.application.entities.*;
import org.mazarineblue.horizon.library.client.application.ports.*;
import org.mazarineblue.horizon.library.core.*;
import org.mazarineblue.horizon.library.instruction.*;

import java.util.*;

public class ExecutorSpy implements Executor {
    private boolean noop;
    private boolean clear;
    private Point point;
    private Swipe swipe;
    private Swipe swipe2;
    private final List<Figure> figures = new ArrayList<>();

    public boolean isNoop() {
        return noop;
    }

    public boolean isClear() {
        return clear;
    }

    public Point getPoint() {
        return point;
    }

    public Swipe getSwipe() {
        return swipe;
    }

    public Swipe getSwipe2() {
        return swipe2;
    }

    public List<Figure> getFigures() {
        return figures;
    }

    @Override
    public void noop() {
        noop = true;
    }

    @Override
    public void tap(Point point) {
        this.point = point;
    }

    @Override
    public void longPress(Point point) {
        this.point = point;
    }

    @Override
    public void swipe(Swipe swipe) {
        this.swipe = swipe;
    }

    @Override
    public void pinch(Swipe swipe, Swipe swipe2) {
        this.swipe = swipe;
        this.swipe2 = swipe2;
    }

    @Override
    public void clear() {
        clear = true;
    }

    @Override
    public void draw(List<Figure> figures) {
        this.figures.clear();
        this.figures.addAll(figures);
    }
}
