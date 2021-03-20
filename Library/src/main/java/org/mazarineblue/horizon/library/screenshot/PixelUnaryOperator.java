package org.mazarineblue.horizon.library.screenshot;

import java.util.*;

public interface PixelUnaryOperator {
    int apply(int i, int pixel);

    default PixelUnaryOperator compose(PixelUnaryOperator before) {
        Objects.requireNonNull(before);
        return (i, v) -> apply(i, before.apply(i, v));
    }

    default PixelUnaryOperator andThen(PixelUnaryOperator after) {
        Objects.requireNonNull(after);
        return (i, t) -> after.apply(i, apply(i, t));
    }

    static PixelUnaryOperator identity() {
        return (i, t) -> t;
    }
}
