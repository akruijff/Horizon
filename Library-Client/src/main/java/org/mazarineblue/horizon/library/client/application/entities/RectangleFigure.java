package org.mazarineblue.horizon.library.client.application.entities;

import org.mazarineblue.horizon.library.core.*;

import java.util.*;

public class RectangleFigure implements Figure, Comparable<RectangleFigure> {
    private final Rectangle rectangle;
    private final Rectangle innerRectangle;
    private final int stroke;
    private final Color outerColor;
    private final Color innerColor;

    public RectangleFigure(Rectangle rectangle, int stroke, Color outerColor, Color innerColor) {
        this.rectangle = rectangle;
        this.innerRectangle = shrink(rectangle, stroke);
        this.stroke = stroke;
        this.outerColor = outerColor;
        this.innerColor = innerColor;
    }

    private Rectangle shrink(Rectangle rectangle, int stroke) {
        try {
            return rectangle.shrink(new Rectangle(stroke));
        } catch (IllegalArgumentException e) {
            return null;
        }
    }

    @Override
    public void draw(Pixels pixels) {
        rectangle.points().forEach(p -> setPixel(pixels, p));
    }

    private void setPixel(Pixels pixels, Point p) {
        Color color = innerRectangle == null ? outerColor :
                innerRectangle.contains(p) ? innerColor : outerColor;
        if (!color.isTransparent())
            pixels.setPixel(p, color);
    }

    @Override
    public int compareTo(RectangleFigure o) {
        int b, a = rectangle.compareTo(o.rectangle);
        if (innerRectangle == null && o.innerRectangle == null)
            b = 0;
        else if (innerRectangle == null)
            b = +1;
        else if (o.innerRectangle == null)
            b = -1;
        else
            b = innerRectangle.compareTo(o.innerRectangle);
        int c = outerColor.compareTo(o.outerColor);
        int d = innerColor.compareTo(o.innerColor);
        return a != 0 ? a : b != 0 ? b : c != 0 ? c : d;
    }

    @Override
    public boolean equals(Object obj) {
        return this == obj || obj != null && getClass() == obj.getClass() && equals((RectangleFigure) obj);
    }

    private boolean equals(RectangleFigure other) {
        return this.rectangle.equals(other.rectangle)
                && this.stroke == other.stroke
                && this.outerColor.equals(other.outerColor)
                && this.innerColor.equals(other.innerColor);
    }

    @Override
    public int hashCode() {
        return Objects.hash(rectangle, stroke, outerColor, innerColor);
    }

    @Override
    public String toString() {
        return "outerRectangle={" + rectangle +
                "}, innerRectangle={" + innerRectangle +
                "}, stroke=" + stroke +
                ", outerColor={" + outerColor +
                "}, innerColor={" + innerColor +
                '}';
    }
}
