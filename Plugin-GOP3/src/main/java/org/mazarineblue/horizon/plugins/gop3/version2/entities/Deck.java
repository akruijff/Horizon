package org.mazarineblue.horizon.plugins.gop3.version2.entities;

import java.util.*;
import java.util.stream.*;

public class Deck {
    private List<Card> cards;

    public Deck() {
        this.cards = IntStream.range(0, 52).mapToObj(Card::new).collect(Collectors.toList());
    }

    public Card[] pop(Picker picker, int n) {
        return IntStream.range(0, n).mapToObj(i -> pop(picker)).toArray(Card[]::new);
    }

    public Card pop(Picker picker) {
        Card card = picker.pick(cards);
        cards.remove(card);
        return card;
    }
}
