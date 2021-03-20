package org.mazarineblue.horizon.server.application;

import org.junit.jupiter.api.*;
import org.mazarineblue.horizon.server.application.ports.*;

import static org.junit.jupiter.api.Assertions.*;

public class CommandTest {
    @Test
    public void done() {
        new Command.DummyCallback().done();
    }

    @Test
    public void exception() {
        assertThrows(UnsupportedOperationException.class, () -> {
            new Command.DummyCallback().exception(new RuntimeException());
        });
    }
}
