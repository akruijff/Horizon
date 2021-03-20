package org.mazarineblue.horizon.server.plugins;

import org.junit.jupiter.api.*;
import org.mazarineblue.horizon.library.instruction.*;
import org.mazarineblue.horizon.library.plugins.*;
import org.mazarineblue.horizon.library.screenshot.*;

import java.util.*;
import java.util.regex.*;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName ("A SaveScreenshotPlugin")
public class SaveScreenshotPluginTest {
    @Test
    @DisplayName ("will return its name")
    public void name() {
        Plugin plugin = new SaveScreenshotPlugin(new MemoryFilesystem());
        assertEquals("Save Screenshots", plugin.name());
    }

    @Test
    @DisplayName ("will return its description")
    public void description() {
        Plugin plugin = new SaveScreenshotPlugin(new MemoryFilesystem());
        assertEquals("Takes screenshots and saves them as images to the disk", plugin.description());
    }

    @Test
    @DisplayName ("will return no instructions")
    public void noInstructions() {
        Plugin plugin = new SaveScreenshotPlugin(new MemoryFilesystem());
        Screenshot screenshot = Screenshot.create(new InMemoryScreenshotSource(1, 1, new int[]{1}));
        Instruction[] instructions = plugin.analyse(screenshot);
        assertArrayEquals(new Instruction[0], instructions);
    }

    @Test
    @DisplayName ("will save the screenshot")
    public void saveScreenshot() {
        MemoryFilesystem filesystem = new MemoryFilesystem();
        Plugin plugin = new SaveScreenshotPlugin(filesystem);
        Screenshot screenshot = Screenshot.create(new InMemoryScreenshotSource(1, 1, new int[]{1}));
        plugin.analyse(screenshot);

        Pattern pattern = Pattern.compile("^Image_\\d{4}_\\d{2}_\\d{2}__\\d{2}_\\d{2}_\\d{2}_\\d{3}.png$");
        List<String> list = filesystem.list();
        assertEquals(1, list.size());
        assertTrue(pattern.matcher(list.get(0)).find());
    }
}
