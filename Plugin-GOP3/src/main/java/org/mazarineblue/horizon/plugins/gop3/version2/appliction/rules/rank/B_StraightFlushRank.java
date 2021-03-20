package org.mazarineblue.horizon.plugins.gop3.version2.appliction.rules.rank;

import org.mazarineblue.horizon.plugins.gop3.version2.entities.*;

import java.util.function.*;

public class B_StraightFlushRank implements ToIntFunction<Hand> {
    @Override
    public int applyAsInt(Hand hand) {
        Y_Ranker ranker = new Y_Ranker(hand.rankHistogram());
        ranker.straightRank();
        return ranker.getAsInt();
    }
}
