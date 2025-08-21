package o;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import androidx.core.app.NotificationCompat;
import com.snaptube.ads.keeper.DaemonConfigurations;
import com.snaptube.ads.keeper.nativ.NativeDaemonAPI21;
import java.io.File;
import java.io.IOException;
/* loaded from: classes3.dex */
public class ra1 implements com.snaptube.ads.keeper.c {
    public AlarmManager a;
    public PendingIntent b;
    public DaemonConfigurations c;

    /* loaded from: classes3.dex */
    public class a extends Thread {
        public final /* synthetic */ Context a;

        public a(Context context) {
            this.a = context;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            File dir = this.a.getDir("indicators", 0);
            new NativeDaemonAPI21(this.a).doDaemon(new File(dir, "indicator_p").getAbsolutePath(), new File(dir, "indicator_d").getAbsolutePath(), new File(dir, "observer_p").getAbsolutePath(), new File(dir, "observer_d").getAbsolutePath());
        }
    }

    /* loaded from: classes3.dex */
    public class b extends Thread {
        public final /* synthetic */ Context a;

        public b(Context context) {
            this.a = context;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            File dir = this.a.getDir("indicators", 0);
            new NativeDaemonAPI21(this.a).doDaemon(new File(dir, "indicator_d").getAbsolutePath(), new File(dir, "indicator_p").getAbsolutePath(), new File(dir, "observer_d").getAbsolutePath(), new File(dir, "observer_p").getAbsolutePath());
        }
    }

    @Override // com.snaptube.ads.keeper.c
    public void a(Context context, DaemonConfigurations daemonConfigurations) {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(context.getPackageName(), daemonConfigurations.DAEMON_ASSISTANT_CONFIG.SERVICE_NAME));
        try {
            context.startService(intent);
            e(context, daemonConfigurations.PERSISTENT_CONFIG.SERVICE_NAME);
            new a(context).start();
            DaemonConfigurations.DaemonListener daemonListener = daemonConfigurations.LISTENER;
            if (daemonListener != null) {
                this.c = daemonConfigurations;
                daemonListener.onPersistentStart(context);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.snaptube.ads.keeper.c
    public boolean b(Context context) {
        return f(context);
    }

    @Override // com.snaptube.ads.keeper.c
    public void c(Context context, DaemonConfigurations daemonConfigurations) {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(context.getPackageName(), daemonConfigurations.PERSISTENT_CONFIG.SERVICE_NAME));
        try {
            context.startService(intent);
            e(context, daemonConfigurations.PERSISTENT_CONFIG.SERVICE_NAME);
            new b(context).start();
            DaemonConfigurations.DaemonListener daemonListener = daemonConfigurations.LISTENER;
            if (daemonListener != null) {
                this.c = daemonConfigurations;
                daemonListener.onDaemonAssistantStart(context);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void d(File file, String str) {
        File file2 = new File(file, str);
        if (!file2.exists()) {
            file2.createNewFile();
        }
    }

    public final void e(Context context, String str) {
        int i;
        if (this.a == null) {
            this.a = (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM);
        }
        if (this.b == null) {
            Intent intent = new Intent();
            intent.setComponent(new ComponentName(context.getPackageName(), str));
            intent.setFlags(16);
            if (Build.VERSION.SDK_INT >= 31) {
                i = 67108864;
            } else {
                i = 0;
            }
            this.b = PendingIntent.getService(context, 0, intent, i);
        }
        this.a.cancel(this.b);
    }

    public final boolean f(Context context) {
        File dir = context.getDir("indicators", 0);
        if (!dir.exists()) {
            dir.mkdirs();
        }
        try {
            d(dir, "indicator_p");
            d(dir, "indicator_d");
            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override // com.snaptube.ads.keeper.c
    public void onDaemonDead() {
        DaemonConfigurations.DaemonListener daemonListener;
        this.a.setRepeating(3, SystemClock.elapsedRealtime(), 100L, this.b);
        DaemonConfigurations daemonConfigurations = this.c;
        if (daemonConfigurations != null && (daemonListener = daemonConfigurations.LISTENER) != null) {
            daemonListener.onWatchDaemonDaed();
        }
        Process.killProcess(Process.myPid());
    }
}
