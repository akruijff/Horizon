package org.mazarineblue.horizon.plugins.gop3.version2.entities;

import java.util.*;

public class Card implements Comparable<Card>{
    private final int card;

    public Card(String card) {
        this.card = toId(card);
    }

    public Card(int card) {
        this.card = card;
    }

    public int rank() {
        return card % 13;
    }

    public int suit() {
        return card / 13;
    }

    @Override
    public int compareTo(Card other) {
        return other.rank() - this.rank();
    }

    @Override
    public boolean equals(Object obj) {
        return this == obj || obj != null && getClass() == obj.getClass() && equals((Card) obj);
    }

    private boolean equals(Card other) {
        return this.card == other.card;
    }

    @Override
    public int hashCode() {
        return Objects.hash(card);
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder(2);
        switch (suit()) {
            case 0 -> builder.append("♥");
            case 1 -> builder.append("♦");
            case 2 -> builder.append("♣");
            case 3 -> builder.append("♠");
        }
        switch (rank()) {
            case 0 -> builder.append("A");
            case 1 -> builder.append("K");
            case 2 -> builder.append("Q");
            case 3 -> builder.append("J");
            case 4 -> builder.append("10");
            case 5 -> builder.append("9");
            case 6 -> builder.append("8");
            case 7 -> builder.append("7");
            case 8 -> builder.append("6");
            case 9 -> builder.append("5");
            case 10 -> builder.append("4");
            case 11 -> builder.append("3");
            case 12 -> builder.append("2");
        }
        return builder.toString();
    }

    public static int toId(String card) {
        int id = 0;
        String suit = card.substring(0, 3);
        String rank = card.substring(3);
        switch (suit) {
            case "♥" -> id = 0 * 13;
            case "♦" -> id = 1 * 13;
            case "♣" -> id = 2 * 13;
            case "♠" -> id = 3 * 13;
            default -> throw new IllegalStateException("Unexpected value: " + suit);
        }
        switch (rank) {
            case "A" -> id += 0;
            case "K" -> id += 1;
            case "Q" -> id += 2;
            case "J" -> id += 3;
            case "10" -> id += 4;
            case "9" -> id += 5;
            case "8" -> id += 6;
            case "7" -> id += 7;
            case "6" -> id += 8;
            case "5" -> id += 9;
            case "4" -> id += 10;
            case "3" -> id += 11;
            case "2" -> id += 12;
            default -> throw new IllegalStateException("Unexpected value: " + rank);
        }
        return id;
    }
}
