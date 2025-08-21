package o;

import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineContextKt;
import kotlinx.coroutines.internal.ThreadContextKt;
/* loaded from: classes5.dex */
public final class yc8 extends fv6 {
    public ThreadLocal d;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public yc8(kotlin.coroutines.CoroutineContext r3, kotlin.coroutines.Continuation r4) {
        /*
            r2 = this;
            o.ad8 r0 = o.ad8.a
            kotlin.coroutines.CoroutineContext$a r1 = r3.get(r0)
            if (r1 != 0) goto Ld
            kotlin.coroutines.CoroutineContext r0 = r3.plus(r0)
            goto Le
        Ld:
            r0 = r3
        Le:
            r2.<init>(r0, r4)
            java.lang.ThreadLocal r0 = new java.lang.ThreadLocal
            r0.<init>()
            r2.d = r0
            kotlin.coroutines.CoroutineContext r4 = r4.getContext()
            kotlin.coroutines.c$b r0 = kotlin.coroutines.c.r0
            kotlin.coroutines.CoroutineContext$a r4 = r4.get(r0)
            boolean r4 = r4 instanceof kotlinx.coroutines.CoroutineDispatcher
            if (r4 != 0) goto L31
            r4 = 0
            java.lang.Object r4 = kotlinx.coroutines.internal.ThreadContextKt.c(r3, r4)
            kotlinx.coroutines.internal.ThreadContextKt.a(r3, r4)
            r2.b1(r3, r4)
        L31:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: o.yc8.<init>(kotlin.coroutines.CoroutineContext, kotlin.coroutines.Continuation):void");
    }

    @Override // o.fv6, o.g0
    public void V0(Object obj) {
        Pair pair = (Pair) this.d.get();
        yc8 yc8Var = null;
        if (pair != null) {
            ThreadContextKt.a((CoroutineContext) pair.component1(), pair.component2());
            this.d.set(null);
        }
        Object a = cy0.a(obj, this.c);
        Continuation continuation = this.c;
        CoroutineContext context = continuation.getContext();
        Object c = ThreadContextKt.c(context, null);
        if (c != ThreadContextKt.a) {
            yc8Var = CoroutineContextKt.g(continuation, context, c);
        }
        try {
            this.c.resumeWith(a);
            dd8 dd8Var = dd8.a;
        } finally {
            if (yc8Var == null || yc8Var.a1()) {
                ThreadContextKt.a(context, c);
            }
        }
    }

    public final boolean a1() {
        if (this.d.get() == null) {
            return false;
        }
        this.d.set(null);
        return true;
    }

    public final void b1(CoroutineContext coroutineContext, Object obj) {
        this.d.set(ca8.a(coroutineContext, obj));
    }
}
