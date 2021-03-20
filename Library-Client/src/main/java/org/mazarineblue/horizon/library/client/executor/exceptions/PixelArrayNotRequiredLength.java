package org.mazarineblue.horizon.library.client.executor.exceptions;

public class PixelArrayNotRequiredLength extends RuntimeException {
    public PixelArrayNotRequiredLength(int length) {
        super("Pixel array must be of " + length + " length");
    }
}
