package org.mazarineblue.horizon.server.plugins;

import com.google.auto.service.*;
import org.mazarineblue.horizon.library.instruction.*;
import org.mazarineblue.horizon.library.plugins.*;
import org.mazarineblue.horizon.library.screenshot.*;

import java.time.*;
import java.time.format.*;

@AutoService (Plugin.class)
public class SaveScreenshotPlugin extends AbstractPlugin {
    private final Filesystem filesystem;

    public SaveScreenshotPlugin() {
        this(new DiskFilesystem());
    }

    public SaveScreenshotPlugin(Filesystem filesystem) {
        this.filesystem = filesystem;
        filesystem.init();
    }

    @Override
    public String name() {
        return "Save Screenshots";
    }

    @Override
    public String description() {
        return "Takes screenshots and saves them as images to the disk";
    }

    @Override
    public Instruction[] analyse(Screenshot screenshot) {
        String filename = filename("Image_", "yyyy_MM_dd__HH_mm_ss_SSS", ".png");
        filesystem.save(filename, screenshot);
        return new Instruction[0];
    }

    private String filename(String pre, String format, String post) {
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(format);
        return pre + formatter.format(now) + post;
    }
}
