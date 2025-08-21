package o;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
/* loaded from: classes5.dex */
public abstract class yi1 {
    public static final Object a(long j, Continuation continuation) {
        if (j <= 0) {
            return dd8.a;
        }
        kh0 kh0Var = new kh0(IntrinsicsKt__IntrinsicsJvmKt.d(continuation), 1);
        kh0Var.y();
        if (j < Long.MAX_VALUE) {
            b(kh0Var.getContext()).Z(j, kh0Var);
        }
        Object u = kh0Var.u();
        if (u == dr3.f()) {
            be1.c(continuation);
        }
        if (u == dr3.f()) {
            return u;
        }
        return dd8.a;
    }

    public static final wi1 b(CoroutineContext coroutineContext) {
        wi1 wi1Var;
        CoroutineContext.a aVar = coroutineContext.get(kotlin.coroutines.c.r0);
        if (aVar instanceof wi1) {
            wi1Var = (wi1) aVar;
        } else {
            wi1Var = null;
        }
        if (wi1Var == null) {
            return uf1.a();
        }
        return wi1Var;
    }
}
