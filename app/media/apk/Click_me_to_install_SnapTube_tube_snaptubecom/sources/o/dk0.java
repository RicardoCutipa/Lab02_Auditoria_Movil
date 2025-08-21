package o;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.JobCancellationException;
/* loaded from: classes5.dex */
public abstract class dk0 extends g0 implements yj0 {
    public final yj0 c;

    public dk0(CoroutineContext coroutineContext, yj0 yj0Var, boolean z, boolean z2) {
        super(coroutineContext, z, z2);
        this.c = yj0Var;
    }

    @Override // o.n27
    public boolean C(Throwable th) {
        return this.c.C(th);
    }

    @Override // o.n27
    public Object E(Object obj, Continuation continuation) {
        return this.c.E(obj, continuation);
    }

    @Override // o.n27
    public boolean F() {
        return this.c.F();
    }

    @Override // o.xt3
    public void Q(Throwable th) {
        CancellationException O0 = xt3.O0(this, th, null, 1, null);
        this.c.b(O0);
        O(O0);
    }

    public final yj0 a1() {
        return this.c;
    }

    @Override // o.xt3, o.it3
    public final void b(CancellationException cancellationException) {
        if (isCancelled()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new JobCancellationException(T(), null, this);
        }
        Q(cancellationException);
    }

    @Override // o.n27
    public void h(vu2 vu2Var) {
        this.c.h(vu2Var);
    }

    @Override // o.fd6
    public jk0 iterator() {
        return this.c.iterator();
    }

    @Override // o.n27
    public Object n(Object obj) {
        return this.c.n(obj);
    }

    @Override // o.fd6
    public w17 p() {
        return this.c.p();
    }

    @Override // o.fd6
    public w17 q() {
        return this.c.q();
    }

    @Override // o.fd6
    public Object s() {
        return this.c.s();
    }

    @Override // o.fd6
    public Object z(Continuation continuation) {
        Object z = this.c.z(continuation);
        dr3.f();
        return z;
    }

    public final yj0 Z0() {
        return this;
    }
}
