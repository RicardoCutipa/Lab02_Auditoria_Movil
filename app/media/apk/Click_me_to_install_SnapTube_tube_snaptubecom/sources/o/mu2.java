package o;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
/* loaded from: classes.dex */
public final class mu2 {
    public final Executor a;
    public final tu2 b;
    public final Object c;
    public int d;
    public boolean e;
    public boolean f;
    public final List g;
    public final Runnable h;

    public mu2(Executor executor, tu2 tu2Var) {
        cr3.f(executor, "executor");
        cr3.f(tu2Var, "reportFullyDrawn");
        this.a = executor;
        this.b = tu2Var;
        this.c = new Object();
        this.g = new ArrayList();
        this.h = new Runnable() { // from class: o.lu2
            @Override // java.lang.Runnable
            public final void run() {
                mu2.d(mu2.this);
            }
        };
    }

    public static final void d(mu2 mu2Var) {
        cr3.f(mu2Var, "this$0");
        synchronized (mu2Var.c) {
            try {
                mu2Var.e = false;
                if (mu2Var.d == 0 && !mu2Var.f) {
                    mu2Var.b.invoke();
                    mu2Var.b();
                }
                dd8 dd8Var = dd8.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() {
        synchronized (this.c) {
            try {
                this.f = true;
                for (tu2 tu2Var : this.g) {
                    tu2Var.invoke();
                }
                this.g.clear();
                dd8 dd8Var = dd8.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean c() {
        boolean z;
        synchronized (this.c) {
            z = this.f;
        }
        return z;
    }
}
