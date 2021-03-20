package org.mazarineblue.horizon.plugins.com.my.hc.kingdom.simulator;

import org.mazarineblue.horizon.lib.core.*;
import org.mazarineblue.horizon.lib.screenshot.*;

import java.io.*;
import java.util.*;

import static java.util.Arrays.setAll;

class Images {
    private final Map<String, Screenshot> map = new HashMap<>();

    public Images() {
        map.put("initialisation", create("/initialisation"));
        map.put("loading", create("/loading"));
        map.put("home", create("/home"));
        map.put("map", create("/map"));
    }

    public Screenshot get(String name) {
        return map.get(name);
    }

    private Screenshot create(String name) {
        try (InputStream input = this.getClass().getResourceAsStream(name)) {
            return BufferedImageScreenshot.create(input);
        } catch (IOException e) {
            return createDefaultImage();
        }
    }

    private static Screenshot createDefaultImage() {
        int[] colors = createDefaultColors();
        int w = 400, h = 300;
        int[] arr = new int[w * h];
        setAll(arr, i -> colors[colors.length * (i % w) / w]);
        return Screenshot.create(new InMemoryScreenshotSource(w, h, arr));
    }

    private static int[] createDefaultColors() {
        return new int[]{
                Color.RED.getRGB(),
                Color.PINK.getRGB(),
                Color.ORANGE.getRGB(),
                Color.YELLOW.getRGB(),
                Color.GREEN.getRGB(),
                Color.CYAN.getRGB(),
                Color.BLUE.getRGB(),
                Color.MAGENTA.getRGB(),
                Color.WHITE.getRGB(),
                Color.LIGHT_GRAY.getRGB(),
                Color.GRAY.getRGB(),
                Color.DARK_GRAY.getRGB(),
                Color.BLACK.getRGB(),
        };
    }
}
