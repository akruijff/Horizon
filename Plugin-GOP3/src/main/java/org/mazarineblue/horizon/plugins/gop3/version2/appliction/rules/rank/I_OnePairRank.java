package org.mazarineblue.horizon.plugins.gop3.version2.appliction.rules.rank;

import org.mazarineblue.horizon.plugins.gop3.version2.entities.*;

import java.util.function.*;

public class I_OnePairRank implements ToIntFunction<Hand> {
    @Override
    public int applyAsInt(Hand hand) {
        Y_Ranker ranker = new Y_Ranker(hand.rankHistogram());
        ranker.pair();
        ranker.remainder();
        return ranker.getAsInt();
    }
}
