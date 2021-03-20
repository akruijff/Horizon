package org.mazarineblue.horizon.plugins.gop3.version2.appliction.rules.predicate;

import org.mazarineblue.horizon.plugins.gop3.version2.entities.*;

import java.util.function.*;

public class B_StraightFlushPredicate implements Predicate<Hand> {
    @Override
    public boolean test(Hand hand) {
        return Z_Checker.isStraight(hand.rankHistogram()) && Z_Checker.isFlush(hand.suitHistogram());
    }
}
