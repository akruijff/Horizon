package org.mazarineblue.horizon.client.android.executor;

import android.accessibilityservice.*;
import android.graphics.*;
import org.mazarineblue.horizon.client.android.executor.ports.*;
import org.mazarineblue.horizon.library.client.application.entities.*;
import org.mazarineblue.horizon.library.client.application.ports.*;
import org.mazarineblue.horizon.library.core.Point;
import org.mazarineblue.horizon.library.instruction.*;

import java.util.*;

public class AndroidExecutor implements Executor {
    private final AccessibilityService service;
    private final TouchscreenConfiguration config;
    private final Canvas canvas;

    static private GestureDescription createGesture(int DURATION, Path... paths) {
        GestureDescription.Builder builder = new GestureDescription.Builder();
        for (Path p : paths)
            builder.addStroke(new GestureDescription.StrokeDescription(p, 0, DURATION));
        return builder.build();
    }

    static private Path createTouch(Point point) {
        Path path = new Path();
        path.moveTo(point.x(), point.y());
        return path;
    }

    static private AccessibilityService.GestureResultCallback createCallback() {
        return new AccessibilityService.GestureResultCallback() {
            @Override
            public void onCompleted(GestureDescription gestureDescription) {
                super.onCompleted(gestureDescription);
            }

            @Override
            public void onCancelled(GestureDescription gestureDescription) {
                super.onCancelled(gestureDescription);
            }
        };
    }

    static private Path createSwipe(Swipe swipe) {
        Path path = new Path();
        path.moveTo(swipe.start().x(), swipe.start().y());
        path.lineTo(swipe.end().x(), swipe.end().y());
        return path;
    }

    public AndroidExecutor(AccessibilityService service, Canvas canvas) {
        this(service, canvas, TouchscreenConfiguration.defaultInstance());
    }

    public AndroidExecutor(AccessibilityService service, Canvas canvas, TouchscreenConfiguration config) {
        this.service = service;
        this.canvas = canvas;
        this.config = config;
    }

    @Override
    public void noop() {
    }

    @Override
    public void tap(Point point) {
        GestureDescription gesture = createGesture(
                config.tapDuration(),
                createTouch(point));
        service.dispatchGesture(gesture, createCallback(), null);
    }

    @Override
    public void longPress(Point point) {
        GestureDescription gesture = createGesture(
                config.longPressDuration(),
                createTouch(point));
        service.dispatchGesture(gesture, createCallback(), null);
    }

    @Override
    public void swipe(Swipe swipe) {
        GestureDescription gesture = createGesture(
                config.defaultDuration(),
                createSwipe(swipe));
        service.dispatchGesture(gesture, createCallback(), null);
    }

    @Override
    public void pinch(Swipe left, Swipe right) {
        GestureDescription gesture = createGesture(
                config.defaultDuration(),
                createSwipe(left),
                createSwipe(right));
        service.dispatchGesture(gesture, createCallback(), null);
    }

    @Override
    public void clear() {
        canvas.clear();
    }

    @Override
    public void draw(List<Figure> items) {
        canvas.draw(items.toArray(new Figure[items.size()]));
    }
}