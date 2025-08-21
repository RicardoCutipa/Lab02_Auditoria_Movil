package o;

import java.util.concurrent.locks.LockSupport;
import kotlinx.coroutines.c;
/* loaded from: classes5.dex */
public abstract class d52 extends c52 {
    public abstract Thread G0();

    public void H0(long j, c.AbstractRunnableC0497c abstractRunnableC0497c) {
        kotlinx.coroutines.b.h.R0(j, abstractRunnableC0497c);
    }

    public final void I0() {
        dd8 dd8Var;
        Thread G0 = G0();
        if (Thread.currentThread() != G0) {
            q1 a = r1.a();
            if (a != null) {
                a.f(G0);
                dd8Var = dd8.a;
            } else {
                dd8Var = null;
            }
            if (dd8Var == null) {
                LockSupport.unpark(G0);
            }
        }
    }
}
