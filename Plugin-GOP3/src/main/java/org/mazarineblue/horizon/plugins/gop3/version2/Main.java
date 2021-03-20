package org.mazarineblue.horizon.plugins.gop3.version2;

import org.mazarineblue.horizon.plugins.gop3.version2.appliction.rules.predicate.*;
import org.mazarineblue.horizon.plugins.gop3.version2.entities.*;
import org.mazarineblue.horizon.plugins.gop3.version2.appliction.pickers.*;

import java.util.function.*;

public class Main {
    public static void main(String[] args) {
        Picker picker = new RandomPicker();

        Table table = new Table(8);
        table.drawPlayerCards(picker);
        table.drawFlop(picker);
        table.drawTurn(picker);
        table.drawRiver(picker);
        System.out.println(table);

        Predicate<Hand>[] rules = new Predicate[]{
                new A_RoyalFlushPredicate(),
                new B_StraightFlushPredicate(),
                new C_FourOfAKindPredicate(),
                new D_FullHousePredicate(),
                new E_FlushPredicate(),
                new F_StraightPredicate(),
                new G_ThreeOfAKindPredicate(),
                new H_TwoPairPredicate(),
                new I_OnePairPredicate(),
                new J_HighCardPredicate()};
        Hand[] playersCards = table.playerCards();
        for (int i = 0; i < playersCards.length; ++i)
            System.out.println("Player " + (i + 1) + ": " + playersCards[i].categoryRank(rules) + " - " + playersCards[i]);
    }
}
