package org.mazarineblue.horizon.server.plugins;

import org.junit.jupiter.api.*;
import org.mazarineblue.horizon.library.core.Color;
import org.mazarineblue.horizon.library.core.Point;
import org.mazarineblue.horizon.library.core.Rectangle;
import org.mazarineblue.horizon.library.core.*;
import org.mazarineblue.horizon.library.instruction.Stroke;
import org.mazarineblue.horizon.library.instruction.*;
import org.mazarineblue.horizon.library.plugins.*;
import org.mazarineblue.horizon.library.screenshot.*;

import java.awt.*;
import java.awt.event.*;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName ("A MouseListenerPlugin")
public class MouseListenerPluginTest {
    @Test
    @DisplayName ("will return its name")
    public void name() {
        Plugin plugin = new MouseListenerPlugin();
        assertEquals("Mouse Listener", plugin.name());
    }

    @Test
    @DisplayName ("will return its description")
    public void description() {
        Plugin plugin = new MouseListenerPlugin();
        assertEquals("Converts mouse motions to instructions", plugin.description());
    }

    @Test
    @DisplayName ("will return an swipe instruction on a swipe")
    public void swipe() {
        Component source = new Button();
        MouseListenerPlugin plugin = new MouseListenerPlugin();
        plugin.mousePressed(new MouseEvent(source, 1, 0, 0, 200, 100, 1, false, MouseEvent.BUTTON1));
        plugin.mouseReleased(new MouseEvent(source, 1, 0, 0, 100, 200, 1, false, MouseEvent.BUTTON1));
        Instruction[] expected = {Instruction.swipe(new Swipe(new Point(200, 100), new Point(100, 200)))};
        Screenshot screenshot = Screenshot.create(new InMemoryScreenshotSource(1, 1, new int[]{1}));
        Instruction[] actual = plugin.analyse(screenshot);
        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName ("will return no instruction when another action is performed")
    public void other() {
        Component source = new Button();
        MouseListenerPlugin plugin = new MouseListenerPlugin();
        plugin.mousePressed(new MouseEvent(source, 1, 0, 0, 200, 100, 1, false, MouseEvent.BUTTON2));
        plugin.mouseReleased(new MouseEvent(source, 1, 0, 0, 100, 200, 1, false, MouseEvent.BUTTON2));
        Screenshot screenshot = Screenshot.create(new InMemoryScreenshotSource(1, 1, new int[]{1}));
        Instruction[] expected = new Instruction[0];
        Instruction[] actual = plugin.analyse(screenshot);
        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName ("will return draw rectangle instructions")
    public void drawRectangle() {
        Component source = new Button();
        MouseListenerPlugin plugin = new MouseListenerPlugin();
        plugin.mousePressed(new MouseEvent(source, 1, 0, 0, 200, 100, 1, false, MouseEvent.BUTTON3));
        plugin.mouseReleased(new MouseEvent(source, 1, 0, 0, 100, 200, 1, false, MouseEvent.BUTTON3));
        Screenshot screenshot = Screenshot.create(new InMemoryScreenshotSource(1, 1, new int[]{1}));
        Rectangle rectangle = new Rectangle(new Point(100, 100), new Size(100, 100));
        Instruction[] expected = {
                Instruction.draw(),
                Instruction.rectangle(rectangle, new Stroke(5), Color.RED),
                Instruction.done(),
        };
        Instruction[] actual = plugin.analyse(screenshot);
        assertArrayEquals(expected, actual);
    }
}
