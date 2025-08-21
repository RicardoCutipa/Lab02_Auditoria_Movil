package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.d;
import java.util.HashMap;
import java.util.Map;
import o.gb4;
import o.j62;
import o.of;
import o.p59;
/* loaded from: classes.dex */
public class a implements j62 {
    public static final String d = gb4.f("CommandHandler");
    public final Context a;
    public final Map b = new HashMap();
    public final Object c = new Object();

    public a(Context context) {
        this.a = context;
    }

    public static Intent a(Context context) {
        Intent intent = new Intent(context, SystemAlarmService.class);
        intent.setAction("ACTION_CONSTRAINTS_CHANGED");
        return intent;
    }

    public static Intent b(Context context, String str) {
        Intent intent = new Intent(context, SystemAlarmService.class);
        intent.setAction("ACTION_DELAY_MET");
        intent.putExtra("KEY_WORKSPEC_ID", str);
        return intent;
    }

    public static Intent c(Context context, String str, boolean z) {
        Intent intent = new Intent(context, SystemAlarmService.class);
        intent.setAction("ACTION_EXECUTION_COMPLETED");
        intent.putExtra("KEY_WORKSPEC_ID", str);
        intent.putExtra("KEY_NEEDS_RESCHEDULE", z);
        return intent;
    }

    public static Intent d(Context context) {
        Intent intent = new Intent(context, SystemAlarmService.class);
        intent.setAction("ACTION_RESCHEDULE");
        return intent;
    }

    public static Intent f(Context context, String str) {
        Intent intent = new Intent(context, SystemAlarmService.class);
        intent.setAction("ACTION_SCHEDULE_WORK");
        intent.putExtra("KEY_WORKSPEC_ID", str);
        return intent;
    }

    public static Intent g(Context context, String str) {
        Intent intent = new Intent(context, SystemAlarmService.class);
        intent.setAction("ACTION_STOP_WORK");
        intent.putExtra("KEY_WORKSPEC_ID", str);
        return intent;
    }

    public static boolean n(Bundle bundle, String... strArr) {
        if (bundle == null || bundle.isEmpty()) {
            return false;
        }
        for (String str : strArr) {
            if (bundle.get(str) == null) {
                return false;
            }
        }
        return true;
    }

    @Override // o.j62
    public void e(String str, boolean z) {
        synchronized (this.c) {
            try {
                j62 j62Var = (j62) this.b.remove(str);
                if (j62Var != null) {
                    j62Var.e(str, z);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void h(Intent intent, int i, d dVar) {
        gb4.c().a(d, String.format("Handling constraints changed %s", intent), new Throwable[0]);
        new b(this.a, i, dVar).a();
    }

    public final void i(Intent intent, int i, d dVar) {
        Bundle extras = intent.getExtras();
        synchronized (this.c) {
            try {
                String string = extras.getString("KEY_WORKSPEC_ID");
                gb4 c = gb4.c();
                String str = d;
                c.a(str, String.format("Handing delay met for %s", string), new Throwable[0]);
                if (!this.b.containsKey(string)) {
                    c cVar = new c(this.a, i, string, dVar);
                    this.b.put(string, cVar);
                    cVar.d();
                } else {
                    gb4.c().a(str, String.format("WorkSpec %s is already being handled for ACTION_DELAY_MET", string), new Throwable[0]);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void j(Intent intent, int i) {
        Bundle extras = intent.getExtras();
        String string = extras.getString("KEY_WORKSPEC_ID");
        boolean z = extras.getBoolean("KEY_NEEDS_RESCHEDULE");
        gb4.c().a(d, String.format("Handling onExecutionCompleted %s, %s", intent, Integer.valueOf(i)), new Throwable[0]);
        e(string, z);
    }

    public final void k(Intent intent, int i, d dVar) {
        gb4.c().a(d, String.format("Handling reschedule %s, %s", intent, Integer.valueOf(i)), new Throwable[0]);
        dVar.g().y();
    }

    public final void l(Intent intent, int i, d dVar) {
        String string = intent.getExtras().getString("KEY_WORKSPEC_ID");
        gb4 c = gb4.c();
        String str = d;
        c.a(str, String.format("Handling schedule work for %s", string), new Throwable[0]);
        WorkDatabase u = dVar.g().u();
        u.beginTransaction();
        try {
            p59 g = u.r().g(string);
            if (g == null) {
                gb4 c2 = gb4.c();
                c2.h(str, "Skipping scheduling " + string + " because it's no longer in the DB", new Throwable[0]);
            } else if (g.b.isFinished()) {
                gb4 c3 = gb4.c();
                c3.h(str, "Skipping scheduling " + string + "because it is finished.", new Throwable[0]);
            } else {
                long a = g.a();
                if (!g.b()) {
                    gb4.c().a(str, String.format("Setting up Alarms for %s at %s", string, Long.valueOf(a)), new Throwable[0]);
                    of.c(this.a, dVar.g(), string, a);
                } else {
                    gb4.c().a(str, String.format("Opportunistically setting an alarm for %s at %s", string, Long.valueOf(a)), new Throwable[0]);
                    of.c(this.a, dVar.g(), string, a);
                    dVar.k(new d.b(dVar, a(this.a), i));
                }
                u.setTransactionSuccessful();
            }
        } finally {
            u.endTransaction();
        }
    }

    public final void m(Intent intent, d dVar) {
        String string = intent.getExtras().getString("KEY_WORKSPEC_ID");
        gb4.c().a(d, String.format("Handing stopWork work for %s", string), new Throwable[0]);
        dVar.g().D(string);
        of.a(this.a, dVar.g(), string);
        dVar.e(string, false);
    }

    public boolean o() {
        boolean z;
        synchronized (this.c) {
            z = !this.b.isEmpty();
        }
        return z;
    }

    public void p(Intent intent, int i, d dVar) {
        String action = intent.getAction();
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action)) {
            h(intent, i, dVar);
        } else if ("ACTION_RESCHEDULE".equals(action)) {
            k(intent, i, dVar);
        } else if (!n(intent.getExtras(), "KEY_WORKSPEC_ID")) {
            gb4.c().b(d, String.format("Invalid request for %s, requires %s.", action, "KEY_WORKSPEC_ID"), new Throwable[0]);
        } else if ("ACTION_SCHEDULE_WORK".equals(action)) {
            l(intent, i, dVar);
        } else if ("ACTION_DELAY_MET".equals(action)) {
            i(intent, i, dVar);
        } else if ("ACTION_STOP_WORK".equals(action)) {
            m(intent, dVar);
        } else if ("ACTION_EXECUTION_COMPLETED".equals(action)) {
            j(intent, i);
        } else {
            gb4.c().h(d, String.format("Ignoring intent %s", intent), new Throwable[0]);
        }
    }
}
