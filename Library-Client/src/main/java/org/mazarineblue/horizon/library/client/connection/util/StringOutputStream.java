package org.mazarineblue.horizon.library.client.connection.util;

import java.io.*;
import java.nio.charset.*;

public class StringOutputStream extends FilterOutputStream {
    private final Charset charset;

    public StringOutputStream(OutputStream stream, Charset charset) {
        super(stream);
        this.charset = charset;
    }

    public void write(String s) throws IOException {
        out.write(s.getBytes(charset));
        out.write(0);
    }
}
