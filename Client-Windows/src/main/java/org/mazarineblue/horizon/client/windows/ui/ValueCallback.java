package org.mazarineblue.horizon.client.windows.ui;

import org.mazarineblue.horizon.library.client.application.ports.*;

import javax.swing.*;

import static javax.swing.JOptionPane.*;

class ValueCallback<T> implements Command.Callback<T> {
    private final Class<T> type;
    private Object value = null;

    public ValueCallback(Class<T> type) {
        this.type = type;
    }

    public T get() {
        return type.cast(value);
    }

    @Override
    public void done(T value) {
        this.value = value;
    }

    @Override
    public void exception(Throwable e) {
        value = new String[0];
        showException(e.getMessage());
    }

    private void showException(String message) {
        JOptionPane.showMessageDialog(null, message, "Invalid form", ERROR_MESSAGE);
    }
}
