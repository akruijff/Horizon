package org.mazarineblue.horizon.library.client.connection;

import java.io.*;

public interface StreamService {
    void writeLine(String line) throws IOException;
    String readLine() throws IOException;
    String[] readLines() throws IOException;
    void writeBytes(int[] arr) throws IOException;
    void close() throws IOException;
}
