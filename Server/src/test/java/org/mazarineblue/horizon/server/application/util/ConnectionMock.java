package org.mazarineblue.horizon.server.application.util;

import org.mazarineblue.horizon.library.instruction.*;
import org.mazarineblue.horizon.server.application.ports.*;

import java.awt.image.*;
import java.io.*;
import java.time.*;

import static org.junit.jupiter.api.Assertions.*;

public class ConnectionMock implements Connection {
    private final Entry<BufferedImage> input;
    private final Entry<Instruction[]> output;
    private int receiveLineCount = 0;

    public ConnectionMock() {
        this.input = new Entry<>();
        this.output = new Entry<>();
    }

    public ConnectionMock(BufferedImage bufferedImage, Instruction... instruction) {
        this.input = new Entry<>(bufferedImage);
        this.output = new Entry<Instruction[]>(instruction);
    }

    public ConnectionMock(BufferedImage[] bufferedImages, Instruction... instruction) {
        this.input = new Entry<>(bufferedImages);
        this.output = new Entry<Instruction[]>(instruction);
    }

    @Override
    public String clientName() {
        return "client name";
    }

    @Override
    public LocalDateTime creationTime() {
        throw new UnsupportedOperationException();
    }

    @Override
    public BufferedImage receiveScreenshot() throws IOException {
        return input.get();
    }

    @Override
    public String receiveLine() {
        return switch (++receiveLineCount) {
            case 1 -> "plugin";
            case 2 -> "Show on canvas";
            default -> "not supported";
        };
    }

    @Override
    public void send(String[] lines) {
        throw new UnsupportedOperationException();
    }

    @Override
    public void send(Instruction[] instructions) throws IOException {
        assertArrayEquals(output.get(), instructions);
    }

    private static class Entry<T> {
        private final T[] data;
        private int index;

        @SafeVarargs
        public Entry(T... data) {
            this.data = data;
        }

        public T get() throws IOException {
            if (index < data.length) {
                T datum = data[index];
                ++index;
                return datum;
            }
            throw new IOException();
        }
    }
}
