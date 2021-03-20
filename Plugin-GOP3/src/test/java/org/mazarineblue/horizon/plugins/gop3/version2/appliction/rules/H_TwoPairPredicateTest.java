package org.mazarineblue.horizon.plugins.gop3.version2.appliction.rules;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.*;
import org.junit.jupiter.params.provider.*;
import org.mazarineblue.horizon.plugins.gop3.version2.appliction.rules.predicate.*;
import org.mazarineblue.horizon.plugins.gop3.version2.entities.*;

import java.util.function.*;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName ("Any hand (two pairs)")
public class H_TwoPairPredicateTest {
    @Nested
    @DisplayName ("with two cards of one rank and two cards of another rank matches the two pair rule")
    class Matches {
        @ParameterizedTest
        @CsvSource ({
                "♥A, ♦A, ♣8, ♠8, ♣7",
                "♥K, ♦K, ♣7, ♠7, ♣8",
        })
        public void test(Card c1, Card c2, Card c3, Card c4, Card c5) {
            Hand cards = new Hand(c1, c2, c3, c4, c5);
            Predicate<Hand> rule = new H_TwoPairPredicate();
            assertTrue(rule.test(cards));
        }
    }

    @Nested
    @DisplayName ("without two cards of one rank and two cards of another rank does not match the pair rule")
    class NoMatches {
        @ParameterizedTest
        @CsvSource({
                "♥A, ♦K, ♣8, ♠7, ♣5",
                "♥A, ♦A, ♣8, ♠7, ♣5",
                "♥K, ♦K, ♣K, ♠7, ♣5",
        })
        public void test(Card c1, Card c2, Card c3, Card c4, Card c5) {
            Hand cards = new Hand(c1, c2, c3, c4, c5);
            Predicate<Hand>  rule = new H_TwoPairPredicate();
            assertFalse(rule.test(cards));
        }
    }
}
