package org.mazarineblue.horizon.client.windows.screenshots.captor;

import com.sun.jna.win32.*;

public interface User32 extends StdCallLibrary {
    String SHELL_TRAY_WND = "Shell_TrayWnd";
    int WM_COMMAND = 0x111;
    int MIN_ALL = 0x1a3;
    int MIN_ALL_UNDO = 0x1a0;

    boolean EnumWindows(WndEnumProc wndenumproc, int lParam);

    boolean IsWindowVisible(int handle);

    int GetWindowRect(int handle, WindowRectangle r);

    void GetWindowTextA(int handle, byte[] buffer, int bufferLength);

    int GetTopWindow(int handle);

    int GetWindow(int handle, int flag);

    boolean ShowWindow(int handle);

    boolean BringWindowToTop(int handle);

    int GetActiveWindow();

    boolean SetForegroundWindow(int handle);

    int FindWindowA(String winClass, String title);

    long SendMessageA(int handle, int msg, int num1, int num2);

    int GW_HWNDNEXT = 2;
}
