package org.mazarineblue.horizon.server.application.ports;

public interface Command {
    void execute();

    interface Callback {
        void done();
        void exception(Throwable e);
    }

    class DummyCallback implements Callback {
        @Override
        public void done() {
        }

        @Override
        public void exception(Throwable e) {
            throw new UnsupportedOperationException(e);
        }
    }
}
