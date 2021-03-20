package org.mazarineblue.horizon.library.client.application.util;

import org.mazarineblue.horizon.library.client.application.entities.*;
import org.mazarineblue.horizon.library.client.application.ports.*;
import org.mazarineblue.horizon.library.core.*;
import org.mazarineblue.horizon.library.instruction.*;

import java.util.*;

public class ExecutorSpy implements Executor {
    private boolean instructionExecuted;
    private Point point;
    private Swipe swipe;
    private Swipe swipe2;
    private final List<Figure> figures = new ArrayList<>();

    public boolean isInstructionExecuted() {
        return instructionExecuted;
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
        instructionExecuted = true;
    }

    @Override
    public void tap(Point point) {
        instructionExecuted = true;
        this.point = point;
    }

    @Override
    public void longPress(Point point) {
        instructionExecuted = true;
        this.point = point;
    }

    @Override
    public void swipe(Swipe swipe) {
        instructionExecuted = true;
        this.swipe = swipe;
    }

    @Override
    public void pinch(Swipe swipe, Swipe swipe2) {
        instructionExecuted = true;
        this.swipe = swipe;
        this.swipe2 = swipe2;
    }

    @Override
    public void clear() {
        instructionExecuted = true;
    }

    @Override
    public void draw(List<Figure> figures) {
        instructionExecuted = true;
        this.figures.clear();
        this.figures.addAll(figures);
    }
}
