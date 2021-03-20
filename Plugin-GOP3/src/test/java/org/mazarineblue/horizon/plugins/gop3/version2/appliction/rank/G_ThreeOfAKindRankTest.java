package org.mazarineblue.horizon.plugins.gop3.version2.appliction.rank;

import org.junit.jupiter.params.*;
import org.junit.jupiter.params.provider.*;
import org.mazarineblue.horizon.plugins.gop3.version2.appliction.rules.rank.*;
import org.mazarineblue.horizon.plugins.gop3.version2.entities.*;

import java.util.function.*;

import static org.junit.jupiter.api.Assertions.*;

public class G_ThreeOfAKindRankTest {
    @ParameterizedTest
    @CsvSource ({
            "3549, ♥A, ♦A, ♣A",
            "273, ♥2, ♦2, ♣2",
    })
    public void test(int expectedRank, Card c1, Card c2, Card c3) {
        Hand cards = new Hand(c1, c2, c3);
        ToIntFunction<Hand> rank = new G_ThreeOfAKindRank();
        assertEquals(expectedRank, rank.applyAsInt(cards));
    }

    @ParameterizedTest
    @CsvSource ({
            "56791, ♥A, ♦A, ♣A, ♠8",
            "56791, ♥A, ♦A, ♠8, ♣A",
            "56791, ♥A, ♠8, ♦A, ♣A",
            "56791, ♠8, ♥A, ♦A, ♣A",
            "4370, ♥2, ♦2, ♣2, ♠3",
            "4370, ♥2, ♦2, ♠3, ♣2",
            "4370, ♥2, ♠3, ♦2, ♣2",
            "4370, ♠3, ♥2, ♦2, ♣2",
    })
    public void test(int expectedRank, Card c1, Card c2, Card c3, Card c4) {
        Hand cards = new Hand(c1, c2, c3, c4);
        ToIntFunction<Hand> rank = new G_ThreeOfAKindRank();
        assertEquals(expectedRank, rank.applyAsInt(cards));
    }
}
