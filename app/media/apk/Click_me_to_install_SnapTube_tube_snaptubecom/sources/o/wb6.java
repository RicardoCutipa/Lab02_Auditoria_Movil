package o;

import android.content.Context;
import com.google.firebase.perf.metrics.resource.ResourceType;
import com.google.firebase.perf.util.Constants$TraceNames;
import com.google.firebase.perf.util.Timer;
import com.google.firebase.perf.v1.SessionVerbosity;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
/* loaded from: classes2.dex */
public final class wb6 {
    public final h11 a;
    public final float b;
    public final float c;
    public a d;
    public a e;
    public boolean f;

    /* loaded from: classes2.dex */
    public static class a {
        public static final oh k = oh.e();
        public static final long l = TimeUnit.SECONDS.toMicros(1);
        public final wt0 a;
        public final boolean b;
        public Timer c;
        public ub6 d;
        public long e;
        public double f;
        public ub6 g;
        public ub6 h;
        public long i;
        public long j;

        public a(ub6 ub6Var, long j, wt0 wt0Var, h11 h11Var, String str, boolean z) {
            this.a = wt0Var;
            this.e = j;
            this.d = ub6Var;
            this.f = j;
            this.c = wt0Var.a();
            g(h11Var, str, z);
            this.b = z;
        }

        public static long c(h11 h11Var, String str) {
            if (str == ResourceType.TRACE) {
                return h11Var.E();
            }
            return h11Var.q();
        }

        public static long d(h11 h11Var, String str) {
            if (str == ResourceType.TRACE) {
                return h11Var.t();
            }
            return h11Var.t();
        }

        public static long e(h11 h11Var, String str) {
            if (str == ResourceType.TRACE) {
                return h11Var.F();
            }
            return h11Var.r();
        }

        public static long f(h11 h11Var, String str) {
            if (str == ResourceType.TRACE) {
                return h11Var.t();
            }
            return h11Var.t();
        }

        public synchronized void a(boolean z) {
            ub6 ub6Var;
            long j;
            try {
                if (z) {
                    ub6Var = this.g;
                } else {
                    ub6Var = this.h;
                }
                this.d = ub6Var;
                if (z) {
                    j = this.i;
                } else {
                    j = this.j;
                }
                this.e = j;
            } catch (Throwable th) {
                throw th;
            }
        }

        public synchronized boolean b(com.google.firebase.perf.v1.g gVar) {
            try {
                Timer a = this.a.a();
                double d = (this.c.d(a) * this.d.a()) / l;
                if (d > 0.0d) {
                    this.f = Math.min(this.f + d, this.e);
                    this.c = a;
                }
                double d2 = this.f;
                if (d2 >= 1.0d) {
                    this.f = d2 - 1.0d;
                    return true;
                }
                if (this.b) {
                    k.j("Exceeded log rate limit, dropping the log.");
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }

        public final void g(h11 h11Var, String str, boolean z) {
            long f = f(h11Var, str);
            long e = e(h11Var, str);
            TimeUnit timeUnit = TimeUnit.SECONDS;
            ub6 ub6Var = new ub6(e, f, timeUnit);
            this.g = ub6Var;
            this.i = e;
            if (z) {
                k.b("Foreground %s logging rate:%f, burst capacity:%d", str, ub6Var, Long.valueOf(e));
            }
            long d = d(h11Var, str);
            long c = c(h11Var, str);
            ub6 ub6Var2 = new ub6(c, d, timeUnit);
            this.h = ub6Var2;
            this.j = c;
            if (z) {
                k.b("Background %s logging rate:%f, capacity:%d", str, ub6Var2, Long.valueOf(c));
            }
        }
    }

    public wb6(Context context, ub6 ub6Var, long j) {
        this(ub6Var, j, new wt0(), b(), b(), h11.g());
        this.f = fj8.b(context);
    }

    public static float b() {
        return new Random().nextFloat();
    }

    public void a(boolean z) {
        this.d.a(z);
        this.e.a(z);
    }

    public final boolean c(List list) {
        if (list.size() <= 0 || ((com.google.firebase.perf.v1.h) list.get(0)).m() <= 0 || ((com.google.firebase.perf.v1.h) list.get(0)).l(0) != SessionVerbosity.GAUGES_AND_SYSTEM_EVENTS) {
            return false;
        }
        return true;
    }

    public final boolean d() {
        if (this.c < this.a.f()) {
            return true;
        }
        return false;
    }

    public final boolean e() {
        if (this.b < this.a.s()) {
            return true;
        }
        return false;
    }

    public final boolean f() {
        if (this.b < this.a.G()) {
            return true;
        }
        return false;
    }

    public boolean g(com.google.firebase.perf.v1.g gVar) {
        if (!j(gVar)) {
            return false;
        }
        if (gVar.b()) {
            return !this.e.b(gVar);
        }
        if (!gVar.e()) {
            return true;
        }
        return !this.d.b(gVar);
    }

    public boolean h(com.google.firebase.perf.v1.g gVar) {
        if (gVar.e() && !f() && !c(gVar.f().F())) {
            return false;
        }
        if (i(gVar) && !d() && !c(gVar.f().F())) {
            return false;
        }
        if (gVar.b() && !e() && !c(gVar.c().B())) {
            return false;
        }
        return true;
    }

    public boolean i(com.google.firebase.perf.v1.g gVar) {
        if (gVar.e() && gVar.f().E().startsWith("_st_") && gVar.f().u("Hosting_activity")) {
            return true;
        }
        return false;
    }

    public boolean j(com.google.firebase.perf.v1.g gVar) {
        if ((gVar.e() && ((gVar.f().E().equals(Constants$TraceNames.FOREGROUND_TRACE_NAME.toString()) || gVar.f().E().equals(Constants$TraceNames.BACKGROUND_TRACE_NAME.toString())) && gVar.f().x() > 0)) || gVar.a()) {
            return false;
        }
        return true;
    }

    public wb6(ub6 ub6Var, long j, wt0 wt0Var, float f, float f2, h11 h11Var) {
        this.d = null;
        this.e = null;
        boolean z = false;
        this.f = false;
        fj8.a(0.0f <= f && f < 1.0f, "Sampling bucket ID should be in range [0.0f, 1.0f).");
        if (0.0f <= f2 && f2 < 1.0f) {
            z = true;
        }
        fj8.a(z, "Fragment sampling bucket ID should be in range [0.0f, 1.0f).");
        this.b = f;
        this.c = f2;
        this.a = h11Var;
        this.d = new a(ub6Var, j, wt0Var, h11Var, ResourceType.TRACE, this.f);
        this.e = new a(ub6Var, j, wt0Var, h11Var, ResourceType.NETWORK, this.f);
    }
}
