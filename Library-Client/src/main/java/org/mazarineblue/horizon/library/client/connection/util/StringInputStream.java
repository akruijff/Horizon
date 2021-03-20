package org.mazarineblue.horizon.library.client.connection.util;

import java.io.*;
import java.nio.charset.*;

import static java.lang.System.*;

public class StringInputStream extends FilterInputStream {
    private final Charset charset;
    private byte[] arr = new byte[16];

    public StringInputStream(InputStream stream, Charset charset) {
        super(stream);
        this.charset = charset;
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
