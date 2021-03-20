package org.mazarineblue.horizon.plugins.gop3.version2.entities;

import java.util.*;
import java.util.stream.*;

public class Table {
    private final Deck deck = new Deck();
    private final Hand board;
    private final Hand[] players;

    public Table(int n) {
        board = new Hand(5);
        players = IntStream.range(0, n).mapToObj(i -> new Hand(2)).toArray(Hand[]::new);
    }

    public void drawPlayerCards(Picker picker) {
        for (Hand player : players) {
            player.set(0, deck.pop(picker));
            player.set(1, deck.pop(picker));
        }
    }

    public void drawFlop(Picker picker) {
        board.set(0, deck.pop(picker));
        board.set(1, deck.pop(picker));
        board.set(2, deck.pop(picker));
    }

    public void drawTurn(Picker picker) {
        board.set(3, deck.pop(picker));
    }

    public void drawRiver(Picker picker) {
        board.set(4, deck.pop(picker));
    }

    public Hand[] playerCards() {
        return Arrays.stream(players).map(set -> Hand.merge(board, set)).toArray(Hand[]::new);
    }

    @Override
    public boolean equals(Object obj) {
        return this == obj || obj != null && getClass() == obj.getClass() && equals((Table) obj);
    }

    private boolean equals(Table table) {
        return Objects.equals(deck, table.deck)
                && Objects.equals(board, table.board)
                && Arrays.equals(players, table.players);
    }

    @Override
    public int hashCode() {
        int result = Objects.hash(deck, board);
        result = 31 * result + Arrays.hashCode(players);
        return result;
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder(3 * players.length + 18);
        builder.append("Cards: ").append(board).append(" ||");
        for (Hand p : players)
            builder.append(" (").append(p).append(")");
        return builder.toString();
    }
}
