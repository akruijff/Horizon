package org.mazarineblue.horizon.server.application.util;

import org.mazarineblue.horizon.server.application.ports.*;

import java.time.*;

public class CallbackSpy implements Command.Callback {
    private LocalDateTime done;
    private Throwable e;

    public boolean isDone() {
        return done != null;
    }

    public LocalDateTime time() {
        return done;
    }

    public Throwable getException() {
        return e;
    }

    @Override
    public void done() {
        done = LocalDateTime.now();
    }

    @Override
    public void exception(Throwable e) {
        this.e = e;
    }

    @Override
    public String toString() {
        return done + ", e=" + e;
    }
}
