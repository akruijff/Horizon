package org.mazarineblue.horizon.plugins.gop3.version2.appliction.rules.rank;

import org.mazarineblue.horizon.plugins.gop3.version2.entities.*;

import java.util.function.*;

public class A_RoyalFlushRank implements ToIntFunction<Hand> {
    @Override
    public int applyAsInt(Hand hand) {
        return 1;
    }
}
