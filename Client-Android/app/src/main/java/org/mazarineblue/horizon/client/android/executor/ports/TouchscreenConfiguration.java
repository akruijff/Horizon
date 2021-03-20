package org.mazarineblue.horizon.client.android.executor.ports;

import android.view.*;

public interface TouchscreenConfiguration {
    int defaultDuration();

    int tapDuration();

    int longPressDuration();

    static TouchscreenConfiguration defaultInstance() {
        return new TouchscreenConfiguration() {
            @Override
            public int defaultDuration() {
                return 400;
            }

            @Override
            public int tapDuration() {
                return ViewConfiguration.getTapTimeout();
            }

            @Override
            public int longPressDuration() {
                return ViewConfiguration.getDoubleTapTimeout() * 2;
            }
        };
    }
}
