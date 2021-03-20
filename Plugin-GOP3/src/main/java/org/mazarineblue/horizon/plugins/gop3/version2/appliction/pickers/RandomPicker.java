package org.mazarineblue.horizon.plugins.gop3.version2.appliction.pickers;

import org.mazarineblue.horizon.plugins.gop3.version2.entities.*;

import java.util.*;

public class RandomPicker implements Picker {
    private final Random random = new Random();

    @Override
    public Card pick(List<Card> cards) {
        int n = cards.size();
        int i = random.nextInt(n);
        return cards.get(i);
    }
}
