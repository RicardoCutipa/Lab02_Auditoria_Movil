package o;

import kotlin.coroutines.CoroutineContext;
/* loaded from: classes5.dex */
public abstract class a61 {
    public static final void a(CoroutineContext coroutineContext, Throwable th) {
        try {
            z51 z51Var = (z51) coroutineContext.get(z51.t0);
            if (z51Var != null) {
                z51Var.handleException(coroutineContext, th);
            } else {
                kotlinx.coroutines.a.a(coroutineContext, th);
            }
        } catch (Throwable th2) {
            kotlinx.coroutines.a.a(coroutineContext, b(th, th2));
        }
    }

    public static final Throwable b(Throwable th, Throwable th2) {
        if (th == th2) {
            return th;
        }
        RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
        f62.a(runtimeException, th);
        return runtimeException;
    }
}
