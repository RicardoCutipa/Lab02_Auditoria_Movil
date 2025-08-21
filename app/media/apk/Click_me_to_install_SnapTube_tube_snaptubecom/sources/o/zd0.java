package o;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.c;
import kotlinx.coroutines.CoroutineContextKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.internal.ThreadContextKt;
/* loaded from: classes5.dex */
public abstract /* synthetic */ class zd0 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [o.qi1, java.lang.Object, o.g0] */
    public static final qi1 a(c61 c61Var, CoroutineContext coroutineContext, CoroutineStart coroutineStart, jv2 jv2Var) {
        l14 l14Var;
        CoroutineContext e = CoroutineContextKt.e(c61Var, coroutineContext);
        if (coroutineStart.isLazy()) {
            l14Var = new l14(e, jv2Var);
        } else {
            l14Var = new ri1(e, true);
        }
        l14Var.Y0(coroutineStart, l14Var, jv2Var);
        return l14Var;
    }

    public static /* synthetic */ qi1 b(c61 c61Var, CoroutineContext coroutineContext, CoroutineStart coroutineStart, jv2 jv2Var, int i, Object obj) {
        if ((i & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        if ((i & 2) != 0) {
            coroutineStart = CoroutineStart.DEFAULT;
        }
        return xd0.a(c61Var, coroutineContext, coroutineStart, jv2Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, o.g0, o.it3] */
    public static final it3 c(c61 c61Var, CoroutineContext coroutineContext, CoroutineStart coroutineStart, jv2 jv2Var) {
        p14 p14Var;
        CoroutineContext e = CoroutineContextKt.e(c61Var, coroutineContext);
        if (coroutineStart.isLazy()) {
            p14Var = new p14(e, jv2Var);
        } else {
            p14Var = new qm7(e, true);
        }
        p14Var.Y0(coroutineStart, p14Var, jv2Var);
        return p14Var;
    }

    public static /* synthetic */ it3 d(c61 c61Var, CoroutineContext coroutineContext, CoroutineStart coroutineStart, jv2 jv2Var, int i, Object obj) {
        if ((i & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        if ((i & 2) != 0) {
            coroutineStart = CoroutineStart.DEFAULT;
        }
        return xd0.c(c61Var, coroutineContext, coroutineStart, jv2Var);
    }

    public static final Object e(CoroutineContext coroutineContext, jv2 jv2Var, Continuation continuation) {
        Object a1;
        CoroutineContext context = continuation.getContext();
        CoroutineContext d = CoroutineContextKt.d(context, coroutineContext);
        tt3.g(d);
        if (d == context) {
            fv6 fv6Var = new fv6(d, continuation);
            a1 = zc8.e(fv6Var, fv6Var, jv2Var);
        } else {
            c.b bVar = kotlin.coroutines.c.r0;
            if (cr3.a(d.get(bVar), context.get(bVar))) {
                yc8 yc8Var = new yc8(d, continuation);
                Object c = ThreadContextKt.c(d, null);
                try {
                    Object e = zc8.e(yc8Var, yc8Var, jv2Var);
                    ThreadContextKt.a(d, c);
                    a1 = e;
                } catch (Throwable th) {
                    ThreadContextKt.a(d, c);
                    throw th;
                }
            } else {
                in1 in1Var = new in1(d, continuation);
                oh0.e(jv2Var, in1Var, in1Var, null, 4, null);
                a1 = in1Var.a1();
            }
        }
        if (a1 == dr3.f()) {
            be1.c(continuation);
        }
        return a1;
    }
}
