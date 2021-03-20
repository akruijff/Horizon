package org.mazarineblue.horizon.library.screenshot;

import org.junit.jupiter.api.*;
import org.mazarineblue.horizon.library.core.*;
import org.mazarineblue.horizon.library.screenshot.util.*;

import java.text.*;

@Disabled
@DisplayName ("Performance testing...")
public class PerformanceTest {
    public static final int N = 1;
    @Test
    @DisplayName ("AbstractScreenshot.find")
    public void find() {
        int width = 1280 >> 1;
        int height = 720 >> 1;
        Screenshot screenshot = create(width, height);
        Screenshot template = create(width >> 1, height >> 1);
        long start = System.nanoTime();
        for (int i = 0; i < N; ++i)
            screenshot.find(template);
        long time = System.nanoTime() - start;
        System.out.println("Single template: " + toString(time / 1_000_000) + "s");
    }

    private Screenshot create(int width, int height) {
        return Screenshot.create(
                new DummySource(width, height)
                        .setPixels(--width, --height, Color.RED.getRGB()));
    }

    private String toString(long ms) {
        return new DecimalFormat("#.###").format(ms / 1000f);
    }
}
