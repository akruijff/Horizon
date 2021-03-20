package org.mazarineblue.horizon.plugins.gop3.version2.appliction.rank;

import org.junit.jupiter.params.*;
import org.junit.jupiter.params.provider.*;
import org.mazarineblue.horizon.plugins.gop3.version2.appliction.rules.rank.*;
import org.mazarineblue.horizon.plugins.gop3.version2.entities.*;

import java.util.function.*;

import static org.junit.jupiter.api.Assertions.*;

public class J_HighCardRankTest {
    @ParameterizedTest
    @CsvSource ({
            "13, ♥A",
            "12, ♣K",
            "2, ♣3",
            "1, ♦2",
    })
    public void test(int expectedRank, Card c1) {
        Hand cards = new Hand(c1);
        ToIntFunction<Hand> rank = new J_HighCardRank();
        assertEquals(expectedRank, rank.applyAsInt(cards));
    }

    @ParameterizedTest
    @CsvSource ({
            "220, ♥A, ♣K",
            "33, ♣3, ♦2",
    })
    public void test(int expectedRank, Card c1, Card c2) {
        Hand cards = new Hand(c1, c2);
        ToIntFunction<Hand> rank = new J_HighCardRank();
        assertEquals(expectedRank, rank.applyAsInt(cards));
    }
}
