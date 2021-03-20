package org.mazarineblue.horizon.plugins.gop3.version2.appliction.rules;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.*;
import org.junit.jupiter.params.provider.*;
import org.mazarineblue.horizon.plugins.gop3.version2.appliction.rules.predicate.*;
import org.mazarineblue.horizon.plugins.gop3.version2.entities.*;

import java.util.function.*;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName ("Any hand (pair)")
class I_OnePairPredicateTest {
    @Nested
    @DisplayName ("with two cards of one rank matches the pair rule")
    class Matches {
        @ParameterizedTest
        @CsvSource({
                "♥A, ♦A, ♣8",
                "♣K, ♠K, ♣8",
        })
        public void test(Card c1, Card c2, Card c3) {
            Hand cards = new Hand(c1, c2, c3);
            Predicate<Hand> rule = new I_OnePairPredicate();
            assertTrue(rule.test(cards));
        }
    }

    @Nested
    @DisplayName ("without two cards of one rank does not match the pair rule")
    class NoMatches {
        @ParameterizedTest
        @CsvSource({
                "♥A, ♦K, ♣8",
                "♣A, ♠K, ♣8",
        })
        public void test(Card c1, Card c2, Card c3) {
            Hand cards = new Hand(c1, c2, c3);
            Predicate<Hand>  rule = new I_OnePairPredicate();
            assertFalse(rule.test(cards));
        }
    }
}