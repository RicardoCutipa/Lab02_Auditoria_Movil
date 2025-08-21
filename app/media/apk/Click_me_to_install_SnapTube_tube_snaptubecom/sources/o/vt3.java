package o;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.CoroutineContext;
/* loaded from: classes5.dex */
public abstract /* synthetic */ class vt3 {
    public static final ux0 a(it3 it3Var) {
        return new lt3(it3Var);
    }

    public static /* synthetic */ ux0 b(it3 it3Var, int i, Object obj) {
        if ((i & 1) != 0) {
            it3Var = null;
        }
        return tt3.a(it3Var);
    }

    public static final void c(CoroutineContext coroutineContext, CancellationException cancellationException) {
        it3 it3Var = (it3) coroutineContext.get(it3.u0);
        if (it3Var != null) {
            it3Var.b(cancellationException);
        }
    }

    public static /* synthetic */ void d(CoroutineContext coroutineContext, CancellationException cancellationException, int i, Object obj) {
        if ((i & 1) != 0) {
            cancellationException = null;
        }
        tt3.c(coroutineContext, cancellationException);
    }

    public static final go1 e(it3 it3Var, go1 go1Var) {
        return it3Var.g0(new jo1(go1Var));
    }

    public static final void f(CoroutineContext coroutineContext) {
        it3 it3Var = (it3) coroutineContext.get(it3.u0);
        if (it3Var != null) {
            tt3.h(it3Var);
        }
    }

    public static final void g(it3 it3Var) {
        if (it3Var.isActive()) {
            return;
        }
        throw it3Var.k();
    }
}
