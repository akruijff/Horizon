package org.mazarineblue.horizon.plugins.com.my.hc.kingdom.simulator;

import com.google.auto.service.*;
import org.mazarineblue.horizon.lib.instruction.*;
import org.mazarineblue.horizon.lib.plugins.*;
import org.mazarineblue.horizon.lib.screenshot.*;
import org.mazarineblue.horizon.lib.server.*;

import javax.imageio.*;
import java.awt.image.*;
import java.io.*;
import java.time.*;
import java.time.format.*;

@AutoService (Plugin.class)
public class HustleCastlePlugin extends AbstractPlugin {
    private final File dir = new File("screenshots");
    private final Images images = new Images();

    public HustleCastlePlugin() {
        dir.mkdirs();
    }

    @Override
    public String name() {
        return "Hustle Castle";
    }

    @Override
    public Instruction[] analyse(Screenshot screenshot) {
        Device device = new Device(screenshot);
        Scripts scripts = new Scripts(device, images);

        Instruction[] instructions = scripts.waitForLoading();
//        instructions = scripts.playTournament(instructions);
//        instructions = scripts.playPortal(instructions);
        return save(screenshot, instructions);
    }

    private Instruction[] save(Screenshot screenshot, Instruction[] instructions) {
        if (instructions != null)
            return instructions;

        try {
            RenderedImage image = screenshot.image(new BufferedImageScreenshotFactory());
            File file = file("Image_", "yyyy_MM_dd__HH_mm_ss_SSS", ".png");
            ImageIO.write(image, "png", file);
        } catch (IOException e) {
            // This is an best effect try. We can not pass a callback
            // in the constructor nor call a method after calling.
        }
        return new Instruction[0];
    }

    private File file(String pre, String format, String post) {
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(format);
        return new File(dir, pre + formatter.format(now) + post);
    }
}
