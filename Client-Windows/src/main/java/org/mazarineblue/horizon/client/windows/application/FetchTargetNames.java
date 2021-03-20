package org.mazarineblue.horizon.client.windows.application;

import org.mazarineblue.horizon.client.windows.screenshots.captor.*;
import org.mazarineblue.horizon.library.client.application.ports.*;

public class FetchTargetNames implements Command {
    private final Callback<String[]> callback;

    public FetchTargetNames(Callback<String[]> callback) {
        this.callback = callback;
    }

    @Override
    public void execute() {
        Thread thread = new Thread(this::doInBackground);
        thread.start();
    }

    private void doInBackground() {
        try {
            String[] windows = Window.all().stream()
                    .filter(w -> w.isVisible() && w.width() != 0 && w.height() != 0 && !w.title().isBlank())
                    .map(Window::title)
                    .sorted()
                    .distinct()
                    .toArray(String[]::new);
            callback.done(windows);
        } catch (Exception e) {
            callback.exception(e);
        }
    }
}
