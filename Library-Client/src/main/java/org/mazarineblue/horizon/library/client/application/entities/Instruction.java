package org.mazarineblue.horizon.library.client.application.entities;

import org.mazarineblue.horizon.library.core.*;
import org.mazarineblue.horizon.library.instruction.*;

import java.util.*;
import java.util.stream.*;

public class Instruction implements Comparable<Instruction> {
    private final Scalar scalar;
    private final String keyword;
    private final String[] arguments;

    public Instruction(Scalar scalar, String line) {
        this(scalar, line.split(String.valueOf(',')));
    }

    private Instruction(Scalar scalar, String[] arr) {
        this(scalar, arr[0].trim(), remainder(arr));
    }

    private static String[] remainder(String[] arr) {
        if (arr.length < 2)
            return new String[0];
        int n = arr.length - 1;
        String[] ret = new String[n];
        for (int i = 0; i < n; ++i)
            ret[i] = arr[i + 1].trim();
        return ret;
    }

    private Instruction(Scalar scalar, String keyword, String[] arguments) {
        this.scalar = scalar;
        this.keyword = keyword;
        this.arguments = arguments;
    }

    public String keyword() {
        return keyword;
    }

    public String[] arguments() {
        return Arrays.copyOf(arguments, arguments.length);
    }

    public Figure rectangle(int offset) {
        return new RectangleFigure(
                new Rectangle(getInt(0), getInt(1), getInt(2), getInt(3)),
                getInt(4 + offset),
                new Color(getInt(5 + offset)),
                Color.TRANSPARENT);
    }

    public Figure filledRectangle(int offset) {
        return new RectangleFigure(
                new Rectangle(getInt(0), getInt(1), getInt(2), getInt(3)),
                getInt(4 + offset),
                new Color(getInt(5 + offset)),
                new Color(getInt(6 + offset)));
    }

    public Swipe swipe(int offset) {
        return new Swipe(
                point(offset),
                point(2 + offset));
    }

    public final Point point(int offset) {
        return scalar.scale(new Point(
                Integer.parseInt(arguments[offset]),
                Integer.parseInt(arguments[1 + offset])));
    }

    final Size size(int offset) {
        return scalar.scale(new Size(
                Integer.parseInt(arguments[offset]),
                Integer.parseInt(arguments[1 + offset])));
    }

    @Override
    public int compareTo(Instruction o) {
        int a = keyword.compareTo(o.keyword);
        int b = arguments.length - o.arguments.length;
        int c = b != 0 ? 0 : IntStream.range(0, arguments.length)
                .map(i -> arguments[i].compareTo(o.arguments[i]))
                .filter(i -> i != 0)
                .findFirst().orElse(0);
        return a != 0 ? a : b != 0 ? b : c;
    }

    final int getInt(int index) {
        return Integer.parseInt(arguments[index]);
    }

    @Override
    public boolean equals(Object obj) {
        return this == obj || obj != null && getClass() == obj.getClass() && other((Instruction) obj);
    }

    private boolean other(Instruction other) {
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
        return "keyword=" + keyword + ", arguments={" + String.join(", ", arguments) + "}";
    }
}
