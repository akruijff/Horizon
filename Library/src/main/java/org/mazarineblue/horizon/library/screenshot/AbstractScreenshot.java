package org.mazarineblue.horizon.library.screenshot;

import org.mazarineblue.horizon.library.core.*;

import java.util.ArrayList;
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

import static java.util.Arrays.*;

public class AbstractScreenshot implements Screenshot {
    private final int[] pixels;
    private final Point position;
    private final Size size;

    private static int[] pixels(Screenshot other) {
        return other instanceof AbstractScreenshot
                ? ((AbstractScreenshot) other).pixels
                : other.allPixels();
    }

    public AbstractScreenshot(Source source) {
        this(source.position(), source.size(), source.pixels());
    }

    private AbstractScreenshot(Point position, Size size, int[] pixels) {
        this.pixels = pixels;
        this.position = position;
        this.size = size;
    }

    @Override
    public Rectangle view() {
        return new Rectangle(position, size);
    }

    @Override
    public Point position() {
        return position;
    }

    @Override
    public Size size() {
        return size;
    }

    @Override
    public int pixel(Point p) {
        return pixels[p.index(size)];
    }

    @Override
    public int[] allPixels() {
        return pixels.clone();
    }

    @Override
    public IntStream pixels() {
        return stream(pixels);
    }

    @Override
    public <T> T image(Factory<T> factory) {
        return factory.create(size.width(), size.height(), pixels.clone());
    }

    @Override
    public Screenshot scale(Size newSize, Scaling strategy) {
        return strategy.scale(this, newSize);
    }

    @Override
    public Screenshot clip(Rectangle view) {
        Rectangle other = new Rectangle(position, size);
        if (!view.isWithin(other))
            throw new IllegalArgumentException();
        if (view.size().equals(size))
            return this;
        return new AbstractScreenshot(view.position(), view.size(), copyPixels(view));
    }

    private int[] copyPixels(Rectangle rect) {
        int x = rect.position().x() - position.x(), y = rect.position().y() - position.y();
        int offset = y * this.size.width() + x;
        int width = rect.size().width(), height = rect.size().height();
        int[] dst = new int[width * height];
        for (int i = 0; i < height; ++i)
            System.arraycopy(pixels, i * this.size.width() + offset,
                    dst, i * width,
                    width);
        return dst;
    }

    @Override
    public Screenshot edit(PixelUnaryOperator generator) {
        return createScreenshot(i -> generator.apply(i, pixels[i]));
    }

    @Override
    public Screenshot combine(Screenshot other, PixelBinaryOperator generator) {
        if (!size.equals(other.size()))
            throw new IllegalArgumentException("Dimension of both bounds must be the same.");
        int[] otherPixels = pixels(other);
        return createScreenshot(i -> generator.apply(i, pixels[i], otherPixels[i]));
    }

    private Screenshot createScreenshot(IntUnaryOperator generator) {
        int[] copy = new int[pixels.length];
        Arrays.setAll(copy, generator);
        return new AbstractScreenshot(position, size, copy);
    }

    @Override
    public List<Point> find(Screenshot template) {
        int[] lowerPixels = template.allPixels();
        int[] upperPixels = template.allPixels();
        for (int i = 0, n = lowerPixels.length; i < n; ++i)
            if ((lowerPixels[i] >> 24 & 0xFF) == 0) {
                lowerPixels[i] = 0x00000000;
                upperPixels[i] = 0xFFFFFFFF;
            }
        return find(
                new AbstractScreenshot(template.position(), template.size(), lowerPixels),
                new AbstractScreenshot(template.position(), template.size(), upperPixels));
    }

    @Override
    public List<Point> find(Screenshot lowerBounds, Screenshot upperBounds) {
        // Improving readability comes with a performance penalty at this point.
        int w = lowerBounds.size().width(), h = lowerBounds.size().height();
        if (w != upperBounds.size().width() || h != upperBounds.size().height())
            throw new IllegalArgumentException("Dimension of both bounds must be the same.");
        return find(pixels(lowerBounds), pixels(upperBounds), w, h);
    }

    private List<Point> find(int[] lowerPixels, int[] upperPixels, int w, int h) {
        // Improving readability comes with a performance penalty at this point.
        List<Point> result = new ArrayList<>();
        int offset = 0, n = size().width() - w + 1, m = size().height() - h + 1;
        for (int y = 0; y < m; ++y, offset += w - 1)
            for (int x = 0; x < n; ++x, ++offset)
                if (isMatchFound(lowerPixels, upperPixels, w, h, offset))
                    result.add(new Point(x, y));
        return result;
    }

    private boolean isMatchFound(int[] lowerPixels, int[] upperPixels, int w, int h, int offset) {
        // This improved readability and performance, due to jump to the end of the function.
        int width = size().width();
        for (int j = 0; j < h; ++j)
            for (int i = 0; i < w; ++i) {
                int[] a = new int[] {
                        lowerPixels[j * w + i] >> 24 & 0xFF,
                        pixels[offset + j * width + i] >> 24 & 0xFF,
                        upperPixels[j * w + i] >> 24 & 0xFF,
                };
                int[] r = new int[] {
                        lowerPixels[j * w + i] >> 16 & 0xFF,
                        pixels[offset + j * width + i] >> 16 & 0xFF,
                        upperPixels[j * w + i] >> 16 & 0xFF,
                };
                int[] g = new int[] {
                        lowerPixels[j * w + i] >> 8 & 0xFF,
                        pixels[offset + j * width + i] >> 8 & 0xFF,
                        upperPixels[j * w + i] >> 8 & 0xFF,
                };
                int[] b = new int[] {
                        lowerPixels[j * w + i] >> 0 & 0xFF,
                        pixels[offset + j * width + i] >> 0 & 0xFF,
                        upperPixels[j * w + i] >> 0 & 0xFF,
                };
                if (a[0] <= a[1] && a[1] <= a[2]
                        && r[0] <= r[1] && r[1] <= r[2]
                        && g[0] <= g[1] && g[1] <= g[2]
                        && b[0] <= b[1] && b[1] <= b[2])
                    continue;
                else
                    return false;
            }
        return true;
    }

    @Override
    public boolean equals(Object obj) {
        return this == obj || obj != null && getClass() == obj.getClass() && equals(((AbstractScreenshot) obj));
    }

    private boolean equals(AbstractScreenshot other) {
        return position.equals(other.position) && size.equals(other.size) && Arrays.equals(this.pixels, other.pixels);
    }

    @Override
    public int hashCode() {
        int result = Objects.hash(position, size);
        result = 31 * result + Arrays.hashCode(pixels);
        return result;
    }

    @Override
    public String toString() {
        return new Rectangle(position, size).toString();
    }
}
