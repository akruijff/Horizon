package org.mazarineblue.horizon.plugins.gop3.version2.appliction.rules;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.*;
import org.junit.jupiter.params.provider.*;
import org.mazarineblue.horizon.plugins.gop3.version2.appliction.rules.predicate.*;
import org.mazarineblue.horizon.plugins.gop3.version2.entities.*;

import java.util.function.*;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName ("Any hand (straight)")
class F_StraightPredicateTest {
    @Nested
    @DisplayName ("with five cards of sequential rank matches straight rule")
    class Matches {
        @ParameterizedTest
        @CsvSource({
                "♥K, ♦A, ♦Q, ♣J, ♦10, ♣8",
                "♥5, ♦4, ♦3, ♣A, ♦2 , ♣8",
        })
        public void test(Card c1, Card c2, Card c3, Card c4, Card c5, Card c6) {
            Hand cards = new Hand(c1, c2, c3, c4, c5, c6);
            Predicate<Hand> rule = new F_StraightPredicate();
            assertTrue(rule.test(cards));
        }
    }

    @Nested
    @DisplayName ("without five cards of sequential rank does not match straight rule")
    class NoMatches {
        @ParameterizedTest
        @CsvSource({
                "♥A, ♦K, ♦8, ♣J, ♦10, ♣8",
                "♥5, ♦4, ♦8, ♣2, ♦A , ♣8",
        })
        public void test(Card c1, Card c2, Card c3, Card c4, Card c5, Card c6) {
            Hand cards = new Hand(c1, c2, c3, c4, c5, c6);
            Predicate<Hand>  rule = new F_StraightPredicate();
            assertFalse(rule.test(cards));
        }
    }
}