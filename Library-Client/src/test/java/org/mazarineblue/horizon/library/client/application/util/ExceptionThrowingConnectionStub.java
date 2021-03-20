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
    public void disconnect() throws DisconnectedFailed {
        throw new DisconnectedFailed(new Exception());
    }

    @Override
    public String[] fetchPluginNames() throws CommunicationFailed {
        throw new CommunicationFailed(new Exception());
    }

    @Override
    public void monitor() throws CommunicationFailed {
        throw new CommunicationFailed(new Exception());
    }

    @Override
    public void settings(PluginSettings settings) throws CommunicationFailed {
        throw new CommunicationFailed(new Exception());
    }

    @Override
    public String[] analyseScreenshot(int[] pixels) throws CommunicationFailed {
        throw new CommunicationFailed(new Exception());
    }
}
