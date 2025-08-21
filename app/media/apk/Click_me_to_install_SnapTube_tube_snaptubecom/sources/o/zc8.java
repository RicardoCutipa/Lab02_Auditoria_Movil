package o;

import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.internal.ThreadContextKt;
/* loaded from: classes5.dex */
public abstract class zc8 {
    public static final void a(vu2 vu2Var, Continuation continuation) {
        Continuation a = be1.a(continuation);
        try {
            CoroutineContext context = continuation.getContext();
            Object c = ThreadContextKt.c(context, null);
            Object invoke = ((vu2) ma8.e(vu2Var, 1)).invoke(a);
            ThreadContextKt.a(context, c);
            if (invoke != dr3.f()) {
                a.resumeWith(Result.m508constructorimpl(invoke));
            }
        } catch (Throwable th) {
            Result.a aVar = Result.Companion;
            a.resumeWith(Result.m508constructorimpl(kotlin.c.a(th)));
        }
    }

    public static final void b(jv2 jv2Var, Object obj, Continuation continuation) {
        Continuation a = be1.a(continuation);
        try {
            CoroutineContext context = continuation.getContext();
            Object c = ThreadContextKt.c(context, null);
            Object invoke = ((jv2) ma8.e(jv2Var, 2)).invoke(obj, a);
            ThreadContextKt.a(context, c);
            if (invoke != dr3.f()) {
                a.resumeWith(Result.m508constructorimpl(invoke));
            }
        } catch (Throwable th) {
            Result.a aVar = Result.Companion;
            a.resumeWith(Result.m508constructorimpl(kotlin.c.a(th)));
        }
    }

    public static final void c(vu2 vu2Var, Continuation continuation) {
        Continuation a = be1.a(continuation);
        try {
            Object invoke = ((vu2) ma8.e(vu2Var, 1)).invoke(a);
            if (invoke != dr3.f()) {
                a.resumeWith(Result.m508constructorimpl(invoke));
            }
        } catch (Throwable th) {
            Result.a aVar = Result.Companion;
            a.resumeWith(Result.m508constructorimpl(kotlin.c.a(th)));
        }
    }

    public static final void d(jv2 jv2Var, Object obj, Continuation continuation) {
        Continuation a = be1.a(continuation);
        try {
            Object invoke = ((jv2) ma8.e(jv2Var, 2)).invoke(obj, a);
            if (invoke != dr3.f()) {
                a.resumeWith(Result.m508constructorimpl(invoke));
            }
        } catch (Throwable th) {
            Result.a aVar = Result.Companion;
            a.resumeWith(Result.m508constructorimpl(kotlin.c.a(th)));
        }
    }

    public static final Object e(fv6 fv6Var, Object obj, jv2 jv2Var) {
        Object zx0Var;
        try {
            zx0Var = ((jv2) ma8.e(jv2Var, 2)).invoke(obj, fv6Var);
        } catch (Throwable th) {
            zx0Var = new zx0(th, false, 2, null);
        }
        if (zx0Var == dr3.f()) {
            return dr3.f();
        }
        Object w0 = fv6Var.w0(zx0Var);
        if (w0 == yt3.b) {
            return dr3.f();
        }
        if (!(w0 instanceof zx0)) {
            return yt3.h(w0);
        }
        throw ((zx0) w0).a;
    }

    public static final Object f(fv6 fv6Var, Object obj, jv2 jv2Var) {
        Object zx0Var;
        try {
            zx0Var = ((jv2) ma8.e(jv2Var, 2)).invoke(obj, fv6Var);
        } catch (Throwable th) {
            zx0Var = new zx0(th, false, 2, null);
        }
        if (zx0Var == dr3.f()) {
            return dr3.f();
        }
        Object w0 = fv6Var.w0(zx0Var);
        if (w0 == yt3.b) {
            return dr3.f();
        }
        if (w0 instanceof zx0) {
            Throwable th2 = ((zx0) w0).a;
            if ((th2 instanceof TimeoutCancellationException) && ((TimeoutCancellationException) th2).coroutine == fv6Var) {
                if (zx0Var instanceof zx0) {
                    throw ((zx0) zx0Var).a;
                }
            } else {
                throw th2;
            }
        } else {
            zx0Var = yt3.h(w0);
        }
        return zx0Var;
    }
}
