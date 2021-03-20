package org.mazarineblue.horizon.library.android;

import android.graphics.*;
import android.os.*;
import org.mazarineblue.horizon.library.instruction.*;
import org.mazarineblue.horizon.library.plugins.*;
import org.mazarineblue.horizon.library.screenshot.*;

import java.util.*;

class IncomingHandler extends Handler {
    private static final int SCREENSHOT = 1507628920;
    private static final int INSTRUCTIONS = 55082017;
    private static final int NAME = 1720680155;
    private final Plugin plugin;

    IncomingHandler(Plugin plugin) {
        super(Looper.getMainLooper());
        this.plugin = plugin;
    }

    @Override
    public void handleMessage(Message msg) {
        Debug.waitForDebugger();
        try {
            switch (msg.what) {
                case SCREENSHOT:
                    byte[] arr = receiveScreenshot(msg);
                    Bitmap bitmap = BitmapFactory.decodeByteArray(arr, 0, arr.length);
                    Instruction[] instructions = plugin.analyse(Screenshot.create(
                            new BitmapScreenshotSource(bitmap)));
                    sendInstructions(msg.replyTo, convert(instructions));
                    return;
            }
        } catch (RemoteException e) {
            // Sorry, I do not support RemoteExceptions at this time :P
            throw new UnsupportedOperationException(e);
        }
    }

    private byte[] receiveScreenshot(Message msg) {
        Bundle bundle = msg.getData();
        return bundle.getByteArray("screenshot");
    }

    private void sendInstructions(Messenger reply, String[] instructions) throws RemoteException {
        reply.send(createInstructionMessage(INSTRUCTIONS, instructions));
    }

    private Message createInstructionMessage(int what, String[] instructions) {
        Message reply = Message.obtain(null, what);
        reply.setData(createBundle(instructions));
        return reply;
    }

    private Bundle createBundle(String[] instructions) {
        Bundle bundle = new Bundle();
        bundle.putStringArray("instructions", instructions);
        return bundle;
    }

    private String[] convert(Instruction[] instruction) {
        String[] arr = new String[instruction.length];
        Arrays.setAll(arr, i -> instruction[i].toString());
        return arr;
    }
}
