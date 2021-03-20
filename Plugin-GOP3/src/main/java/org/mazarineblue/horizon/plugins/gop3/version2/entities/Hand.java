package org.mazarineblue.horizon.plugins.gop3.version2.entities;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Hand {
    private Card[] cards;

    public static Hand merge(Hand... sets) {
        return new Hand(Arrays.stream(sets).flatMap(set -> Arrays.stream(set.cards)).toArray(Card[]::new));
    }

    public Hand(Card... cards) {
        this.cards = cards;
    }

    public Hand(int n) {
        cards = new Card[n];
    }

    public void set(int index, Card card) {
        cards[index] = card;
    }

    public int categoryRank(Predicate<Hand>[] rules) {
        return IntStream.range(0, rules.length)
                .filter(i -> rules[i].test(this))
                .findFirst().orElse(-1);
    }

    public int[] suitHistogram() {
        int[] count = new int[4];
        Arrays.stream(cards).mapToInt(Card::suit).forEach(number -> ++count[number]);
        return count;
    }

    public int[] rankHistogram() {
        int[] count = new int[13];
        Arrays.stream(cards).mapToInt(Card::rank).forEach(number -> ++count[number]);
        return count;
    }

    @Override
    public boolean equals(Object obj) {
        return this == obj || obj != null && getClass() == obj.getClass() && equals((Hand) obj);
    }

    private boolean equals(Hand set) {
        return Arrays.equals(cards, set.cards);
    }

    @Override
    public int hashCode() {
        return Arrays.hashCode(cards);
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder(cards.length * 3 - 1);
        builder.append(cards[0]);
        for (int i = 1; i < cards.length; ++i)
            builder.append(" ").append(cards[i]);
        return builder.toString();
    }
}
