package androidx.work.impl.foreground;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import androidx.work.impl.WorkDatabase;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import o.c59;
import o.gb4;
import o.j62;
import o.mp2;
import o.p49;
import o.p59;
import o.q49;
import o.rx7;
/* loaded from: classes.dex */
public class a implements p49, j62 {
    public static final String k = gb4.f("SystemFgDispatcher");
    public Context a;
    public c59 b;
    public final rx7 c;
    public final Object d = new Object();
    public String e;
    public final Map f;
    public final Map g;
    public final Set h;
    public final q49 i;
    public b j;

    /* renamed from: androidx.work.impl.foreground.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class RunnableC0058a implements Runnable {
        public final /* synthetic */ WorkDatabase a;
        public final /* synthetic */ String b;

        public RunnableC0058a(WorkDatabase workDatabase, String str) {
            this.a = workDatabase;
            this.b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            p59 g = this.a.r().g(this.b);
            if (g != null && g.b()) {
                synchronized (a.this.d) {
                    a.this.g.put(this.b, g);
                    a.this.h.add(g);
                    a aVar = a.this;
                    aVar.i.d(aVar.h);
                }
            }
        }
    }

    /* loaded from: classes.dex */
    public interface b {
        void a(int i);

        void b(int i, Notification notification);

        void d(int i, int i2, Notification notification);

        void stop();
    }

    public a(Context context) {
        this.a = context;
        c59 q = c59.q(context);
        this.b = q;
        rx7 v = q.v();
        this.c = v;
        this.e = null;
        this.f = new LinkedHashMap();
        this.h = new HashSet();
        this.g = new HashMap();
        this.i = new q49(this.a, v, this);
        this.b.s().c(this);
    }

    public static Intent a(Context context, String str, mp2 mp2Var) {
        Intent intent = new Intent(context, SystemForegroundService.class);
        intent.setAction("ACTION_NOTIFY");
        intent.putExtra("KEY_NOTIFICATION_ID", mp2Var.c());
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", mp2Var.a());
        intent.putExtra("KEY_NOTIFICATION", mp2Var.b());
        intent.putExtra("KEY_WORKSPEC_ID", str);
        return intent;
    }

    public static Intent c(Context context, String str, mp2 mp2Var) {
        Intent intent = new Intent(context, SystemForegroundService.class);
        intent.setAction("ACTION_START_FOREGROUND");
        intent.putExtra("KEY_WORKSPEC_ID", str);
        intent.putExtra("KEY_NOTIFICATION_ID", mp2Var.c());
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", mp2Var.a());
        intent.putExtra("KEY_NOTIFICATION", mp2Var.b());
        intent.putExtra("KEY_WORKSPEC_ID", str);
        return intent;
    }

    public static Intent d(Context context) {
        Intent intent = new Intent(context, SystemForegroundService.class);
        intent.setAction("ACTION_STOP_FOREGROUND");
        return intent;
    }

    @Override // o.p49
    public void b(List list) {
        if (!list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                String str = (String) it2.next();
                gb4.c().a(k, String.format("Constraints unmet for WorkSpec %s", str), new Throwable[0]);
                this.b.C(str);
            }
        }
    }

    @Override // o.j62
    public void e(String str, boolean z) {
        boolean z2;
        Map.Entry entry;
        synchronized (this.d) {
            try {
                p59 p59Var = (p59) this.g.remove(str);
                if (p59Var != null) {
                    z2 = this.h.remove(p59Var);
                } else {
                    z2 = false;
                }
                if (z2) {
                    this.i.d(this.h);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        mp2 mp2Var = (mp2) this.f.remove(str);
        if (str.equals(this.e) && this.f.size() > 0) {
            Iterator it2 = this.f.entrySet().iterator();
            Object next = it2.next();
            while (true) {
                entry = (Map.Entry) next;
                if (!it2.hasNext()) {
                    break;
                }
                next = it2.next();
            }
            this.e = (String) entry.getKey();
            if (this.j != null) {
                mp2 mp2Var2 = (mp2) entry.getValue();
                this.j.d(mp2Var2.c(), mp2Var2.a(), mp2Var2.b());
                this.j.a(mp2Var2.c());
            }
        }
        b bVar = this.j;
        if (mp2Var != null && bVar != null) {
            gb4.c().a(k, String.format("Removing Notification (id: %s, workSpecId: %s ,notificationType: %s)", Integer.valueOf(mp2Var.c()), str, Integer.valueOf(mp2Var.a())), new Throwable[0]);
            bVar.a(mp2Var.c());
        }
    }

    @Override // o.p49
    public void f(List list) {
    }

    public final void g(Intent intent) {
        gb4.c().d(k, String.format("Stopping foreground work for %s", intent), new Throwable[0]);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        if (stringExtra != null && !TextUtils.isEmpty(stringExtra)) {
            this.b.k(UUID.fromString(stringExtra));
        }
    }

    public final void h(Intent intent) {
        int i = 0;
        int intExtra = intent.getIntExtra("KEY_NOTIFICATION_ID", 0);
        int intExtra2 = intent.getIntExtra("KEY_FOREGROUND_SERVICE_TYPE", 0);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        Notification notification = (Notification) intent.getParcelableExtra("KEY_NOTIFICATION");
        gb4.c().a(k, String.format("Notifying with (id: %s, workSpecId: %s, notificationType: %s)", Integer.valueOf(intExtra), stringExtra, Integer.valueOf(intExtra2)), new Throwable[0]);
        if (notification != null && this.j != null) {
            this.f.put(stringExtra, new mp2(intExtra, notification, intExtra2));
            if (TextUtils.isEmpty(this.e)) {
                this.e = stringExtra;
                this.j.d(intExtra, intExtra2, notification);
                return;
            }
            this.j.b(intExtra, notification);
            if (intExtra2 != 0 && Build.VERSION.SDK_INT >= 29) {
                for (Map.Entry entry : this.f.entrySet()) {
                    i |= ((mp2) entry.getValue()).a();
                }
                mp2 mp2Var = (mp2) this.f.get(this.e);
                if (mp2Var != null) {
                    this.j.d(mp2Var.c(), i, mp2Var.b());
                }
            }
        }
    }

    public final void i(Intent intent) {
        gb4.c().d(k, String.format("Started foreground service %s", intent), new Throwable[0]);
        this.c.b(new RunnableC0058a(this.b.u(), intent.getStringExtra("KEY_WORKSPEC_ID")));
    }

    public void j(Intent intent) {
        gb4.c().d(k, "Stopping foreground service", new Throwable[0]);
        b bVar = this.j;
        if (bVar != null) {
            bVar.stop();
        }
    }

    public void k() {
        this.j = null;
        synchronized (this.d) {
            this.i.e();
        }
        this.b.s().i(this);
    }

    public void l(Intent intent) {
        String action = intent.getAction();
        if ("ACTION_START_FOREGROUND".equals(action)) {
            i(intent);
            h(intent);
        } else if ("ACTION_NOTIFY".equals(action)) {
            h(intent);
        } else if ("ACTION_CANCEL_WORK".equals(action)) {
            g(intent);
        } else if ("ACTION_STOP_FOREGROUND".equals(action)) {
            j(intent);
        }
    }

    public void m(b bVar) {
        if (this.j != null) {
            gb4.c().b(k, "A callback already exists.", new Throwable[0]);
        } else {
            this.j = bVar;
        }
    }
}
