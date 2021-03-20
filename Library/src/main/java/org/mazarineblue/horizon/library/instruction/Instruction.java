package org.mazarineblue.horizon.library.instruction;

import org.mazarineblue.horizon.library.core.*;

import java.util.*;

import static java.util.Arrays.*;

public class Instruction {
    static Mode mode = Mode.MAIN;
    enum Mode {
        MAIN,
        DRAW
    }
    private final String keyword;
    private final String[] arguments;

    public static Instruction noop() {
        return new Instruction("noop");
    }

    public static Instruction tap(Point p) {
        if (mode != Mode.MAIN)
            throw new UnsupportedOperationException();
        return new Instruction("tap",
                Integer.toString(p.x()), Integer.toString(p.y()));
    }

    public static Instruction longPress(Point p) {
        if (mode != Mode.MAIN)
            throw new UnsupportedOperationException();
        return new Instruction("long press",
                Integer.toString(p.x()), Integer.toString(p.y()));
    }

    public static Instruction swipe(Swipe s) {
        if (mode != Mode.MAIN)
            throw new UnsupportedOperationException();
        return new Instruction("swipe",
                Integer.toString(s.start().x()), Integer.toString(s.start().y()),
                Integer.toString(s.end().x()), Integer.toString(s.end().y()));
    }

    public static Instruction pinch(Swipe first, Swipe second) {
        if (mode != Mode.MAIN)
            throw new UnsupportedOperationException();
        return new Instruction("pinch",
                Integer.toString(first.start().x()), Integer.toString(first.start().y()),
                Integer.toString(first.end().x()), Integer.toString(first.end().y()),
                Integer.toString(second.start().x()), Integer.toString(second.start().y()),
                Integer.toString(second.end().x()), Integer.toString(second.end().y()));
    }

    public static Instruction clear() {
        if (mode != Mode.MAIN)
            throw new UnsupportedOperationException();
        return new Instruction("clear");
    }

    public static Instruction draw() {
        if (mode != Mode.MAIN)
            throw new UnsupportedOperationException();
        mode = Mode.DRAW;
        return new Instruction("draw");
    }

    public static Instruction rectangle(Rectangle rectangle, Stroke stroke, Color color) {
        return rectangle(rectangle.position(), rectangle.size(), stroke, color);
    }

    private static Instruction rectangle(Point start, Size size, Stroke stroke, Color color) {
        if (mode != Mode.DRAW)
            throw new UnsupportedOperationException();
        return new Instruction("rectangle",
                Integer.toString(start.x()), Integer.toString(start.y()),
                Integer.toString(size.width()), Integer.toString(size.height()),
                Integer.toString(color.getRGB()),
                stroke.toString());
    }

    public static Instruction filledRectangle(Rectangle rectangle, Stroke stroke, Color outerColor, Color innerColor) {
        return filledRectangle(rectangle.position(), rectangle.size(), stroke, outerColor, innerColor);
    }

    private static Instruction filledRectangle(Point start, Size size, Stroke stroke, Color outerColor, Color innerColor) {
        if (mode != Mode.DRAW)
            throw new UnsupportedOperationException();
        return new Instruction("filled rectangle",
                Integer.toString(start.x()), Integer.toString(start.y()),
                Integer.toString(size.width()), Integer.toString(size.height()),
                stroke.toString(),
                Integer.toString(outerColor.getRGB()),
                Integer.toString(innerColor.getRGB()));
    }

    public static Instruction done() {
        if (mode != Mode.DRAW)
            throw new UnsupportedOperationException();
        mode = Mode.MAIN;
        return new Instruction("done");
    }

    Instruction(String keyword, String... arguments) {
        this.keyword = keyword;
        this.arguments = arguments;
    }

    @Override
    public boolean equals(Object obj) {
        return this == obj || obj != null && getClass() == obj.getClass() && equals((Instruction) obj);
    }

    private boolean equals(Instruction other) {
        return Objects.equals(this.keyword, other.keyword) && Arrays.equals(this.arguments, other.arguments);
    }

    @Override
    public int hashCode() {
        int result = Objects.hash(keyword);
        result = 31 * result + Arrays.hashCode(arguments);
        return result;
    }

    @Override
    public String toString() {
        int capacity = stream(arguments).map(s -> s.length() + 2).reduce(keyword.length(), Integer::sum);
        StringBuilder builder = new StringBuilder(capacity);
        builder.append(keyword);
        stream(arguments).forEach(s -> builder.append(", ").append(s));
        return builder.toString();
    }
}
