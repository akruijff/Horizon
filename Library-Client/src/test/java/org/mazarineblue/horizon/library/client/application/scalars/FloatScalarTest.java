package org.mazarineblue.horizon.library.client.application.scalars;

import org.junit.jupiter.api.*;
import org.mazarineblue.horizon.library.client.application.entities.*;
import org.mazarineblue.horizon.library.core.*;
import org.mazarineblue.horizon.library.screenshot.*;

import static org.junit.jupiter.api.Assertions.*;

public class FloatScalarTest {
    @Test
    public void scale_screenshot() {
        Scalar scalar = new FloatScalar(2);
        Screenshot original = new AbstractScreenshot(new InMemoryScreenshotSource(new Size(1, 2)));
        Screenshot expected = new AbstractScreenshot(new InMemoryScreenshotSource(new Size(2, 4)));
        assertEquals(expected, scalar.scale(original));
    }

    @Test
    public void scale_point() {
        Scalar scalar = new FloatScalar(2);
        Point original = new Point(2, 3);
        Point expected = new Point(4, 6);
        assertEquals(expected, scalar.scale(original));
    }

    @Test
    public void scale_size() {
        Scalar scalar = new FloatScalar(2);
        Size original = new Size(3, 4);
        Size expected = new Size(6, 8);
        assertEquals(expected, scalar.scale(original));
    }
}
