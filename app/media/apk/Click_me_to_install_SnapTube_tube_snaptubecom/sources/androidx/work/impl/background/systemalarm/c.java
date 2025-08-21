package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import androidx.work.impl.background.systemalarm.d;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import java.util.Collections;
import java.util.List;
import o.gb4;
import o.ix8;
import o.j62;
import o.p49;
import o.p59;
import o.q49;
import o.w59;
/* loaded from: classes.dex */
public class c implements p49, j62, w59.b {
    public static final String j = gb4.f("DelayMetCommandHandler");
    public final Context a;
    public final int b;
    public final String c;
    public final d d;
    public final q49 e;
    public PowerManager.WakeLock h;
    public boolean i = false;
    public int g = 0;
    public final Object f = new Object();

    public c(Context context, int i, String str, d dVar) {
        this.a = context;
        this.b = i;
        this.d = dVar;
        this.c = str;
        this.e = new q49(context, dVar.f(), this);
    }

    @Override // o.w59.b
    public void a(String str) {
        gb4.c().a(j, String.format("Exceeded time limits on execution for %s", str), new Throwable[0]);
        g();
    }

    @Override // o.p49
    public void b(List list) {
        g();
    }

    public final void c() {
        synchronized (this.f) {
            try {
                this.e.e();
                this.d.h().c(this.c);
                PowerManager.WakeLock wakeLock = this.h;
                if (wakeLock != null && wakeLock.isHeld()) {
                    gb4.c().a(j, String.format("Releasing wakelock %s for WorkSpec %s", this.h, this.c), new Throwable[0]);
                    this.h.release();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void d() {
        this.h = ix8.b(this.a, String.format("%s (%s)", this.c, Integer.valueOf(this.b)));
        gb4 c = gb4.c();
        String str = j;
        c.a(str, String.format("Acquiring wakelock %s for WorkSpec %s", this.h, this.c), new Throwable[0]);
        this.h.acquire();
        p59 g = this.d.g().u().r().g(this.c);
        if (g == null) {
            g();
            return;
        }
        boolean b = g.b();
        this.i = b;
        if (!b) {
            gb4.c().a(str, String.format("No constraints for %s", this.c), new Throwable[0]);
            f(Collections.singletonList(this.c));
            return;
        }
        this.e.d(Collections.singletonList(g));
    }

    @Override // o.j62
    public void e(String str, boolean z) {
        gb4.c().a(j, String.format("onExecuted %s, %s", str, Boolean.valueOf(z)), new Throwable[0]);
        c();
        if (z) {
            Intent f = a.f(this.a, this.c);
            d dVar = this.d;
            dVar.k(new d.b(dVar, f, this.b));
        }
        if (this.i) {
            Intent a = a.a(this.a);
            d dVar2 = this.d;
            dVar2.k(new d.b(dVar2, a, this.b));
        }
    }

    @Override // o.p49
    public void f(List list) {
        if (!list.contains(this.c)) {
            return;
        }
        synchronized (this.f) {
            try {
                if (this.g == 0) {
                    this.g = 1;
                    gb4.c().a(j, String.format("onAllConstraintsMet for %s", this.c), new Throwable[0]);
                    if (this.d.d().j(this.c)) {
                        this.d.h().b(this.c, TTAdConstant.AD_MAX_EVENT_TIME, this);
                    } else {
                        c();
                    }
                } else {
                    gb4.c().a(j, String.format("Already started work for %s", this.c), new Throwable[0]);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void g() {
        synchronized (this.f) {
            try {
                if (this.g < 2) {
                    this.g = 2;
                    gb4 c = gb4.c();
                    String str = j;
                    c.a(str, String.format("Stopping work for WorkSpec %s", this.c), new Throwable[0]);
                    Intent g = a.g(this.a, this.c);
                    d dVar = this.d;
                    dVar.k(new d.b(dVar, g, this.b));
                    if (this.d.d().g(this.c)) {
                        gb4.c().a(str, String.format("WorkSpec %s needs to be rescheduled", this.c), new Throwable[0]);
                        Intent f = a.f(this.a, this.c);
                        d dVar2 = this.d;
                        dVar2.k(new d.b(dVar2, f, this.b));
                    } else {
                        gb4.c().a(str, String.format("Processor does not have WorkSpec %s. No need to reschedule ", this.c), new Throwable[0]);
                    }
                } else {
                    gb4.c().a(j, String.format("Already stopped work for %s", this.c), new Throwable[0]);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
