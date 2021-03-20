package org.mazarineblue.horizon.library.client.connection;

import java.io.*;
import java.net.*;

public class TestStreamService extends StreamService {
    public TestStreamService(Socket socket) throws IOException {
        super(socket);
    }

    public String readLine() throws IOException {
        return in.readLine();
    }

    public byte[] readBytes() throws IOException {
        int n = (in.read() << 24) + (in.read() << 16) + (in.read() << 8) + in.read();
        byte[] arr = new byte[n];
        int offset = 0;
        while (offset < n)
            offset += in.read(arr, offset, n - offset);
        return arr;
    }

    public Void writeLines(String[] lines) throws IOException {
        out.write((lines.length >> 24) & 0xFF);
        out.write((lines.length >> 16) & 0xFF);
        out.write((lines.length >> 8) & 0xFF);
        out.write(lines.length & 0xFF);
        for (int i = 0, n = lines.length; i < n; ++i)
            out.write(lines[i]);
        out.flush();
        return null;
    }
}
