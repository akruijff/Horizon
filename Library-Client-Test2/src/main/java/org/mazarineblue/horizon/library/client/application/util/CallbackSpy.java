package org.mazarineblue.horizon.library.client.application.util;

import org.mazarineblue.horizon.library.client.application.ports.*;

public class CallbackSpy<T> implements Command.Callback<T> {
    private boolean flag;
    private T done;
    private Throwable e;

    public boolean isDone() {
        return flag;
    }

    public T getDone() {
        return done;
    }

    public Throwable getThrowable() {
        return e;
    }

    @Override
    public void done(T value) {
        flag = true;
        done = value;
    }

    @Override
    public void exception(Throwable e) {
        this.e = e;
    }
}
