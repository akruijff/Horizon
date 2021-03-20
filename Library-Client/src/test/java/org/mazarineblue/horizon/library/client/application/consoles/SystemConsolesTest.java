package org.mazarineblue.horizon.library.client.application.consoles;

import org.junit.jupiter.api.*;
import org.mazarineblue.horizon.library.client.application.ports.Console;

import java.io.*;
import java.nio.charset.*;

import static org.junit.jupiter.api.Assertions.*;

public class SystemConsolesTest {
    private PrintStream outOld, errOld;
    private ByteArrayOutputStream out, err;

    @BeforeEach
    public void setup() {
        outOld = System.out;
        errOld = System.err;
        System.setOut(new PrintStream(out = new ByteArrayOutputStream()));
        System.setErr(new PrintStream(err = new ByteArrayOutputStream()));
    }

    @AfterEach
    public void teardown() {
        System.setOut(outOld);
        System.setErr(errOld);
    }

    @Test
    public void info() {
        Console console = new SystemConsole();
        console.info("foo");
        assertEquals("INFO: foo" + System.lineSeparator(), err.toString(StandardCharsets.UTF_8));
    }

    @Test
    public void error() {
        Console console = new SystemConsole();
        console.error("foo");
        assertEquals("ERROR: foo" + System.lineSeparator(), err.toString(StandardCharsets.UTF_8));
    }
}
