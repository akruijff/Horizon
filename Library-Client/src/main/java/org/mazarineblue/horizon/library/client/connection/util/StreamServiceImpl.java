package org.mazarineblue.horizon.library.client.connection.util;

import org.mazarineblue.horizon.library.client.connection.*;

import java.io.*;
import java.net.*;
import java.nio.charset.*;

public class StreamServiceImpl implements StreamService {
    private final Socket socket;
    protected final StringInputStream in;
    protected final StringOutputStream out;

    public StreamServiceImpl(Socket socket) throws IOException {
        this.socket = socket;
        in = new StringInputStream(socket.getInputStream(), StandardCharsets.US_ASCII);
        out = new StringOutputStream(socket.getOutputStream(), StandardCharsets.US_ASCII);
    }

    @Override
    public void writeLine(String line) throws IOException {
        out.write(line.getBytes(StandardCharsets.US_ASCII));
        out.write(0);
        out.flush();
    }

    @Override
    public String readLine() throws IOException {
        return in.readLine();
    }

    @Override
    public String[] readLines() throws IOException {
        int n = readInt();
        String[] arr = new String[n];
        for (int i = 0; i < n; ++i)
            arr[i] = in.readLine();
        return arr;
    }

    private int readInt() throws IOException {
        return (in.read() << 24)
                + (in.read() << 16)
                + (in.read() << 8)
                + in.read();
    }

    @Override
    public void writeBytes(int[] arr) throws IOException {
        writeInt(arr.length);
        for (int i : arr)
            out.write(i);
        out.flush();
    }

    private void writeInt(int n) throws IOException {
        out.write((n >> 24) & 0xFF);
        out.write((n >> 16) & 0xFF);
        out.write((n >> 8) & 0xFF);
        out.write(n & 0xFF);
        out.flush();
    }

    @Override
    public void close() throws IOException {
        socket.close();
    }
}
