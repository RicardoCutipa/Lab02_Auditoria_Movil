package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import o.c59;
import o.gb4;
import o.ix8;
import o.j62;
import o.m37;
import o.rx7;
import o.s46;
import o.w59;
/* loaded from: classes.dex */
public class d implements j62 {
    public static final String k = gb4.f("SystemAlarmDispatcher");
    public final Context a;
    public final rx7 b;
    public final w59 c;
    public final s46 d;
    public final c59 e;
    public final androidx.work.impl.background.systemalarm.a f;
    public final Handler g;
    public final List h;
    public Intent i;
    public c j;

    /* loaded from: classes.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d dVar;
            RunnableC0057d runnableC0057d;
            synchronized (d.this.h) {
                d dVar2 = d.this;
                dVar2.i = (Intent) dVar2.h.get(0);
            }
            Intent intent = d.this.i;
            if (intent != null) {
                String action = intent.getAction();
                int intExtra = d.this.i.getIntExtra("KEY_START_ID", 0);
                gb4 c = gb4.c();
                String str = d.k;
                c.a(str, String.format("Processing command %s, %s", d.this.i, Integer.valueOf(intExtra)), new Throwable[0]);
                PowerManager.WakeLock b = ix8.b(d.this.a, String.format("%s (%s)", action, Integer.valueOf(intExtra)));
                try {
                    gb4.c().a(str, String.format("Acquiring operation wake lock (%s) %s", action, b), new Throwable[0]);
                    b.acquire();
                    d dVar3 = d.this;
                    dVar3.f.p(dVar3.i, intExtra, dVar3);
                    gb4.c().a(str, String.format("Releasing operation wake lock (%s) %s", action, b), new Throwable[0]);
                    b.release();
                    dVar = d.this;
                    runnableC0057d = new RunnableC0057d(dVar);
                } catch (Throwable th) {
                    try {
                        gb4 c2 = gb4.c();
                        String str2 = d.k;
                        c2.b(str2, "Unexpected error in onHandleIntent", th);
                        gb4.c().a(str2, String.format("Releasing operation wake lock (%s) %s", action, b), new Throwable[0]);
                        b.release();
                        dVar = d.this;
                        runnableC0057d = new RunnableC0057d(dVar);
                    } catch (Throwable th2) {
                        gb4.c().a(d.k, String.format("Releasing operation wake lock (%s) %s", action, b), new Throwable[0]);
                        b.release();
                        d dVar4 = d.this;
                        dVar4.k(new RunnableC0057d(dVar4));
                        throw th2;
                    }
                }
                dVar.k(runnableC0057d);
            }
        }
    }

    /* loaded from: classes.dex */
    public static class b implements Runnable {
        public final d a;
        public final Intent b;
        public final int c;

        public b(d dVar, Intent intent, int i) {
            this.a = dVar;
            this.b = intent;
            this.c = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.a(this.b, this.c);
        }
    }

    /* loaded from: classes.dex */
    public interface c {
        void c();
    }

    /* renamed from: androidx.work.impl.background.systemalarm.d$d  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class RunnableC0057d implements Runnable {
        public final d a;

        public RunnableC0057d(d dVar) {
            this.a = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.c();
        }
    }

    public d(Context context) {
        this(context, null, null);
    }

    public boolean a(Intent intent, int i) {
        gb4 c2 = gb4.c();
        String str = k;
        c2.a(str, String.format("Adding command %s (%s)", intent, Integer.valueOf(i)), new Throwable[0]);
        b();
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            gb4.c().h(str, "Unknown command. Ignoring", new Throwable[0]);
            return false;
        } else if ("ACTION_CONSTRAINTS_CHANGED".equals(action) && i("ACTION_CONSTRAINTS_CHANGED")) {
            return false;
        } else {
            intent.putExtra("KEY_START_ID", i);
            synchronized (this.h) {
                try {
                    boolean z = !this.h.isEmpty();
                    this.h.add(intent);
                    if (!z) {
                        l();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return true;
        }
    }

    public final void b() {
        if (this.g.getLooper().getThread() == Thread.currentThread()) {
            return;
        }
        throw new IllegalStateException("Needs to be invoked on the main thread.");
    }

    public void c() {
        gb4 c2 = gb4.c();
        String str = k;
        c2.a(str, "Checking if commands are complete.", new Throwable[0]);
        b();
        synchronized (this.h) {
            try {
                if (this.i != null) {
                    gb4.c().a(str, String.format("Removing command %s", this.i), new Throwable[0]);
                    if (((Intent) this.h.remove(0)).equals(this.i)) {
                        this.i = null;
                    } else {
                        throw new IllegalStateException("Dequeue-d command is not the first.");
                    }
                }
                m37 backgroundExecutor = this.b.getBackgroundExecutor();
                if (!this.f.o() && this.h.isEmpty() && !backgroundExecutor.a()) {
                    gb4.c().a(str, "No more commands & intents.", new Throwable[0]);
                    c cVar = this.j;
                    if (cVar != null) {
                        cVar.c();
                    }
                } else if (!this.h.isEmpty()) {
                    l();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public s46 d() {
        return this.d;
    }

    @Override // o.j62
    public void e(String str, boolean z) {
        k(new b(this, androidx.work.impl.background.systemalarm.a.c(this.a, str, z), 0));
    }

    public rx7 f() {
        return this.b;
    }

    public c59 g() {
        return this.e;
    }

    public w59 h() {
        return this.c;
    }

    public final boolean i(String str) {
        b();
        synchronized (this.h) {
            try {
                for (Intent intent : this.h) {
                    if (str.equals(intent.getAction())) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void j() {
        gb4.c().a(k, "Destroying SystemAlarmDispatcher", new Throwable[0]);
        this.d.i(this);
        this.c.a();
        this.j = null;
    }

    public void k(Runnable runnable) {
        this.g.post(runnable);
    }

    public final void l() {
        b();
        PowerManager.WakeLock b2 = ix8.b(this.a, "ProcessCommand");
        try {
            b2.acquire();
            this.e.v().b(new a());
        } finally {
            b2.release();
        }
    }

    public void m(c cVar) {
        if (this.j != null) {
            gb4.c().b(k, "A completion listener for SystemAlarmDispatcher already exists.", new Throwable[0]);
        } else {
            this.j = cVar;
        }
    }

    public d(Context context, s46 s46Var, c59 c59Var) {
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext;
        this.f = new androidx.work.impl.background.systemalarm.a(applicationContext);
        this.c = new w59();
        c59Var = c59Var == null ? c59.q(context) : c59Var;
        this.e = c59Var;
        s46Var = s46Var == null ? c59Var.s() : s46Var;
        this.d = s46Var;
        this.b = c59Var.v();
        s46Var.c(this);
        this.h = new ArrayList();
        this.i = null;
        this.g = new Handler(Looper.getMainLooper());
    }
}
