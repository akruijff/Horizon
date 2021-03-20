package org.mazarineblue.horizon.client.android.ui;

import android.accessibilityservice.*;
import android.app.*;
import android.content.*;
import android.graphics.*;
import android.os.*;
import android.util.*;
import android.view.*;
import android.view.accessibility.*;
import androidx.core.app.*;
import org.mazarineblue.horizon.android.*;
import org.mazarineblue.horizon.client.android.executor.Canvas;
import org.mazarineblue.horizon.client.android.executor.*;
import org.mazarineblue.horizon.client.android.screenshots.captor.*;
import org.mazarineblue.horizon.client.android.ui.util.*;
import org.mazarineblue.horizon.library.client.application.*;
import org.mazarineblue.horizon.library.client.application.entities.*;
import org.mazarineblue.horizon.library.client.application.ports.*;
import org.mazarineblue.horizon.library.client.application.scalars.*;
import org.mazarineblue.horizon.library.client.application.util.*;
import org.mazarineblue.horizon.library.client.connection.*;
import org.mazarineblue.horizon.library.core.Size;

public class MainService extends AccessibilityService {
    private final static int FOREGROUND_ID = 999;
    private final static String CHANNEL_ID = "Channel ID";
    private BackgroundCommand command;
    private org.mazarineblue.horizon.client.android.executor.Canvas canvas;

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        startForeground(FOREGROUND_ID, createNotification());
        return START_REDELIVER_INTENT;
    }

    // <editor-fold defaultstate="collapsed" desc="createNotification()">
    private Notification createNotification() {
        PendingIntent openActivityIntent = createOpenActivityPendingIntent();
        NotificationCompat.Builder builder = createBuilder(openActivityIntent);
//        builder.addAction(createGoAction(openActivityIntent));
//        builder.addAction(createQuitAction(createPendingIntentToQuit()));
        return builder.build();
    }

    private PendingIntent createOpenActivityPendingIntent() {
        Intent openActivity = new Intent(this, MainActivity.class);
        return PendingIntent.getActivity(this, 0, openActivity, 0);
    }

    private NotificationCompat.Builder createBuilder(PendingIntent pendingIntent) {
        createNotificationChannel(CHANNEL_ID);
        return new NotificationCompat.Builder(this, CHANNEL_ID)
                .setContentText(getText(R.string.notification_title))
                .setContentText(getText(R.string.notification_text))
                .setSmallIcon(R.drawable.ic_launcher_foreground)
                .setContentIntent(pendingIntent);
    }

    private void createNotificationChannel(String channelId) {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O)
            return;
        NotificationChannel channel = new NotificationChannel(
                channelId,
                "Channel Name", // TODO From resources
                NotificationManager.IMPORTANCE_DEFAULT);
        channel.setDescription("My Channel");

        NotificationManager manager = getSystemService(NotificationManager.class);
        manager.createNotificationChannel(channel);
    }

    /*
    private NotificationCompat.Action createGoAction(PendingIntent pendingIntent) {
        return new NotificationCompat.Action.Builder(
                R.drawable.notif_yes, getText(R.string.notification_go), pendingIntent).build();
    }
    private PendingIntent createPendingIntentToQuit() {
        PendingIntent quitPendingIntent = createQuitPendingIntent(PENDING_INTENT);
        BroadcastReceiver receiver = new BroadcastReceiver() {
            @Override
            public void onReceive(Context context, Intent intent) {
                cleanup();
            }
        };
        registerReceiver(receiver, createFilter(PENDING_INTENT));
        return quitPendingIntent;
    }
    private PendingIntent createQuitPendingIntent(String action) {
        Intent quitIntent = new Intent(action);
        return PendingIntent.getBroadcast(
                this, 0, quitIntent, PendingIntent.FLAG_CANCEL_CURRENT);
    }
    private IntentFilter createFilter(String action) {
        IntentFilter filter = new IntentFilter();
        filter.addAction(action);
        return filter;
    }
    private NotificationCompat.Action createQuitAction(PendingIntent pendingIntent) {
        return new NotificationCompat.Action.Builder(
                R.drawable.notif_no, getText(R.string.notification_quit), pendingIntent).build();
    }
    */
    // </editor-fold>

    @Override
    protected void onServiceConnected() {
        super.onServiceConnected();
        setServiceInfo(listenToOnlyWindowStateChangedEvents());
    }

    //<editor-fold defaultstate="collapsed" desc="listenToOnlyWindowStateChangedEvents()">
    private AccessibilityServiceInfo listenToOnlyWindowStateChangedEvents() {
        AccessibilityServiceInfo info = new AccessibilityServiceInfo();
        info.eventTypes = AccessibilityEvent.TYPE_WINDOW_STATE_CHANGED;
        info.feedbackType = AccessibilityServiceInfo.FEEDBACK_GENERIC;
        return info;
    }
    //</editor-fold>

    @Override
    public void onAccessibilityEvent(AccessibilityEvent event) {
        if (event.getSource() == null)
            return;
        if (isTargetApp(event) && isPermissionsGranted())
            setup();
        else
            teardown();
    }

    private void setup() {
        if (command != null)
            return;
        canvas = new Canvas(this, getCanvasSize());
        command = createMonitorCommand(canvas);
        command.execute();
    }

    private void teardown() {
        if (command == null)
            return;
        command.interrupt();
        command = null;
        canvas.destroy();
        canvas = null;
    }

    //<editor-fold defaultstate="collapsed" desc="isTargetApp() createThread()">
    private boolean isTargetApp(AccessibilityEvent event) {
        String target = Config.getStringPreference(getString(R.string.target_app_key), null);
        return target != null && event.getPackageName().equals(target);
    }

    private boolean isPermissionsGranted() {
        return Config.getAccessibilityPermission().isGranted()
                && Config.getOverlayPermission().isGranted()
                && Config.getScreenshotPermission().isGranted();
    }

    private BackgroundCommand createMonitorCommand(org.mazarineblue.horizon.client.android.executor.Canvas canvas) {
        String host = Config.getStringPreference(getString(R.string.server_key), "localhost");
        int port = Config.getIntegerPreference(getString(R.string.port_key), 4444);
        return createMonitorCommand(canvas, host, port);
    }

    private BackgroundCommand createMonitorCommand(Canvas canvas, String host, int port) {
        Command.Callback<Void> callback = new Command.ThrowRuntimeExceptionCallback();
        PluginSettings settings = new PluginSettings()
                .setPlugin(Config.getStringPreference(getString(R.string.target_plugin_key), null))
                .setShowOnCanvas(Config.getBooleanPreference(getString(R.string.show_on_canvas_key), false));
        Connection connection = new ConnectionToServer(host, port);
        Executor executor = new AndroidExecutor(this, canvas);
        ScreenshotCaptor captor = ScreenshotsCaptorBuilder.captor;
        Scalar scalar = new FloatScalar(DisplayMetrics.DENSITY_LOW / (float) ScreenshotsCaptorBuilder.density);
        Console console = new ToastConsole();
        return new MonitorApp(callback, settings, captor, connection, executor, scalar, console);
    }

    private Size getCanvasSize() {
        WindowManager wm = (WindowManager) getSystemService(Context.WINDOW_SERVICE);
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.R) {
            Rect bounds = wm.getCurrentWindowMetrics().getBounds();
            return new Size(bounds.width(), bounds.height());
        } else {
            android.graphics.Point size = new android.graphics.Point();
            //noinspection deprecation
            wm.getDefaultDisplay().getSize(size);
            return new Size(size.x, size.y);
        }
    }
    //</editor-fold>

    @Override
    public void onInterrupt() {
        cleanup();
    }

    @Override
    public void onDestroy() {
        cleanup();
    }

    private void cleanup() {
        stopForeground(true);
        ScreenshotsCaptorBuilder.clean();
        teardown();
    }
}
