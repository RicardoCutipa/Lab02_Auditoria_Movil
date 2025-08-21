package o;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.core.app.NotificationCompat;
import androidx.work.impl.WorkDatabase;
/* loaded from: classes.dex */
public abstract class of {
    public static final String a = gb4.f("Alarms");

    public static void a(Context context, c59 c59Var, String str) {
        yu7 o2 = c59Var.u().o();
        xu7 a2 = o2.a(str);
        if (a2 != null) {
            b(context, str, a2.b);
            gb4.c().a(a, String.format("Removing SystemIdInfo for workSpecId (%s)", str), new Throwable[0]);
            o2.d(str);
        }
    }

    public static void b(Context context, String str, int i) {
        int i2;
        AlarmManager alarmManager = (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM);
        Intent b = androidx.work.impl.background.systemalarm.a.b(context, str);
        if (Build.VERSION.SDK_INT >= 23) {
            i2 = 603979776;
        } else {
            i2 = 536870912;
        }
        PendingIntent service = PendingIntent.getService(context, i, b, i2);
        if (service != null && alarmManager != null) {
            gb4.c().a(a, String.format("Cancelling existing alarm with (workSpecId, systemId) (%s, %s)", str, Integer.valueOf(i)), new Throwable[0]);
            alarmManager.cancel(service);
        }
    }

    public static void c(Context context, c59 c59Var, String str, long j) {
        WorkDatabase u = c59Var.u();
        yu7 o2 = u.o();
        xu7 a2 = o2.a(str);
        if (a2 != null) {
            b(context, str, a2.b);
            d(context, str, a2.b, j);
            return;
        }
        int b = new gi3(u).b();
        o2.c(new xu7(str, b));
        d(context, str, b, j);
    }

    public static void d(Context context, String str, int i, long j) {
        int i2;
        AlarmManager alarmManager = (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM);
        if (Build.VERSION.SDK_INT >= 23) {
            i2 = 201326592;
        } else {
            i2 = 134217728;
        }
        PendingIntent service = PendingIntent.getService(context, i, androidx.work.impl.background.systemalarm.a.b(context, str), i2);
        if (alarmManager != null) {
            alarmManager.setExact(0, j, service);
        }
    }
}
