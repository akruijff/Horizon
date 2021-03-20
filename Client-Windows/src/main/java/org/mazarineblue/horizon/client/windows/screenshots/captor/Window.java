package org.mazarineblue.horizon.client.windows.screenshots.captor;

import com.sun.jna.*;
import org.mazarineblue.horizon.client.windows.application.exceptions.*;

import java.awt.*;
import java.awt.image.*;
import java.util.List;
import java.util.*;

public class Window {
    public static final int BUFFER_SIZE = 1024;
    private final static User32 instance = Native.loadLibrary("user32", User32.class);

    private final int handle;
    private final Rectangle rectangle;
    private final String title;
    private final boolean isVisible; // test

    public static List<Window> all() {
        final List<Integer> order = getWindowHandles();
        final List<Window> list = getWindowList();
        list.sort(Comparator.comparingInt(o -> order.indexOf(o.handle())));
        return list;
    }

    private static List<Integer> getWindowHandles() {
        final List<Integer> handles = new ArrayList<>();
        int top = instance.GetTopWindow(0);
        while (top != 0) {
            handles.add(top);
            top = instance.GetWindow(top, User32.GW_HWNDNEXT);
        }
        return handles;
    }

    private static List<Window> getWindowList() {
        final List<Window> list = new ArrayList<>();
        instance.EnumWindows((handle, p) -> {
            list.add(new Window(handle));
            return true;
        }, 0);
        return list;
    }

    public static Window get(String title) {
        int handle = instance.FindWindowA(null, title);
        if (handle == 0)
            throw new WindowNotFound(title);
        return new Window(handle);
    }

    public Window(int handle) {
        this.handle = handle;
        this.title = getTitle(handle);
        this.rectangle = getRectangle(handle);
        this.isVisible = instance.IsWindowVisible(handle);
    }

    private String getTitle(int handle) {
        byte[] buffer = new byte[BUFFER_SIZE];
        instance.GetWindowTextA(handle, buffer, buffer.length);
        return Native.toString(buffer);
    }

    private Rectangle getRectangle(int handle) {
        WindowRectangle rectangle = new WindowRectangle();
        instance.GetWindowRect(handle, rectangle);
        return rectangle.toAwt();
    }

    public int handle() {
        return handle;
    }

    public String title() {
        return title;
    }

    public boolean isVisible() {
        return isVisible;
    }

    public int width() {
        return rectangle.width;
    }

    public int height() {
        return rectangle.height;
    }

    public BufferedImage captureScreenshot() {
        try {
            instance.SetForegroundWindow(handle);
            return new Robot().createScreenCapture(rectangle);
        } catch (AWTException e) {
            throw new NoLowLevelInputControlAllowed(e);
        }
    }

    public String toString() {
        int left = rectangle.x;
        int right = rectangle.x + rectangle.width;
        int top = rectangle.y;
        int bottom = rectangle.y + rectangle.height;
        return String.format("(%d,%d)-(%d,%d) : \"%s\" (%d)", left, top, right, bottom, title, handle);
    }
}
