package org.mazarineblue.horizon.plugin.com.easybrain.nonogram.application;

import org.junit.jupiter.api.*;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

public class MaskGeneratorTest {
    @Test
    public void When_the_length_is_15_and_the_block_size_are_15_then_1_mask_is_returned() {
        Mask[] expected = new Mask[]{
                new Mask("XXXXXXXXXXXXXXX"),
        };
        Mask[] actual = new MaskGenerator(15, new int[]{15}).generate().toArray(new Mask[0]);
        Arrays.sort(actual);
        Arrays.sort(expected);
        assertArrayEquals(expected, actual);
    }

    @Test
    public void When_the_length_is_15_and_the_block_size_are_14_then_2_mask_is_returned() {
        Mask[] expected = new Mask[]{
                new Mask("-XXXXXXXXXXXXXX"),
                new Mask("XXXXXXXXXXXXXX-"),
        };
        Mask[] actual = new MaskGenerator(15, new int[]{14}).generate().toArray(new Mask[0]);
        Arrays.sort(actual);
        Arrays.sort(expected);
        assertArrayEquals(expected, actual);
    }

    @Test
    public void When_the_length_is_15_and_the_block_size_are_13_then_3_masks_are_returned() {
        Mask[] expected = new Mask[]{
                new Mask("--XXXXXXXXXXXXX"),
                new Mask("-XXXXXXXXXXXXX-"),
                new Mask("XXXXXXXXXXXXX--"),
        };
        Mask[] actual = new MaskGenerator(15, new int[]{13}).generate().toArray(new Mask[0]);
        Arrays.sort(actual);
        Arrays.sort(expected);
        assertArrayEquals(expected, actual);
    }

    @Test
    public void When_the_length_is_15_and_the_block_sizes_are_7_and_7_then_1_mask_is_returned() {
        Mask[] expected = new Mask[]{
                new Mask("XXXXXXX-XXXXXXX"),
        };
        Mask[] actual = new MaskGenerator(15, new int[]{7, 7}).generate().toArray(new Mask[0]);
        Arrays.sort(actual);
        Arrays.sort(expected);
        assertArrayEquals(expected, actual);
    }

    @Test
    public void When_the_length_is_15_and_the_block_sizes_are_7_and_6_then_3_masks_are_returned() {
        Mask[] expected = new Mask[]{
                new Mask("XXXXXXX-XXXXXX-"),
                new Mask("XXXXXXX--XXXXXX"),
                new Mask("-XXXXXXX-XXXXXX"),
        };
        Mask[] actual = new MaskGenerator(15, new int[]{7, 6}).generate().toArray(new Mask[0]);
        Arrays.sort(actual);
        Arrays.sort(expected);
        assertArrayEquals(expected, actual);
    }

    @Test
    public void When_the_length_is_15_and_the_block_sizes_are_6_and_6_then_6_masks_are_returned() {
        Mask[] expected = new Mask[]{
                new Mask("XXXXXX-XXXXXX--"),
                new Mask("XXXXXX--XXXXXX-"),
                new Mask("XXXXXX---XXXXXX"),
                new Mask("-XXXXXX-XXXXXX-"),
                new Mask("-XXXXXX--XXXXXX"),
                new Mask("--XXXXXX-XXXXXX"),
        };
        Mask[] actual = new MaskGenerator(15, new int[]{6, 6}).generate().toArray(new Mask[0]);
        Arrays.sort(actual);
        Arrays.sort(expected);
        assertArrayEquals(expected, actual);
    }

    @Test
    public void When_the_length_is_15_and_the_block_sizes_are_4_and_4_and_4_then_4_masks_are_returned() {
        Mask[] expected = new Mask[]{
                new Mask("XXXX-XXXX-XXXX-"),
                new Mask("XXXX-XXXX--XXXX"),
                new Mask("XXXX--XXXX-XXXX"),
                new Mask("-XXXX-XXXX-XXXX"),
        };
        Mask[] actual = new MaskGenerator(15, new int[]{4, 4, 4}).generate().toArray(new Mask[0]);
        Arrays.sort(actual);
        Arrays.sort(expected);
        assertArrayEquals(expected, actual);
    }
}
