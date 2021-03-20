package org.mazarineblue.horizon.plugins.gop3.version2.appliction.rank;

import org.junit.jupiter.params.*;
import org.junit.jupiter.params.provider.*;
import org.mazarineblue.horizon.plugins.gop3.version2.appliction.rules.rank.*;
import org.mazarineblue.horizon.plugins.gop3.version2.entities.*;

import java.util.function.*;

import static org.junit.jupiter.api.Assertions.*;

public class H_TwoPairRankTest {
    @ParameterizedTest
    @CsvSource ({
            "56695, ♥A, ♦A, ♣8, ♠8",
            "56695, ♣8, ♠8, ♥A, ♦A",
            "8721, ♥3, ♦3, ♣2, ♠2",
            "8721, ♥2, ♦2, ♣3, ♠3",
    })
    public void test(int expectedRank, Card c1, Card c2, Card c3, Card c4) {
        Hand cards = new Hand(c1, c2, c3, c4);
        ToIntFunction<Hand> rank = new H_TwoPairRank();
        assertEquals(expectedRank, rank.applyAsInt(cards));
    }

    @ParameterizedTest
    @CsvSource ({
            "907126, ♥A, ♦A, ♣8, ♠8, ♣7",
            "907126, ♣8, ♠8, ♥A, ♦A, ♣7",
            "907126, ♣7, ♥A, ♦A, ♣8, ♠8",
            "907126, ♣7, ♣8, ♠8, ♥A, ♦A",
            "139539, ♥2, ♦2, ♣3, ♠3, ♣4",
            "139539, ♥3, ♦3, ♣2, ♠2, ♣4",
            "139539, ♣4, ♥2, ♦2, ♣3, ♠3",
            "139539, ♣4, ♥3, ♦3, ♣2, ♠2",
    })
    public void test(int expectedRank, Card c1, Card c2, Card c3, Card c4, Card c5) {
        Hand cards = new Hand(c1, c2, c3, c4, c5);
        ToIntFunction<Hand> rank = new H_TwoPairRank();
        assertEquals(expectedRank, rank.applyAsInt(cards));
    }
}
