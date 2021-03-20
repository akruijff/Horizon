package org.mazarineblue.horizon.plugin.com.easybrain.nonogram.application;

import org.mazarineblue.horizon.plugin.com.easybrain.nonogram.entities.*;

import java.util.*;

import static org.mazarineblue.horizon.plugin.com.easybrain.nonogram.entities.NonogramCell.Type.*;

class MaskGenerator {
    private final int length;
    private final int space;
    private final int[] sizes;
    private final int[] indexes;
    private final List<Mask> results = new ArrayList<>();

    public MaskGenerator(int length, int[] sizes) {
        this.length = length;
        this.sizes = sizes;
        this.space = length - Arrays.stream(sizes).sum();
        this.indexes = new int[sizes.length + 1];
    }

    public Collection<Mask> generate() {
        for (int i = 0; i < space + 1; ++i) {
            indexes[0] = i;
            middle(1, i);
        }
        return results;
    }

    private void middle(int time, int offset) {
        if (time == sizes.length)
            last(offset);
        else
            for (int i = 1, n = space - offset + 1; i < n; ++i) {
                indexes[time] = i;
                middle(time + 1, offset + i);
            }
    }

    private void last(int offset) {
        indexes[sizes.length] = space - offset;
        MaskFiller helper = new MaskFiller(length);
        helper.fill(indexes[0], NO_BOX);
        for (int j = 0; j < sizes.length; ++j) {
            helper.fill(sizes[j], BOX);
            helper.fill(indexes[j + 1], NO_BOX);
        }
        results.add(helper.mask);
    }

    private class MaskFiller {
        private final Mask mask;
        private int index = 0;

        public MaskFiller(int length) {
            mask = new Mask(length);
        }

        public void fill(int size, NonogramCell.Type type) {
            mask.fill(index, index + size, type);
            index += size;
        }
    }
}
