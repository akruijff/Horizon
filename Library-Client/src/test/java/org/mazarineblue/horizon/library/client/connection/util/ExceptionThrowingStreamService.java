package org.mazarineblue.horizon.library.client.connection.util;

import org.mazarineblue.horizon.library.client.connection.*;

import java.io.*;

public class ExceptionThrowingStreamService implements StreamService {
    @Override
    public void writeLine(String line) throws IOException {
        throw new IOException();
    }

    @Override
    public String readLine() throws IOException {
        throw new IOException();
    }

    @Override
    public String[] readLines() throws IOException {
        throw new IOException();
    }

    @Override
    public void writeBytes(int[] arr) throws IOException {
        throw new IOException();
    }

    @Override
    public void close() throws IOException {
        throw new IOException();
    }
}
