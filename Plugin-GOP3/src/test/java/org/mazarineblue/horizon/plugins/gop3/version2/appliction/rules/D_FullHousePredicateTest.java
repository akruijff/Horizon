package org.mazarineblue.horizon.plugins.gop3.version2.appliction.rules;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.*;
import org.junit.jupiter.params.provider.*;
import org.mazarineblue.horizon.plugins.gop3.version2.appliction.rules.predicate.*;
import org.mazarineblue.horizon.plugins.gop3.version2.entities.*;

import java.util.function.*;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName ("Any hand (full house)")
class D_FullHousePredicateTest {
    @Nested
    @DisplayName ("with three cards of one rank and two cards of another rank matches the full house rule")
    class Matches {
        @ParameterizedTest
        @CsvSource({
                "♥A, ♦A, ♣A, ♣8, ♠8, ♥6",
                "♣K, ♠K, ♣K, ♣8, ♠8, ♥6",
        })
        public void test(Card c1, Card c2, Card c3, Card c4, Card c5, Card c6) {
            Hand cards = new Hand(c1, c2, c3, c4, c5, c6);
            Predicate<Hand> rule = new D_FullHousePredicate();
            assertTrue(rule.test(cards));
        }
    }

    @Nested
    @DisplayName ("without three cards of one rank and two cards of another rank does not match the full house rule")
    class NoMatches {
        @ParameterizedTest
        @CsvSource({
                "♥A, ♦K, ♣A, ♣8, ♠8, ♥6",
                "♣K, ♠A, ♣K, ♣8, ♠8, ♥6",
        })
        public void test(Card c1, Card c2, Card c3, Card c4, Card c5, Card c6) {
            Hand cards = new Hand(c1, c2, c3, c4, c5, c6);
            Predicate<Hand>  rule = new D_FullHousePredicate();
            assertFalse(rule.test(cards));
        }
    }
}