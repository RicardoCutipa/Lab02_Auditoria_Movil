package a0;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.work.impl.WorkDatabase;
import g0.d;
import g0.f;
import g0.g;
import g0.i;
import h0.e;
import x.h;
import y.j;
/* compiled from: Alarms.java */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int f0a = 0;

    static {
        h.b("Alarms");
    }

    public static void a(int i6, Context context, String str) {
        int i7;
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        Intent b6 = androidx.work.impl.background.systemalarm.a.b(context, str);
        if (Build.VERSION.SDK_INT >= 23) {
            i7 = 603979776;
        } else {
            i7 = 536870912;
        }
        PendingIntent service = PendingIntent.getService(context, i6, b6, i7);
        if (service != null && alarmManager != null) {
            h a6 = h.a();
            String.format("Cancelling existing alarm with (workSpecId, systemId) (%s, %s)", str, Integer.valueOf(i6));
            a6.getClass();
            alarmManager.cancel(service);
        }
    }

    public static void b(Context context, j jVar, String str, long j6) {
        int i6;
        WorkDatabase workDatabase = jVar.f4716c;
        i iVar = (i) workDatabase.k();
        g a6 = iVar.a(str);
        if (a6 != null) {
            a(a6.f1439b, context, str);
            c(context, str, a6.f1439b, j6);
            return;
        }
        synchronized (e.class) {
            workDatabase.c();
            Long a7 = ((f) workDatabase.j()).a("next_alarm_manager_id");
            int i7 = 0;
            if (a7 != null) {
                i6 = a7.intValue();
            } else {
                i6 = 0;
            }
            if (i6 != Integer.MAX_VALUE) {
                i7 = i6 + 1;
            }
            ((f) workDatabase.j()).b(new d(i7, "next_alarm_manager_id"));
            workDatabase.h();
            workDatabase.f();
        }
        iVar.b(new g(str, i6));
        c(context, str, i6, j6);
    }

    public static void c(Context context, String str, int i6, long j6) {
        int i7;
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        if (Build.VERSION.SDK_INT >= 23) {
            i7 = 201326592;
        } else {
            i7 = 134217728;
        }
        PendingIntent service = PendingIntent.getService(context, i6, androidx.work.impl.background.systemalarm.a.b(context, str), i7);
        if (alarmManager != null) {
            alarmManager.setExact(0, j6, service);
        }
    }
}
