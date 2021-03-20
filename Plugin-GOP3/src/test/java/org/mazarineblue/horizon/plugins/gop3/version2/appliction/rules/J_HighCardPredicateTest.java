package org.mazarineblue.horizon.plugins.gop3.version2.appliction.rules;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.*;
import org.junit.jupiter.params.provider.*;
import org.mazarineblue.horizon.plugins.gop3.version2.appliction.rules.predicate.*;
import org.mazarineblue.horizon.plugins.gop3.version2.entities.*;

import java.util.function.*;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName ("Any hand (high card) matches the high card rule")
class J_HighCardPredicateTest {
    @ParameterizedTest
    @ValueSource (strings = {"♥A", "♦K", "♦2", "♣3"})
    public void test(Card c1) {
        Hand cards = new Hand(c1);
        Predicate<Hand> rule = new J_HighCardPredicate();
        assertTrue(rule.test(cards));
    }
}