package o;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.CoroutineContextKt;
import kotlinx.coroutines.CoroutineStart;
/* loaded from: classes5.dex */
public abstract /* synthetic */ class yd0 {
    public static final Object a(CoroutineContext coroutineContext, jv2 jv2Var) {
        c52 c52Var;
        c52 a;
        CoroutineContext e;
        Thread currentThread = Thread.currentThread();
        kotlin.coroutines.c cVar = (kotlin.coroutines.c) coroutineContext.get(kotlin.coroutines.c.r0);
        if (cVar == null) {
            a = z08.a.b();
            e = CoroutineContextKt.e(oy2.a, coroutineContext.plus(a));
        } else {
            c52 c52Var2 = null;
            if (cVar instanceof c52) {
                c52Var = (c52) cVar;
            } else {
                c52Var = null;
            }
            if (c52Var != null) {
                if (c52Var.F0()) {
                    c52Var2 = c52Var;
                }
                if (c52Var2 != null) {
                    a = c52Var2;
                    e = CoroutineContextKt.e(oy2.a, coroutineContext);
                }
            }
            a = z08.a.a();
            e = CoroutineContextKt.e(oy2.a, coroutineContext);
        }
        db0 db0Var = new db0(e, currentThread, a);
        db0Var.Y0(CoroutineStart.DEFAULT, db0Var, jv2Var);
        return db0Var.Z0();
    }

    public static /* synthetic */ Object b(CoroutineContext coroutineContext, jv2 jv2Var, int i, Object obj) {
        if ((i & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        return xd0.e(coroutineContext, jv2Var);
    }
}
