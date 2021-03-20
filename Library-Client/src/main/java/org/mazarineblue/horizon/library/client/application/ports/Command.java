package org.mazarineblue.horizon.library.client.application.ports;

public interface Command {
    void execute();

    interface Callback<T> {
        void done(T value);

        void exception(Throwable e);
    }

    abstract class CallbackAdapter<T> implements Callback<T> {
        protected final Callback<?> adaptee;

        public CallbackAdapter(Callback<?> adaptee) {
            this.adaptee = adaptee;
        }

        @Override
        public void exception(Throwable e) {
            adaptee.exception(e);
        }
    }

    class ThrowRuntimeExceptionCallback implements Callback<Void> {
        @Override
        public void done(Void value) {}

        @Override
        public void exception(Throwable e) {
            throw new RuntimeException(e);
        }
    }
}
