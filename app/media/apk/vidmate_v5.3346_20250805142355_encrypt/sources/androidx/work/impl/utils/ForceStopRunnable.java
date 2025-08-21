package androidx.work.impl.utils;

import android.annotation.SuppressLint;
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
import android.text.TextUtils;
import j.a;
import java.util.concurrent.TimeUnit;
import x.h;
import y.i;
import y.j;
/* loaded from: classes.dex */
public final class ForceStopRunnable implements Runnable {

    /* renamed from: d  reason: collision with root package name */
    public static final String f299d = h.b("ForceStopRunnable");
    public static final long e = TimeUnit.DAYS.toMillis(3650);

    /* renamed from: a  reason: collision with root package name */
    public final Context f300a;

    /* renamed from: b  reason: collision with root package name */
    public final j f301b;

    /* renamed from: c  reason: collision with root package name */
    public int f302c = 0;

    /* loaded from: classes.dex */
    public static class BroadcastReceiver extends android.content.BroadcastReceiver {
        static {
            h.b("ForceStopRunnable$Rcvr");
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            if (intent != null && "ACTION_FORCE_STOP_RESCHEDULE".equals(intent.getAction())) {
                h.a().getClass();
                ForceStopRunnable.c(context);
            }
        }
    }

    public ForceStopRunnable(Context context, j jVar) {
        this.f300a = context.getApplicationContext();
        this.f301b = jVar;
    }

    @SuppressLint({"ClassVerificationFailure"})
    public static void c(Context context) {
        int i6;
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        if (a.a()) {
            i6 = 167772160;
        } else {
            i6 = 134217728;
        }
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(context, BroadcastReceiver.class));
        intent.setAction("ACTION_FORCE_STOP_RESCHEDULE");
        PendingIntent broadcast = PendingIntent.getBroadcast(context, -1, intent, i6);
        long currentTimeMillis = System.currentTimeMillis() + e;
        if (alarmManager != null) {
            alarmManager.setExact(0, currentTimeMillis, broadcast);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0099 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0095 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a() {
        /*
            Method dump skipped, instructions count: 566
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.work.impl.utils.ForceStopRunnable.a():void");
    }

    public final boolean b() {
        androidx.work.a aVar = this.f301b.f4715b;
        aVar.getClass();
        if (TextUtils.isEmpty(null)) {
            h.a().getClass();
            return true;
        }
        boolean a6 = h0.h.a(this.f300a, aVar);
        h a7 = h.a();
        String.format("Is default app process = %s", Boolean.valueOf(a6));
        a7.getClass();
        return a6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            if (!b()) {
                return;
            }
            while (true) {
                i.a(this.f300a);
                h.a().getClass();
                try {
                    a();
                    return;
                } catch (SQLiteAccessPermException | SQLiteCantOpenDatabaseException | SQLiteConstraintException | SQLiteDatabaseCorruptException | SQLiteDatabaseLockedException | SQLiteTableLockedException e6) {
                    int i6 = this.f302c + 1;
                    this.f302c = i6;
                    if (i6 < 3) {
                        h a6 = h.a();
                        String.format("Retrying after %s", Long.valueOf(i6 * 300));
                        a6.getClass();
                        try {
                            Thread.sleep(this.f302c * 300);
                        } catch (InterruptedException unused) {
                        }
                    } else {
                        h.a().getClass();
                        IllegalStateException illegalStateException = new IllegalStateException("The file system on the device is in a bad state. WorkManager cannot access the app's internal data store.", e6);
                        this.f301b.f4715b.getClass();
                        throw illegalStateException;
                    }
                }
            }
        } finally {
            this.f301b.d();
        }
    }
}
