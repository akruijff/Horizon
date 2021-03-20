package org.mazarineblue.horizon.plugin.com.easybrain.nonogram.entities;

import java.util.*;

public class NonogramCell {
    private static final NonogramCell BOX = new NonogramCell(NonogramCell.Type.BOX);
    private static final NonogramCell NO_BOX = new NonogramCell(NonogramCell.Type.NO_BOX);
    private static final NonogramCell UNKNOWN = new NonogramCell(NonogramCell.Type.UNKNOWN);
    private static final NonogramCell ANY = new NonogramCell(NonogramCell.Type.ANY);

    public static NonogramCell[] toCells(CharSequence sequence) {
        int n = sequence.length();
        NonogramCell[] arr = new NonogramCell[n];
        Arrays.setAll(arr, i -> toCell(sequence.charAt(i)));
        return arr;
    }

    public static NonogramCell toCell(char c) {
        return new NonogramCell(toType(c));
    }

    public static Type toType(char c) {
        switch(c) {
            case 'X': return Type.BOX;
            case '-': return Type.NO_BOX;
            case '*': return Type.ANY;
            default:  return Type.UNKNOWN;
        }
    }

    public static String toString(Type type) {
        return type == Type.BOX ? "X"
                : type == Type.NO_BOX ? "-"
                : type == Type.ANY ? "*"
                : " ";
    }

    public enum Type {
        BOX,
        NO_BOX,
        UNKNOWN,
        ANY
    }

    private final Type type;

    public static NonogramCell create() {
        return create(Type.UNKNOWN);
    }

    public static NonogramCell create(NonogramCell.Type type) {
        switch (type) {
            case BOX:       return BOX;
            case NO_BOX:    return NO_BOX;
            case UNKNOWN:   return UNKNOWN;
            case ANY:       return ANY;
            default:        return new NonogramCell(type);
        }
    }

    public NonogramCell(Type type) {
        this.type = type;
    }

    public boolean matches(Type other) {
        switch(this.type) {
            case BOX:    return other == Type.BOX;
            case NO_BOX: return other == Type.NO_BOX;
            default:     return true;
        }
    }

    @Override
    public boolean equals(Object obj) {
        return this == obj || obj != null && getClass() == obj.getClass() && equals((NonogramCell) obj);
    }

    private boolean equals(NonogramCell other) {
        return type == other.type;
    }

    @Override
    public int hashCode() {
        return Objects.hash(type);
    }

    @Override
    public String toString() {
        return toString(type);
    }
}
