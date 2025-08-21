package o;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
/* loaded from: classes5.dex */
public abstract class q69 {
    public static final Object a(Continuation continuation) {
        gn1 gn1Var;
        Object obj;
        CoroutineContext context = continuation.getContext();
        tt3.g(context);
        Continuation d = IntrinsicsKt__IntrinsicsJvmKt.d(continuation);
        if (d instanceof gn1) {
            gn1Var = (gn1) d;
        } else {
            gn1Var = null;
        }
        if (gn1Var == null) {
            obj = dd8.a;
        } else {
            if (gn1Var.d.n0(context)) {
                gn1Var.n(context, dd8.a);
            } else {
                p69 p69Var = new p69();
                CoroutineContext plus = context.plus(p69Var);
                dd8 dd8Var = dd8.a;
                gn1Var.n(plus, dd8Var);
                if (p69Var.b) {
                    if (hn1.d(gn1Var)) {
                        obj = dr3.f();
                    } else {
                        obj = dd8Var;
                    }
                }
            }
            obj = dr3.f();
        }
        if (obj == dr3.f()) {
            be1.c(continuation);
        }
        if (obj == dr3.f()) {
            return obj;
        }
        return dd8.a;
    }
}
