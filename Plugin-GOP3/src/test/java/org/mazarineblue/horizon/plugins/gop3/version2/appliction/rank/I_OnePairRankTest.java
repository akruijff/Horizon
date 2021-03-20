package org.mazarineblue.horizon.plugins.gop3.version2.appliction.rank;

import org.junit.jupiter.params.*;
import org.junit.jupiter.params.provider.*;
import org.mazarineblue.horizon.plugins.gop3.version2.appliction.rules.rank.*;
import org.mazarineblue.horizon.plugins.gop3.version2.entities.*;

import java.util.function.*;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class I_OnePairRankTest {
    @ParameterizedTest
    @CsvSource ({
            "221, ♥A, ♣A",
            "204, ♥K, ♣K",
            "34, ♣3, ♦3",
            "17, ♣2, ♦2",
    })
    public void test(int expectedRank, Card c1, Card c2) {
        Hand cards = new Hand(c1, c2);
        ToIntFunction<Hand> rank = new I_OnePairRank();
        assertEquals(expectedRank, rank.applyAsInt(cards));
    }

    @ParameterizedTest
    @CsvSource ({
            "3538, ♥A, ♣A, ♣3",
            "3537, ♥A, ♣A, ♦2",
    })
    public void test(int expectedRank, Card c1, Card c2, Card c3) {
        Hand cards = new Hand(c1, c2, c3);
        ToIntFunction<Hand> rank = new I_OnePairRank();
        assertEquals(expectedRank, rank.applyAsInt(cards));
    }
}
