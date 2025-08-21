package o;

import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
/* loaded from: classes5.dex */
public final class pu6 {
    public static final AtomicReference d = new AtomicReference();
    public final rx.d a;
    public final rx.d b;
    public final rx.d c;

    public pu6() {
        cn6 f = an6.c().f();
        rx.d g = f.g();
        if (g != null) {
            this.a = g;
        } else {
            this.a = cn6.a();
        }
        rx.d i = f.i();
        if (i != null) {
            this.b = i;
        } else {
            this.b = cn6.c();
        }
        rx.d j = f.j();
        if (j != null) {
            this.c = j;
        } else {
            this.c = cn6.e();
        }
    }

    public static rx.d a() {
        return xm6.f(c().a);
    }

    public static rx.d b(Executor executor) {
        return new p62(executor);
    }

    public static pu6 c() {
        while (true) {
            AtomicReference atomicReference = d;
            pu6 pu6Var = (pu6) atomicReference.get();
            if (pu6Var != null) {
                return pu6Var;
            }
            pu6 pu6Var2 = new pu6();
            if (f24.a(atomicReference, null, pu6Var2)) {
                return pu6Var2;
            }
            pu6Var2.e();
        }
    }

    public static rx.d d() {
        return xm6.k(c().b);
    }

    public static rx.d f() {
        return m78.a;
    }

    public synchronized void e() {
        try {
            rx.d dVar = this.a;
            if (dVar instanceof lu6) {
                ((lu6) dVar).shutdown();
            }
            rx.d dVar2 = this.b;
            if (dVar2 instanceof lu6) {
                ((lu6) dVar2).shutdown();
            }
            rx.d dVar3 = this.c;
            if (dVar3 instanceof lu6) {
                ((lu6) dVar3).shutdown();
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
