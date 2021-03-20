package org.mazarineblue.horizon.library.client.application.util;

import org.mazarineblue.horizon.library.client.application.*;
import org.mazarineblue.horizon.library.client.application.exceptions.*;
import org.mazarineblue.horizon.library.client.application.ports.*;

public class ExceptionThrowingConnectionStub implements Connection {
    @Override
    public void connect() throws ConnectionFailed {
        throw new ConnectionFailed(new Exception());
    }

    @Override
    public void disconnected() throws DisconnectedFailed {
        throw new DisconnectedFailed(new Exception());
    }

    @Override
    public String[] fetchPluginNames() throws WritingFailed {
        throw new WritingFailed(new Exception());
    }

    @Override
    public void startMonitor() throws WritingFailed {
        throw new WritingFailed(new Exception());
    }

    @Override
    public void setSettings(PluginSettings settings) throws WritingFailed {
        throw new WritingFailed(new Exception());
    }

    @Override
    public String[] analyseScreenshot(byte[] arr) throws WritingFailed {
        throw new WritingFailed(new Exception());
    }
}
