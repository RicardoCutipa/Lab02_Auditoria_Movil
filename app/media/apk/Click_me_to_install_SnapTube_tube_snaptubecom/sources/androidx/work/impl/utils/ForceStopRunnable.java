package androidx.work.impl.utils;

import android.app.ActivityManager;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.database.sqlite.SQLiteAccessPermException;
import android.database.sqlite.SQLiteCantOpenDatabaseException;
import android.database.sqlite.SQLiteConstraintException;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteTableLockedException;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.RestrictTo;
import androidx.core.app.NotificationCompat;
import androidx.core.os.BuildCompat;
import androidx.work.WorkInfo;
import androidx.work.a;
import androidx.work.impl.WorkDatabase;
import java.util.List;
import java.util.concurrent.TimeUnit;
import o.c59;
import o.gb4;
import o.hp2;
import o.j59;
import o.mv7;
import o.p59;
import o.q59;
import o.qu6;
import o.r46;
import o.t49;
/* loaded from: classes.dex */
public class ForceStopRunnable implements Runnable {
    public static final String d = gb4.f("ForceStopRunnable");
    public static final long e = TimeUnit.DAYS.toMillis(3650);
    public final Context a;
    public final c59 b;
    public int c = 0;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* loaded from: classes.dex */
    public static class BroadcastReceiver extends android.content.BroadcastReceiver {
        public static final String a = gb4.f("ForceStopRunnable$Rcvr");

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent != null && "ACTION_FORCE_STOP_RESCHEDULE".equals(intent.getAction())) {
                gb4.c().g(a, "Rescheduling alarm that keeps track of force-stops.", new Throwable[0]);
                ForceStopRunnable.g(context);
            }
        }
    }

    public ForceStopRunnable(Context context, c59 c59Var) {
        this.a = context.getApplicationContext();
        this.b = c59Var;
    }

    public static Intent c(Context context) {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(context, BroadcastReceiver.class));
        intent.setAction("ACTION_FORCE_STOP_RESCHEDULE");
        return intent;
    }

    public static PendingIntent d(Context context, int i) {
        return PendingIntent.getBroadcast(context, -1, c(context), i);
    }

    public static void g(Context context) {
        int i;
        AlarmManager alarmManager = (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM);
        if (BuildCompat.c()) {
            i = 167772160;
        } else {
            i = 134217728;
        }
        PendingIntent d2 = d(context, i);
        long currentTimeMillis = System.currentTimeMillis() + e;
        if (alarmManager != null) {
            alarmManager.setExact(0, currentTimeMillis, d2);
        }
    }

    public boolean a() {
        boolean z;
        boolean z2;
        if (Build.VERSION.SDK_INT >= 23) {
            z = mv7.i(this.a, this.b);
        } else {
            z = false;
        }
        WorkDatabase u = this.b.u();
        q59 r = u.r();
        j59 q = u.q();
        u.beginTransaction();
        try {
            List<p59> p = r.p();
            if (p != null && !p.isEmpty()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                for (p59 p59Var : p) {
                    r.b(WorkInfo.State.ENQUEUED, p59Var.a);
                    r.l(p59Var.a, -1L);
                }
            }
            q.deleteAll();
            u.setTransactionSuccessful();
            u.endTransaction();
            if (!z2 && !z) {
                return false;
            }
            return true;
        } catch (Throwable th) {
            u.endTransaction();
            throw th;
        }
    }

    public void b() {
        boolean a = a();
        if (h()) {
            gb4.c().a(d, "Rescheduling Workers.", new Throwable[0]);
            this.b.y();
            this.b.r().c(false);
        } else if (e()) {
            gb4.c().a(d, "Application was force-stopped, rescheduling.", new Throwable[0]);
            this.b.y();
        } else if (a) {
            gb4.c().a(d, "Found unfinished work, scheduling it.", new Throwable[0]);
            qu6.b(this.b.o(), this.b.u(), this.b.t());
        }
    }

    public boolean e() {
        int i;
        List historicalProcessExitReasons;
        int reason;
        try {
            if (BuildCompat.c()) {
                i = 570425344;
            } else {
                i = 536870912;
            }
            PendingIntent d2 = d(this.a, i);
            if (Build.VERSION.SDK_INT >= 30) {
                if (d2 != null) {
                    d2.cancel();
                }
                historicalProcessExitReasons = ((ActivityManager) this.a.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
                if (historicalProcessExitReasons != null && !historicalProcessExitReasons.isEmpty()) {
                    for (int i2 = 0; i2 < historicalProcessExitReasons.size(); i2++) {
                        reason = hp2.a(historicalProcessExitReasons.get(i2)).getReason();
                        if (reason == 10) {
                            return true;
                        }
                    }
                }
            } else if (d2 == null) {
                g(this.a);
                return true;
            }
            return false;
        } catch (IllegalArgumentException e2) {
            e = e2;
            gb4.c().h(d, "Ignoring exception", e);
            return true;
        } catch (SecurityException e3) {
            e = e3;
            gb4.c().h(d, "Ignoring exception", e);
            return true;
        }
    }

    public boolean f() {
        a o2 = this.b.o();
        if (TextUtils.isEmpty(o2.c())) {
            gb4.c().a(d, "The default process name was not specified.", new Throwable[0]);
            return true;
        }
        boolean b = r46.b(this.a, o2);
        gb4.c().a(d, String.format("Is default app process = %s", Boolean.valueOf(b)), new Throwable[0]);
        return b;
    }

    public boolean h() {
        return this.b.r().a();
    }

    public void i(long j) {
        try {
            Thread.sleep(j);
        } catch (InterruptedException unused) {
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        int i;
        try {
            if (!f()) {
                return;
            }
            while (true) {
                t49.e(this.a);
                gb4.c().a(d, "Performing cleanup operations.", new Throwable[0]);
                try {
                    b();
                    return;
                } catch (SQLiteAccessPermException | SQLiteCantOpenDatabaseException | SQLiteConstraintException | SQLiteDatabaseCorruptException | SQLiteDatabaseLockedException | SQLiteTableLockedException e2) {
                    i = this.c + 1;
                    this.c = i;
                    if (i < 3) {
                        gb4.c().a(d, String.format("Retrying after %s", Long.valueOf(i * 300)), e2);
                        i(this.c * 300);
                    } else {
                        gb4.c().b(d, "The file system on the device is in a bad state. WorkManager cannot access the app's internal data store.", e2);
                        IllegalStateException illegalStateException = new IllegalStateException("The file system on the device is in a bad state. WorkManager cannot access the app's internal data store.", e2);
                        this.b.o().d();
                        throw illegalStateException;
                    }
                }
                gb4.c().a(d, String.format("Retrying after %s", Long.valueOf(i * 300)), e2);
                i(this.c * 300);
            }
        } finally {
            this.b.x();
        }
    }
}
