package androidx.paging;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import o.c61;
import o.cr3;
import o.lb7;
import o.n27;
/* loaded from: classes.dex */
public final class SimpleProducerScopeImpl implements lb7, c61, n27 {
    public final n27 a;
    public final /* synthetic */ c61 b;

    public SimpleProducerScopeImpl(c61 c61Var, n27 n27Var) {
        cr3.f(c61Var, "scope");
        cr3.f(n27Var, "channel");
        this.a = n27Var;
        this.b = c61Var;
    }

    @Override // o.n27
    public boolean C(Throwable th) {
        return this.a.C(th);
    }

    @Override // o.n27
    public Object E(Object obj, Continuation continuation) {
        return this.a.E(obj, continuation);
    }

    @Override // o.c61
    public CoroutineContext Z() {
        return this.b.Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003b  */
    @Override // o.lb7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object e0(o.tu2 r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof androidx.paging.SimpleProducerScopeImpl$awaitClose$1
            if (r0 == 0) goto L13
            r0 = r7
            androidx.paging.SimpleProducerScopeImpl$awaitClose$1 r0 = (androidx.paging.SimpleProducerScopeImpl$awaitClose$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.paging.SimpleProducerScopeImpl$awaitClose$1 r0 = new androidx.paging.SimpleProducerScopeImpl$awaitClose$1
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = o.dr3.f()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r6 = r0.L$1
            o.it3 r6 = (o.it3) r6
            java.lang.Object r6 = r0.L$0
            o.tu2 r6 = (o.tu2) r6
            kotlin.c.b(r7)     // Catch: java.lang.Throwable -> L31
            goto L76
        L31:
            r7 = move-exception
            goto L88
        L33:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3b:
            kotlin.c.b(r7)
            kotlin.coroutines.CoroutineContext r7 = r5.Z()     // Catch: java.lang.Throwable -> L31
            o.it3$b r2 = o.it3.u0     // Catch: java.lang.Throwable -> L31
            kotlin.coroutines.CoroutineContext$a r7 = r7.get(r2)     // Catch: java.lang.Throwable -> L31
            if (r7 == 0) goto L7c
            o.it3 r7 = (o.it3) r7     // Catch: java.lang.Throwable -> L31
            r0.L$0 = r6     // Catch: java.lang.Throwable -> L31
            r0.L$1 = r7     // Catch: java.lang.Throwable -> L31
            r0.label = r3     // Catch: java.lang.Throwable -> L31
            o.kh0 r2 = new o.kh0     // Catch: java.lang.Throwable -> L31
            kotlin.coroutines.Continuation r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.d(r0)     // Catch: java.lang.Throwable -> L31
            r2.<init>(r4, r3)     // Catch: java.lang.Throwable -> L31
            r2.y()     // Catch: java.lang.Throwable -> L31
            androidx.paging.SimpleProducerScopeImpl$awaitClose$2$1 r3 = new androidx.paging.SimpleProducerScopeImpl$awaitClose$2$1     // Catch: java.lang.Throwable -> L31
            r3.<init>()     // Catch: java.lang.Throwable -> L31
            r7.g0(r3)     // Catch: java.lang.Throwable -> L31
            java.lang.Object r7 = r2.u()     // Catch: java.lang.Throwable -> L31
            java.lang.Object r2 = o.dr3.f()     // Catch: java.lang.Throwable -> L31
            if (r7 != r2) goto L73
            o.be1.c(r0)     // Catch: java.lang.Throwable -> L31
        L73:
            if (r7 != r1) goto L76
            return r1
        L76:
            r6.invoke()
            o.dd8 r6 = o.dd8.a
            return r6
        L7c:
            java.lang.String r7 = "Internal error, context should have a job."
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L31
            java.lang.String r7 = r7.toString()     // Catch: java.lang.Throwable -> L31
            r0.<init>(r7)     // Catch: java.lang.Throwable -> L31
            throw r0     // Catch: java.lang.Throwable -> L31
        L88:
            r6.invoke()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.paging.SimpleProducerScopeImpl.e0(o.tu2, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
