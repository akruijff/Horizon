package org.mazarineblue.horizon.plugins.gop3.version2.appliction.rules.rank;

import java.util.function.*;

public class Y_Ranker implements IntSupplier {
    private final int[] rankHistogram;
    private int rank = 0;
    private int n = 0;

    public Y_Ranker(int[] rankHistogram) {
        this.rankHistogram = rankHistogram;
    }

    public void straightRank() {
        int start = startOfStraight();
        if (start < 9) {
            int end = start + 4;
            for (int i = start; i <= end; ++i)
                consumeHistogramAt(i, 1);
        } else if (start == 9) {
            int end = start + 3;
            for (int i = start; i <= end; ++i)
                consumeHistogramAt(i, 1);
            consumeHistogramAt(0, 1);
        }
    }

    private int startOfStraight() {
        int start = -1, n = 0;
        for (int i = 0; i < 13; ++i)
            if (rankHistogram[i] == 0)
                start = -1;
            else if (start == -1) {
                start = i;
                n = 1;
            } else if (++n == 5)
                break;
        return start;
    }

    public void flushRank() {
        for (int i = 0; i < 13; ++i)
            if (rankHistogram[i] != 0) {
                rank = (rank << 4) + 13 - i;
                if (++n == 5)
                    break;
            }
    }

    public void fourOfAKindRank() {
        for (int i = 0; i < 13; ++i)
            if (rankHistogram[i] == 4) {
                consumeHistogramAt(i, 4);
                break;
            }
    }

    public void threeOfAKindRank() {
        for (int i = 0; i < 13; ++i)
            if (rankHistogram[i] == 3) {
                consumeHistogramAt(i, 3);
                break;
            }
    }

    public void twoPairRank() {
        for (int i = 0; i < 13; ++i)
            if (rankHistogram[i] == 2) {
                consumeHistogramAt(i, 2);
                if (n == 4)
                    break;
            }
    }

    public void pair() {
        for (int i = 0; i < 13; ++i)
            if (rankHistogram[i] == 2) {
                consumeHistogramAt(i, 2);
                break;
            }
    }

    public void remainder() {
        for (int i = 0; i < 13; ++i)
            if (rankHistogram[i] != 0) {
                consumeHistogramAt(i, 1);
                if (n == 5)
                    break;
            }
    }

    private void consumeHistogramAt(int i, int n) {
        for (int j = 0; j < n; ++j)
            rank = (rank << 4) + 13 - i;
        rankHistogram[i] = 0;
        this.n += n;
    }

    @Override
    public int getAsInt() {
        return rank;
    }
}
