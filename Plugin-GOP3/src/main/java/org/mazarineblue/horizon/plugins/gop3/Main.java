package org.mazarineblue.horizon.plugins.gop3;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        int n = 7;
        final long states = numberOfStates(n);
        int count = 0;
        System.out.println("Number of cards: " + n);
        System.out.println("States: " + states);

        long start = System.nanoTime();
        int seconds = 0;
        List<byte[]> list = new ArrayList<>();
        while (count != states) {
            list.add(split(count, n));
            ++count;

            long t = System.nanoTime() - start;
            if (t > 1_000_000_000) {
                start += 1_000_000_000;
                ++seconds;

                int estimate = Math.toIntExact(states / count * seconds);
                int sec = estimate % 60;
                int min = estimate / 60;
                int hours = min / 60;
                min %= 30;
                int days = hours / 24;
                hours %= 24;
                int years = days / 365;
                days %= 365;

                System.out.print("Done: " + count + " in " + seconds + " seconds");
                System.out.println(", expected time: " + years + " years " + days + " days "
                        + hours + " hours " + min + " minutes and " + sec + " seconds");
            }
        }

        long t = System.nanoTime() - start;
        System.out.println(seconds + " : " + t);
    }

    private static long numberOfStates(int numberOfCards) {
        int n = 52;
        long max = 1;
        for (int i = 0; i < numberOfCards; ++i) {
            max *= n;
            --n;
        }
        return max;
    }

    private static byte[] split(int max, int n) {
        byte[] arr = new byte[n];
        int deckCards = 52;
        for (int i = 0; i < n; ++i) {
            arr[i] = (byte) (max % deckCards);
            max /= deckCards;
            --deckCards;
        }
        return arr;
    }
}
