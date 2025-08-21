package o;

import java.util.concurrent.Executor;
/* loaded from: classes.dex */
public class at extends sx7 {
    public static volatile at c;
    public static final Executor d = new Executor() { // from class: o.ys
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            at.i(runnable);
        }
    };
    public static final Executor e = new Executor() { // from class: o.zs
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            at.j(runnable);
        }
    };
    public sx7 a;
    public final sx7 b;

    public at() {
        hi1 hi1Var = new hi1();
        this.b = hi1Var;
        this.a = hi1Var;
    }

    public static Executor g() {
        return e;
    }

    public static at h() {
        if (c != null) {
            return c;
        }
        synchronized (at.class) {
            try {
                if (c == null) {
                    c = new at();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c;
    }

    public static /* synthetic */ void i(Runnable runnable) {
        h().d(runnable);
    }

    public static /* synthetic */ void j(Runnable runnable) {
        h().a(runnable);
    }

    @Override // o.sx7
    public void a(Runnable runnable) {
        this.a.a(runnable);
    }

    @Override // o.sx7
    public boolean c() {
        return this.a.c();
    }

    @Override // o.sx7
    public void d(Runnable runnable) {
        this.a.d(runnable);
    }
}
