package org.mazarineblue.horizon.plugins.gop3.version2.appliction.rules.predicate;

import org.mazarineblue.horizon.plugins.gop3.version2.entities.*;

import java.util.*;
import java.util.function.*;

public class D_FullHousePredicate implements Predicate<Hand> {
    @Override
    public boolean test(Hand hand) {
        int[] histogram = hand.rankHistogram();
        return isThreeOfAKind(histogram) && isPair(histogram);
    }

    private boolean isThreeOfAKind(int[] histogram) {
        return Arrays.stream(histogram).anyMatch(count -> count == 2);
    }

    private boolean isPair(int[] histogram) {
        return Arrays.stream(histogram).anyMatch(count -> count == 2);
    }
}
