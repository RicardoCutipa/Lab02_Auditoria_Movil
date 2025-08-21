package o;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
/* loaded from: classes5.dex */
public abstract class d61 {
    public static final c61 a(CoroutineContext coroutineContext) {
        ux0 b;
        if (coroutineContext.get(it3.u0) == null) {
            b = vt3.b(null, 1, null);
            coroutineContext = coroutineContext.plus(b);
        }
        return new b51(coroutineContext);
    }

    public static final c61 b() {
        return new b51(ys7.b(null, 1, null).plus(nn1.c()));
    }

    public static final void c(c61 c61Var, CancellationException cancellationException) {
        it3 it3Var = (it3) c61Var.Z().get(it3.u0);
        if (it3Var != null) {
            it3Var.b(cancellationException);
            return;
        }
        throw new IllegalStateException(("Scope cannot be cancelled because it does not have a job: " + c61Var).toString());
    }

    public static /* synthetic */ void d(c61 c61Var, CancellationException cancellationException, int i, Object obj) {
        if ((i & 1) != 0) {
            cancellationException = null;
        }
        c(c61Var, cancellationException);
    }

    public static final Object e(jv2 jv2Var, Continuation continuation) {
        fv6 fv6Var = new fv6(continuation.getContext(), continuation);
        Object e = zc8.e(fv6Var, fv6Var, jv2Var);
        if (e == dr3.f()) {
            be1.c(continuation);
        }
        return e;
    }

    public static final void f(c61 c61Var) {
        tt3.g(c61Var.Z());
    }

    public static final boolean g(c61 c61Var) {
        it3 it3Var = (it3) c61Var.Z().get(it3.u0);
        if (it3Var != null) {
            return it3Var.isActive();
        }
        return true;
    }
}
