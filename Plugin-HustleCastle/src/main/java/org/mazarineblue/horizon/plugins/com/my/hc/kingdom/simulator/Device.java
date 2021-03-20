package org.mazarineblue.horizon.plugins.com.my.hc.kingdom.simulator;

import org.mazarineblue.horizon.lib.core.*;
import org.mazarineblue.horizon.lib.instruction.*;
import org.mazarineblue.horizon.lib.screenshot.*;

import java.util.*;

class Device {
    private final Screenshot screenshot;

    public Device(Screenshot screenshot) {
        this.screenshot = screenshot;
    }

    public boolean isOn(Screenshot template) {
        return !screenshot.find(template).isEmpty();
    }

    public Instruction[] clickOn(Screenshot template) {
        List<Point> points = screenshot.find(template);
        for (Point p : points) {
            Point q = new Rectangle(p, template.size())
                    .reduce(25)
                    .pickRandomPoint();
            return new Instruction[]{Instruction.tap(q)};
        }
        return new Instruction[0];
    }
}
