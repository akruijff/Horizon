package org.mazarineblue.horizon.library.client.application.scalars;

import org.junit.jupiter.api.*;
import org.mazarineblue.horizon.library.client.application.entities.*;
import org.mazarineblue.horizon.library.core.*;
import org.mazarineblue.horizon.library.screenshot.*;

import static org.junit.jupiter.api.Assertions.*;

public class DummyScalarTest {
    @Test
    public void scale_screenshot() {
        Scalar scalar = new DummyScalar();
        Screenshot screenshot = new AbstractScreenshot(new InMemoryScreenshotSource(new Size(1, 2)));
        assertSame(screenshot, scalar.scale(screenshot));
    }

    @Test
    public void scale_point() {
        Scalar scalar = new DummyScalar();
        Point point = new Point(2, 3);
        assertSame(point, scalar.scale(point));
    }

    @Test
    public void scale_size() {
        Scalar scalar = new DummyScalar();
        Size size = new Size(3, 4);
        assertSame(size, scalar.scale(size));
    }
}
