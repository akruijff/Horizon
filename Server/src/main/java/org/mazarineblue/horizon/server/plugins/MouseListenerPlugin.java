package org.mazarineblue.horizon.server.plugins;

import com.google.auto.service.*;
import org.mazarineblue.horizon.library.core.*;
import org.mazarineblue.horizon.library.instruction.*;
import org.mazarineblue.horizon.library.plugins.*;
import org.mazarineblue.horizon.library.screenshot.*;

import java.awt.event.*;
import java.util.*;

@AutoService (Plugin.class)
public class MouseListenerPlugin extends AbstractPlugin implements MouseListener, MouseWheelListener {
    private final List<Instruction> list = new ArrayList<>();
    private MouseEvent start = null;

    @Override
    public String name() {
        return "Mouse Listener";
    }

    @Override
    public String description() {
        return "Converts mouse motions to instructions";
    }

    @SuppressWarnings ("ToArrayCallWithZeroLengthArrayArgument")
    @Override
    public Instruction[] analyse(Screenshot screenshot) {
        Instruction[] arr = list.toArray(new Instruction[list.size()]);
        list.clear();
        return arr;
    }

    @Override
    public void mousePressed(MouseEvent e) {
        start = e;
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        Point start = new Point(this.start.getX(), this.start.getY());
        Point end = new Point(e.getX(), e.getY());
        this.start = null;
        if (e.getButton() == MouseEvent.BUTTON1) {
            Instruction instruction = e.getClickCount() > 1 ? Instruction.longPress(end)
                    : squaredDistanceTo(start, end) > 25 ? Instruction.swipe(new Swipe(start, end))
                    : Instruction.tap(end);
            list.add(instruction);
        } else if (e.getButton() == MouseEvent.BUTTON3) {
            list.add(Instruction.draw());
            list.add(Instruction.rectangle(
                    new Rectangle(start, end),
                    new Stroke(5),
                    Color.RED));
            list.add(Instruction.done());
        }
    }

    private int squaredDistanceTo(Point start, Point end) {
        int dx = start.x() - end.x();
        int dy = start.y() - end.y();
        return dx * dx + dy * dy;
    }

    @Override
    public void mouseWheelMoved(MouseWheelEvent e) {
        Point start = new Point(this.start.getX(), this.start.getY());

        int notches = e.getWheelRotation();
        if (notches < 0)
            zoomIn(notches);
        else
            zoomOut(notches);
//            Point start1;
//            Point end1;
//            Point start2;
//            Point end2;
//            Swipe first = new Swipe(start1, end1);
//            Swipe second = new Swipe(start2, end2);
//            Instruction instruction = Instruction.pinch(first, second);
//            list.add(instruction);
        throw new UnsupportedOperationException();
    }

    private void zoomIn(int notches) {
    }

    private void zoomOut(int notches) {
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        // Nothing to do with this information
    }

    @Override
    public void mouseEntered(MouseEvent e) {
        // Nothing to do with this information
    }

    @Override
    public void mouseExited(MouseEvent e) {
        // Nothing to do with this information
    }
}
