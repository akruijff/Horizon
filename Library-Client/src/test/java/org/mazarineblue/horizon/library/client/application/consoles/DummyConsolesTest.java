package org.mazarineblue.horizon.library.client.application.consoles;

import org.junit.jupiter.api.*;
import org.mazarineblue.horizon.library.client.application.ports.*;

public class DummyConsolesTest {
    @Test
    public void info() {
        Console console = new DummyConsole();
        console.info("");
    }

    @Test
    public void error() {
        Console console = new DummyConsole();
        console.error("");
    }
}
