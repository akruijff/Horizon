package org.mazarineblue.horizon.plugins.gop3.version2.appliction.rules;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.*;
import org.junit.jupiter.params.provider.*;
import org.mazarineblue.horizon.plugins.gop3.version2.appliction.rules.predicate.*;
import org.mazarineblue.horizon.plugins.gop3.version2.entities.*;

import java.util.function.*;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName ("Any hand (flush)")
class E_FlushPredicateTest {
    @Nested
    @DisplayName ("with five cards all of the same suit matches the pair rule")
    class Matches {
        @ParameterizedTest
        @CsvSource({
                "♥A, ♥K, ♥Q, ♥J, ♥9, ♣2",
                "♦A, ♦K, ♦Q, ♦J, ♦9, ♣2",
        })
        public void test(Card c1, Card c2, Card c3, Card c4, Card c5, Card c6) {
            Hand cards = new Hand(c1, c2, c3, c4, c5, c6);
            Predicate<Hand> rule = new E_FlushPredicate();
            assertTrue(rule.test(cards));
        }
    }

    @Nested
    @DisplayName ("without five cards all of the same suit does not match the pair rule")
    class NoMatches {
        @ParameterizedTest
        @CsvSource({
                "♥A, ♥K, ♥Q, ♥J, ♣9, ♣2",
                "♦A, ♦K, ♦Q, ♦J, ♣9, ♣2",
        })
        public void test(Card c1, Card c2, Card c3, Card c4, Card c5, Card c6) {
            Hand cards = new Hand(c1, c2, c3, c4, c5, c6);
            Predicate<Hand>  rule = new E_FlushPredicate();
            assertFalse(rule.test(cards));
        }
    }
}