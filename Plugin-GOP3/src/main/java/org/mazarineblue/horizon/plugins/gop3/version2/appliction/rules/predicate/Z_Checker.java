package org.mazarineblue.horizon.plugins.gop3.version2.appliction.rules.predicate;

import java.util.*;
import java.util.function.*;

public class Z_Checker {
    public static boolean isRoyalFlush(int[] rankHistogram) {
        return isStraight(rankHistogram, () -> 6);
    }

    public static boolean isStraight(int[] rankHistogram) {
        return isStraight(rankHistogram, () -> 1);
    }

    private static boolean isStraight(int[] rankHistogram, IntSupplier reset) {
        int count = 0;
        for (int i = 0; i < 13; ++i)
            if (count == 5)
                return true;
            else if (rankHistogram[i] != 0)
                ++count;
            else
                count = reset.getAsInt();
        return count == 5;
    }

    public static boolean isFlush(int[] suitHistogram) {
        return Arrays.stream(suitHistogram).anyMatch(count -> count == 5);
    }

    public static boolean isFourOfAKind(int[] rankHistogram) {
        return Arrays.stream(rankHistogram).anyMatch(count -> count == 4);
    }

    public static boolean isThreeOfAKind(int[] rankHistogram) {
        return Arrays.stream(rankHistogram).anyMatch(count -> count == 3);
    }

    public static boolean isTwoPair(int[] rankHistogram) {
        return Arrays.stream(rankHistogram).filter(count -> count == 2).count() == 2;
    }

    public static boolean isPair(int[] rankHistogram) {
        return Arrays.stream(rankHistogram).anyMatch(count -> count == 2);
    }
}
