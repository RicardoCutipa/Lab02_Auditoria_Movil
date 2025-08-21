package o;

import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineContextKt;
import kotlinx.coroutines.internal.ThreadContextKt;
/* loaded from: classes5.dex */
public abstract class hn1 {
    public static final vt7 a = new vt7("UNDEFINED");
    public static final vt7 b = new vt7("REUSABLE_CLAIMED");

    public static final void b(Continuation continuation, Object obj, vu2 vu2Var) {
        yc8 yc8Var;
        if (continuation instanceof gn1) {
            gn1 gn1Var = (gn1) continuation;
            Object c = cy0.c(obj, vu2Var);
            if (gn1Var.d.n0(gn1Var.getContext())) {
                gn1Var.f = c;
                gn1Var.c = 1;
                gn1Var.d.e0(gn1Var.getContext(), gn1Var);
                return;
            }
            c52 b2 = z08.a.b();
            if (b2.B0()) {
                gn1Var.f = c;
                gn1Var.c = 1;
                b2.x0(gn1Var);
                return;
            }
            b2.z0(true);
            try {
                it3 it3Var = (it3) gn1Var.getContext().get(it3.u0);
                if (it3Var != null && !it3Var.isActive()) {
                    CancellationException k = it3Var.k();
                    gn1Var.b(c, k);
                    Result.a aVar = Result.Companion;
                    gn1Var.resumeWith(Result.m508constructorimpl(kotlin.c.a(k)));
                } else {
                    Continuation continuation2 = gn1Var.e;
                    Object obj2 = gn1Var.g;
                    CoroutineContext context = continuation2.getContext();
                    Object c2 = ThreadContextKt.c(context, obj2);
                    if (c2 != ThreadContextKt.a) {
                        yc8Var = CoroutineContextKt.g(continuation2, context, c2);
                    } else {
                        yc8Var = null;
                    }
                    gn1Var.e.resumeWith(obj);
                    dd8 dd8Var = dd8.a;
                    if (yc8Var == null || yc8Var.a1()) {
                        ThreadContextKt.a(context, c2);
                    }
                }
                do {
                } while (b2.E0());
            } finally {
                try {
                    return;
                } finally {
                }
            }
            return;
        }
        continuation.resumeWith(obj);
    }

    public static /* synthetic */ void c(Continuation continuation, Object obj, vu2 vu2Var, int i, Object obj2) {
        if ((i & 2) != 0) {
            vu2Var = null;
        }
        b(continuation, obj, vu2Var);
    }

    public static final boolean d(gn1 gn1Var) {
        dd8 dd8Var = dd8.a;
        c52 b2 = z08.a.b();
        if (b2.C0()) {
            return false;
        }
        if (b2.B0()) {
            gn1Var.f = dd8Var;
            gn1Var.c = 1;
            b2.x0(gn1Var);
            return true;
        }
        b2.z0(true);
        try {
            gn1Var.run();
            do {
            } while (b2.E0());
        } finally {
            try {
                return false;
            } finally {
            }
        }
        return false;
    }
}
