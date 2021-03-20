package org.mazarineblue.horizon.plugins.gop3.version2.appliction.rules.rank;

import org.mazarineblue.horizon.plugins.gop3.version2.entities.*;

import java.util.function.*;

public class J_HighCardRank implements ToIntFunction<Hand> {
    @Override
    public int applyAsInt(Hand hand) {
        Y_Ranker ranker = new Y_Ranker(hand.rankHistogram());
        ranker.remainder();
        return ranker.getAsInt();
    }
}
