package org.mazarineblue.horizon.server.connection;

import java.io.*;
import java.nio.charset.*;

import static java.lang.System.*;

class StringInputStream extends FilterInputStream {
    private final Charset charset;
    private byte[] arr;

    public StringInputStream(InputStream in, Charset charset) {
        this(in, charset, 16);
    }

    public StringInputStream(InputStream in, Charset charset, int capacity) {
        super(in);
        this.charset = charset;
        this.arr = new byte[capacity];
    }

    public String readLine() throws IOException {
        int length = 0;
        while (true) {
            int c = in.read();
            if (c == 0)
                return new String(arr, 0, length, charset);
            arr[length] = (byte) c;
            if (isFull(++length))
                doubleCapacity();
        }
    }

    private boolean isFull(int length) {
        return length == arr.length;
    }

    private void doubleCapacity() {
        byte[] dst = new byte[arr.length << 1];
        arraycopy(arr, 0, dst, 0, arr.length);
        arr = dst;
    }
}
