package org.mazarineblue.horizon.plugins.gop3.version2.appliction.rules;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.*;
import org.junit.jupiter.params.provider.*;
import org.mazarineblue.horizon.plugins.gop3.version2.appliction.rules.predicate.*;
import org.mazarineblue.horizon.plugins.gop3.version2.entities.*;

import java.util.function.*;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName ("Any hand (four of a kind)")
class C_FourOfAKindPredicateTest {
    @Nested
    @DisplayName ("with four cards of one rank matches the pair rule")
    class Matches {
        @ParameterizedTest
        @CsvSource({
                "♥A, ♦A, ♣A, ♠A, ♣3",
                "♣K, ♠K, ♣K, ♠K, ♣3",
        })
        public void test(Card c1, Card c2, Card c3, Card c4) {
            Hand cards = new Hand(c1, c2, c3, c4);
            Predicate<Hand> rule = new C_FourOfAKindPredicate();
            assertTrue(rule.test(cards));
        }
    }

    @Nested
    @DisplayName ("without four cards of one rank does not match the pair rule")
    class NoMatches {
        @ParameterizedTest
        @CsvSource({
                "♥A, ♦A, ♣A, ♣8, ♣3",
                "♣A, ♠A, ♣K, ♣8, ♣3",
        })
        public void test(Card c1, Card c2, Card c3, Card c4) {
            Hand cards = new Hand(c1, c2, c3, c4);
            Predicate<Hand>  rule = new C_FourOfAKindPredicate();
            assertFalse(rule.test(cards));
        }
    }
}