package com.snaptube.ads.keeper;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import com.google.gson.reflect.TypeToken;
import com.snaptube.ads.keeper.b;
import java.util.ArrayList;
import java.util.List;
import o.b03;
/* loaded from: classes3.dex */
public class DaemonCrashInspector extends b {
    public static volatile DaemonCrashInspector b;
    public Context a;

    public DaemonCrashInspector(Context context) {
        this.a = context;
    }

    public static boolean c(Context context) {
        SharedPreferences g = g(context);
        int i = g.getInt("countdown", 5);
        if (i > 0) {
            SharedPreferences.Editor edit = g.edit();
            edit.putInt("countdown", i - 1);
            edit.commit();
        }
        Log.d("DaemonCrashInspector", "countDown() " + i);
        if (i <= 0) {
            return true;
        }
        return false;
    }

    public static DaemonCrashInspector f() {
        return b;
    }

    public static SharedPreferences g(Context context) {
        return context.getSharedPreferences("d_permit", 0);
    }

    public static void h(Context context) {
        if (b == null) {
            synchronized (DaemonCrashInspector.class) {
                try {
                    if (b == null) {
                        b = new DaemonCrashInspector(context);
                    }
                } finally {
                }
            }
        }
    }

    public static boolean i(Context context) {
        if (j(context) && c(context)) {
            return true;
        }
        return false;
    }

    public static boolean j(Context context) {
        boolean z = g(context).getBoolean("permitted", true);
        Log.d("DaemonCrashInspector", "isDaemonPermitting() " + z);
        return z;
    }

    public static void p(Context context, boolean z) {
        Log.d("DaemonCrashInspector", "setDaemonPermitting() " + z);
        SharedPreferences.Editor edit = g(context).edit();
        edit.putBoolean("permitted", z);
        edit.commit();
    }

    public void a() {
        Log.d("DaemonCrashInspector", "checkAlarm()");
        if (d()) {
            e();
            o();
            n();
            b();
        }
    }

    public void b() {
        Log.d("DaemonCrashInspector", "clearAlarms()");
        k(null);
    }

    public boolean d() {
        List l = l();
        int size = l.size();
        boolean z = false;
        if (size < 10) {
            return false;
        }
        if (((b.a) l.get(size - 1)).a() - ((b.a) l.get(size - 10)).a() > 30000) {
            z = true;
        }
        Log.d("DaemonCrashInspector", "dangerous found!!!");
        return z;
    }

    public void e() {
        Log.d("DaemonCrashInspector", "disableDaemon()");
        p(this.a, false);
    }

    public final void k(List list) {
        String str;
        if (list != null && !list.isEmpty()) {
            str = new b03().x(list);
        } else {
            str = null;
        }
        SharedPreferences.Editor edit = g(this.a).edit();
        edit.putString("crash_list", str);
        edit.commit();
    }

    public final List l() {
        String string = g(this.a).getString("crash_list", null);
        if (TextUtils.isEmpty(string)) {
            return new ArrayList();
        }
        return (List) new b03().l(string, new TypeToken<List<b.a>>() { // from class: com.snaptube.ads.keeper.DaemonCrashInspector.1
        }.getType());
    }

    public void m() {
        b.a aVar = new b.a(System.currentTimeMillis());
        Log.d("DaemonCrashInspector", "recordAlarm() " + aVar.a());
        List l = l();
        l.add(aVar);
        k(l);
    }

    public final void n() {
        g(this.a).edit().putInt("version", 1).commit();
    }

    public void o() {
    }
}
