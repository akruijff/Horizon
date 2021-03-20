package org.mazarineblue.horizon.plugin.com.easybrain.nonogram.application;

import org.mazarineblue.horizon.plugin.com.easybrain.nonogram.entities.*;

import java.util.*;

import static org.mazarineblue.horizon.plugin.com.easybrain.nonogram.entities.NonogramCell.Type.*;

class Mask implements Comparable<Mask> {
    private final NonogramCell.Type[] mask;

    Mask(int length) {
        mask = new NonogramCell.Type[length];
        Arrays.fill(mask, NonogramCell.Type.UNKNOWN);
    }

    Mask(int length, char c) {
        mask = new NonogramCell.Type[length];
        Arrays.fill(mask, NonogramCell.toType(c));
    }

    Mask(CharSequence sequence) {
        mask = new NonogramCell.Type[sequence.length()];
        for (int i = 0; i < mask.length; ++i)
            mask[i] = NonogramCell.toType(sequence.charAt(i));
    }

    void fill(int fromIndex, int toIndex, NonogramCell.Type type) {
        Arrays.fill(mask, fromIndex, toIndex, type);
    }

    boolean matches(NonogramCell[] cells) {
        for (int i = 0; i < cells.length; ++i)
            if (!cells[i].matches(mask[i]))
                return false;
        return true;
    }

    Mask merge(Mask other) {
        Mask merged = new Mask(mask.length);
        for (int i = 0; i < mask.length; ++i)
            merged.mask[i] = mergeFunc(mask[i], other.mask[i]);
        return  merged;
    }

    private NonogramCell.Type mergeFunc(NonogramCell.Type thisType, NonogramCell.Type otherType) {
        return thisType == ANY ? otherType
                : thisType == otherType ? otherType
                : UNKNOWN;
    }

    @Override
    public boolean equals(Object obj) {
        return this == obj || obj != null && getClass() == obj.getClass() && other((Mask) obj);
    }

    private boolean other(Mask other) {
        return Arrays.equals(this.mask, other.mask);
    }

    @Override
    public int hashCode() {
        return Arrays.hashCode(mask);
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < mask.length; ++i)
            builder.append(NonogramCell.toString(mask[i]));
        return builder.toString();
    }

    @Override
    public int compareTo(Mask other) {
        return toString().compareTo(other.toString());
    }

    public NonogramCell[] cells(CellCreator<NonogramCell, NonogramCell.Type> creator) {
        NonogramCell[] cells = new NonogramCell[mask.length];
        Arrays.setAll(cells, i -> creator.create(mask[i]));
        return cells;
    }
}
