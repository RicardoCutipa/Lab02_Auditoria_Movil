package o;

import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineContextKt;
import kotlinx.coroutines.CoroutinesInternalError;
import kotlinx.coroutines.internal.ThreadContextKt;
/* loaded from: classes5.dex */
public abstract class jn1 extends hx7 {
    public int c;

    public jn1(int i) {
        this.c = i;
    }

    public abstract void b(Object obj, Throwable th);

    public abstract Continuation c();

    public Throwable d(Object obj) {
        zx0 zx0Var;
        if (obj instanceof zx0) {
            zx0Var = (zx0) obj;
        } else {
            zx0Var = null;
        }
        if (zx0Var == null) {
            return null;
        }
        return zx0Var.a;
    }

    public final void g(Throwable th, Throwable th2) {
        if (th == null && th2 == null) {
            return;
        }
        if (th != null && th2 != null) {
            f62.a(th, th2);
        }
        if (th == null) {
            th = th2;
        }
        cr3.c(th);
        a61.a(c().getContext(), new CoroutinesInternalError("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object h();

    @Override // java.lang.Runnable
    public final void run() {
        Object m508constructorimpl;
        yc8 yc8Var;
        it3 it3Var;
        Object m508constructorimpl2;
        nx7 nx7Var = this.b;
        try {
            gn1 gn1Var = (gn1) c();
            Continuation continuation = gn1Var.e;
            Object obj = gn1Var.g;
            CoroutineContext context = continuation.getContext();
            Object c = ThreadContextKt.c(context, obj);
            if (c != ThreadContextKt.a) {
                yc8Var = CoroutineContextKt.g(continuation, context, c);
            } else {
                yc8Var = null;
            }
            CoroutineContext context2 = continuation.getContext();
            Object h = h();
            Throwable d = d(h);
            if (d == null && kn1.b(this.c)) {
                it3Var = (it3) context2.get(it3.u0);
            } else {
                it3Var = null;
            }
            if (it3Var != null && !it3Var.isActive()) {
                CancellationException k = it3Var.k();
                b(h, k);
                Result.a aVar = Result.Companion;
                continuation.resumeWith(Result.m508constructorimpl(kotlin.c.a(k)));
            } else if (d != null) {
                Result.a aVar2 = Result.Companion;
                continuation.resumeWith(Result.m508constructorimpl(kotlin.c.a(d)));
            } else {
                Result.a aVar3 = Result.Companion;
                continuation.resumeWith(Result.m508constructorimpl(f(h)));
            }
            dd8 dd8Var = dd8.a;
            if (yc8Var == null || yc8Var.a1()) {
                ThreadContextKt.a(context, c);
            }
            try {
                nx7Var.a();
                m508constructorimpl2 = Result.m508constructorimpl(dd8.a);
            } catch (Throwable th) {
                Result.a aVar4 = Result.Companion;
                m508constructorimpl2 = Result.m508constructorimpl(kotlin.c.a(th));
            }
            g(null, Result.m511exceptionOrNullimpl(m508constructorimpl2));
        } catch (Throwable th2) {
            try {
                Result.a aVar5 = Result.Companion;
                nx7Var.a();
                m508constructorimpl = Result.m508constructorimpl(dd8.a);
            } catch (Throwable th3) {
                Result.a aVar6 = Result.Companion;
                m508constructorimpl = Result.m508constructorimpl(kotlin.c.a(th3));
            }
            g(th2, Result.m511exceptionOrNullimpl(m508constructorimpl));
        }
    }

    public Object f(Object obj) {
        return obj;
    }
}
