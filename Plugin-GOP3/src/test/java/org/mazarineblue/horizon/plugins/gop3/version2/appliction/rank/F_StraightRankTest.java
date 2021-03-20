package org.mazarineblue.horizon.plugins.gop3.version2.appliction.rank;

import org.junit.jupiter.params.*;
import org.junit.jupiter.params.provider.*;
import org.mazarineblue.horizon.plugins.gop3.version2.appliction.rules.rank.*;
import org.mazarineblue.horizon.plugins.gop3.version2.entities.*;

import java.util.function.*;

import static org.junit.jupiter.api.Assertions.*;

public class F_StraightRankTest {
    @ParameterizedTest
    @CsvSource ({
            "904105, ♥K, ♦A, ♦Q, ♣J, ♦10",
            "904105, ♦10, ♣J, ♦Q, ♦A, ♥K",
            "869153, ♥5, ♦4, ♦3, ♣A, ♦2",
            "869153, ♦2, ♣A, ♦3, ♦4, ♥5",
    })
    public void test(int expectedRank, Card c1, Card c2, Card c3, Card c4, Card c5) {
        Hand cards = new Hand(c1, c2, c3, c4, c5);
        ToIntFunction<Hand> rank = new F_StraightRank();
        assertEquals(expectedRank, rank.applyAsInt(cards));
    }

    @ParameterizedTest
    @CsvSource ({
            "904105, ♥K, ♦A, ♦Q, ♣J, ♦10, ♣7 ",
            "904105, ♥K, ♦A, ♦Q, ♣J, ♦10, ♣8 ",
            "904105, ♥K, ♦A, ♦Q, ♣J, ♣8 , ♦10",
            "904105, ♥K, ♦A, ♦Q, ♣8, ♣J , ♦10",
            "904105, ♥K, ♦A, ♣8, ♦Q, ♣J , ♦10",
            "904105, ♥K, ♣8, ♦A, ♦Q, ♣J , ♦10",
            "904105, ♣8, ♥K, ♦A, ♦Q, ♣J , ♦10",
            "881714, ♥5, ♦4, ♦3, ♣A, ♦2 , ♣7 ",
            "881714, ♥5, ♦4, ♦3, ♣A, ♦2 , ♣8 ",
            "881714, ♥5, ♦4, ♦3, ♣A, ♣8 , ♦2 ",
            "881714, ♥5, ♦4, ♦3, ♣8, ♣A , ♦2 ",
            "881714, ♥5, ♦4, ♣8, ♦3, ♣A , ♦2 ",
            "881714, ♥5, ♣8, ♦4, ♦3, ♣A , ♦2 ",
            "881714, ♣8, ♥5, ♦4, ♦3, ♣A , ♦2 ",
    })
    public void test(int expectedRank, Card c1, Card c2, Card c3, Card c4, Card c5, Card c6) {
        Hand cards = new Hand(c1, c2, c3, c4, c5, c6);
        ToIntFunction<Hand> rank = new F_StraightRank();
        assertEquals(expectedRank, rank.applyAsInt(cards));
    }
}
