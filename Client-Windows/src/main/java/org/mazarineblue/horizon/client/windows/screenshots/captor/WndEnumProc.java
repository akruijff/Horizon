package org.mazarineblue.horizon.client.windows.screenshots.captor;

import com.sun.jna.win32.*;

public interface WndEnumProc extends StdCallLibrary.StdCallCallback {
    boolean callback(int handle, int parameter);
}
