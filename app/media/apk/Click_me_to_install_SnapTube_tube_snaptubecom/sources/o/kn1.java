package o;

import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineContextKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.internal.ThreadContextKt;
/* loaded from: classes5.dex */
public abstract class kn1 {
    public static final void a(jn1 jn1Var, int i) {
        boolean z;
        Continuation c = jn1Var.c();
        if (i == 4) {
            z = true;
        } else {
            z = false;
        }
        if (!z && (c instanceof gn1) && b(i) == b(jn1Var.c)) {
            CoroutineDispatcher coroutineDispatcher = ((gn1) c).d;
            CoroutineContext context = c.getContext();
            if (coroutineDispatcher.n0(context)) {
                coroutineDispatcher.e0(context, jn1Var);
                return;
            } else {
                e(jn1Var);
                return;
            }
        }
        d(jn1Var, c, z);
    }

    public static final boolean b(int i) {
        if (i == 1 || i == 2) {
            return true;
        }
        return false;
    }

    public static final boolean c(int i) {
        if (i == 2) {
            return true;
        }
        return false;
    }

    public static final void d(jn1 jn1Var, Continuation continuation, boolean z) {
        Object f;
        yc8 yc8Var;
        boolean a1;
        Object h = jn1Var.h();
        Throwable d = jn1Var.d(h);
        if (d != null) {
            Result.a aVar = Result.Companion;
            f = kotlin.c.a(d);
        } else {
            Result.a aVar2 = Result.Companion;
            f = jn1Var.f(h);
        }
        Object m508constructorimpl = Result.m508constructorimpl(f);
        if (z) {
            gn1 gn1Var = (gn1) continuation;
            Continuation continuation2 = gn1Var.e;
            Object obj = gn1Var.g;
            CoroutineContext context = continuation2.getContext();
            Object c = ThreadContextKt.c(context, obj);
            if (c != ThreadContextKt.a) {
                yc8Var = CoroutineContextKt.g(continuation2, context, c);
            } else {
                yc8Var = null;
            }
            try {
                gn1Var.e.resumeWith(m508constructorimpl);
                dd8 dd8Var = dd8.a;
                if (yc8Var != null) {
                    if (!a1) {
                        return;
                    }
                }
                return;
            } finally {
                if (yc8Var == null || yc8Var.a1()) {
                    ThreadContextKt.a(context, c);
                }
            }
        }
        continuation.resumeWith(m508constructorimpl);
    }

    public static final void e(jn1 jn1Var) {
        c52 b = z08.a.b();
        if (b.B0()) {
            b.x0(jn1Var);
            return;
        }
        b.z0(true);
        try {
            d(jn1Var, jn1Var.c(), true);
            do {
            } while (b.E0());
        } finally {
            try {
            } finally {
            }
        }
    }
}
