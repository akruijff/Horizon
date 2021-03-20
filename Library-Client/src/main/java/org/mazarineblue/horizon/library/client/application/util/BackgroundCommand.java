package org.mazarineblue.horizon.library.client.application.util;

import org.mazarineblue.horizon.library.client.application.ports.*;

public abstract class BackgroundCommand implements Command {
    private Thread thread;

    @Override
    public final void execute() {
        thread = new Thread(this::doInBackground);
        thread.start();
    }

    protected abstract void doInBackground();

    public void interrupt() {
        thread.interrupt();
    }
}
