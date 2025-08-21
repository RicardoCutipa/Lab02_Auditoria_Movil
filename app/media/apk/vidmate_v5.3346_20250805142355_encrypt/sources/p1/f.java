package p1;

import android.os.Handler;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public abstract class f {

    /* renamed from: d  reason: collision with root package name */
    public static volatile n1.o6 f3539d;

    /* renamed from: a  reason: collision with root package name */
    public final y4 f3540a;

    /* renamed from: b  reason: collision with root package name */
    public final z0.k f3541b;

    /* renamed from: c  reason: collision with root package name */
    public volatile long f3542c;

    public f(y4 y4Var) {
        a1.n.g(y4Var);
        this.f3540a = y4Var;
        this.f3541b = new z0.k(1, this, y4Var);
    }

    public abstract void a();

    public final void b(long j6) {
        c();
        if (j6 >= 0) {
            ((u1.a) this.f3540a.j()).getClass();
            this.f3542c = System.currentTimeMillis();
            if (!d().postDelayed(this.f3541b, j6)) {
                this.f3540a.k().f3767g.a(Long.valueOf(j6), "Failed to schedule delayed post. time");
            }
        }
    }

    public final void c() {
        this.f3542c = 0L;
        d().removeCallbacks(this.f3541b);
    }

    public final Handler d() {
        n1.o6 o6Var;
        if (f3539d != null) {
            return f3539d;
        }
        synchronized (f.class) {
            if (f3539d == null) {
                f3539d = new n1.o6(this.f3540a.l().getMainLooper());
            }
            o6Var = f3539d;
        }
        return o6Var;
    }
}
