package o;

import java.util.concurrent.locks.LockSupport;
import kotlin.coroutines.CoroutineContext;
/* loaded from: classes5.dex */
public final class db0 extends g0 {
    public final Thread c;
    public final c52 d;

    public db0(CoroutineContext coroutineContext, Thread thread, c52 c52Var) {
        super(coroutineContext, true, true);
        this.c = thread;
        this.d = c52Var;
    }

    @Override // o.xt3
    public void L(Object obj) {
        dd8 dd8Var;
        if (!cr3.a(Thread.currentThread(), this.c)) {
            Thread thread = this.c;
            q1 a = r1.a();
            if (a != null) {
                a.f(thread);
                dd8Var = dd8.a;
            } else {
                dd8Var = null;
            }
            if (dd8Var == null) {
                LockSupport.unpark(thread);
            }
        }
    }

    public final Object Z0() {
        long j;
        dd8 dd8Var;
        q1 a = r1.a();
        if (a != null) {
            a.c();
        }
        try {
            c52 c52Var = this.d;
            zx0 zx0Var = null;
            if (c52Var != null) {
                c52.A0(c52Var, false, 1, null);
            }
            while (!Thread.interrupted()) {
                c52 c52Var2 = this.d;
                if (c52Var2 != null) {
                    j = c52Var2.D0();
                } else {
                    j = Long.MAX_VALUE;
                }
                if (!a()) {
                    q1 a2 = r1.a();
                    if (a2 != null) {
                        a2.b(this, j);
                        dd8Var = dd8.a;
                    } else {
                        dd8Var = null;
                    }
                    if (dd8Var == null) {
                        LockSupport.parkNanos(this, j);
                    }
                } else {
                    c52 c52Var3 = this.d;
                    if (c52Var3 != null) {
                        c52.r0(c52Var3, false, 1, null);
                    }
                    Object h = yt3.h(n0());
                    if (h instanceof zx0) {
                        zx0Var = (zx0) h;
                    }
                    if (zx0Var == null) {
                        return h;
                    }
                    throw zx0Var.a;
                }
            }
            InterruptedException interruptedException = new InterruptedException();
            O(interruptedException);
            throw interruptedException;
        } finally {
            q1 a3 = r1.a();
            if (a3 != null) {
                a3.g();
            }
        }
    }

    @Override // o.xt3
    public boolean r0() {
        return true;
    }
}
