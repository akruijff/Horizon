package org.mazarineblue.horizon.client.windows.screenshots.captor;

import com.sun.jna.*;

import java.awt.*;
import java.util.List;
import java.util.*;

public class WindowRectangle extends Structure {
    public int left, top, right, bottom;

    @Override
    protected List<String> getFieldOrder() {
        List<String> order = new ArrayList<>();
        order.add("left");
        order.add("top");
        order.add("right");
        order.add("bottom");
        return order;
    }

    public Rectangle toAwt() {
        return new Rectangle(left, top, right - left, bottom - top);
    }
}
