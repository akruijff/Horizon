package org.mazarineblue.horizon.server.connection;

import javax.imageio.*;
import java.awt.image.*;
import java.io.*;
import java.net.*;
import java.nio.charset.*;

public class ConnectionService {
    private final Socket socket;
    protected final StringInputStream in;
    protected final StringOutputStream out;

    public ConnectionService(Socket socket) throws IOException {
        this.socket = socket;
        in = new StringInputStream(socket.getInputStream(), StandardCharsets.US_ASCII);
        out = new StringOutputStream(socket.getOutputStream(), StandardCharsets.US_ASCII);
    }

    public String clientName() {
        InetAddress inetAddress = socket.getInetAddress();
        int port = socket.getPort();
        return inetAddress.getHostName() + ":" + port;
    }

    public String readLine() throws IOException {
        return in.readLine();
    }

    public void writeLines(String[] lines) throws IOException {
        int n = lines.length;
        writeInt(n);
        for (String line : lines)
            out.write(line);
        out.flush();
    }

    private void writeInt(int n) throws IOException {
        out.write((n >> 24) & 0xFF);
        out.write((n >> 16) & 0xFF);
        out.write((n >> 8) & 0xFF);
        out.write(n & 0xFF);
        out.flush();
    }

    public BufferedImage readBitmap() throws IOException {
        byte[] arr = readArray();
        return parseBufferedImage(arr);
    }

    private byte[] readArray() throws IOException {
        int n = readInt();
        if (n <= 0)
            throw new IOException("The client indicated no data is send.");
        byte[] arr = new byte[n];
        int offset = 0;
        while (offset < n)
            offset += in.read(arr, offset, n - offset);
        return arr;
    }

    private int readInt() throws IOException {
        return (in.read() << 24)
                + (in.read() << 16)
                + (in.read() << 8)
                + in.read();
    }

    private BufferedImage parseBufferedImage(byte[] arr) throws IOException {
        try (ByteArrayInputStream stream = new ByteArrayInputStream(arr)) {
            return ImageIO.read(stream);
        }
    }
}
