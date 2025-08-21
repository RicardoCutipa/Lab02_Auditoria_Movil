package coil.util;
/* renamed from: coil.util.-Lifecycles  reason: invalid class name */
/* loaded from: classes.dex */
public abstract class Lifecycles {
    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0091  */
    /* JADX WARN: Type inference failed for: r3v1, types: [T, java.lang.Object, coil.util.-Lifecycles$observeStarted$2$1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(androidx.lifecycle.Lifecycle r6, kotlin.coroutines.Continuation r7) {
        /*
            boolean r0 = r7 instanceof coil.util.Lifecycles$observeStarted$1
            if (r0 == 0) goto L13
            r0 = r7
            coil.util.-Lifecycles$observeStarted$1 r0 = (coil.util.Lifecycles$observeStarted$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            coil.util.-Lifecycles$observeStarted$1 r0 = new coil.util.-Lifecycles$observeStarted$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = o.dr3.f()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r6 = r0.L$1
            kotlin.jvm.internal.Ref$ObjectRef r6 = (kotlin.jvm.internal.Ref$ObjectRef) r6
            java.lang.Object r0 = r0.L$0
            androidx.lifecycle.Lifecycle r0 = (androidx.lifecycle.Lifecycle) r0
            kotlin.c.b(r7)     // Catch: java.lang.Throwable -> L31
            goto L7d
        L31:
            r7 = move-exception
            goto L8a
        L33:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3b:
            kotlin.c.b(r7)
            kotlin.jvm.internal.Ref$ObjectRef r7 = new kotlin.jvm.internal.Ref$ObjectRef
            r7.<init>()
            r0.L$0 = r6     // Catch: java.lang.Throwable -> L72
            r0.L$1 = r7     // Catch: java.lang.Throwable -> L72
            r0.label = r3     // Catch: java.lang.Throwable -> L72
            o.kh0 r2 = new o.kh0     // Catch: java.lang.Throwable -> L72
            kotlin.coroutines.Continuation r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.d(r0)     // Catch: java.lang.Throwable -> L72
            r2.<init>(r4, r3)     // Catch: java.lang.Throwable -> L72
            r2.y()     // Catch: java.lang.Throwable -> L72
            coil.util.-Lifecycles$observeStarted$2$1 r3 = new coil.util.-Lifecycles$observeStarted$2$1     // Catch: java.lang.Throwable -> L72
            r3.<init>()     // Catch: java.lang.Throwable -> L72
            r7.element = r3     // Catch: java.lang.Throwable -> L72
            o.cr3.c(r3)     // Catch: java.lang.Throwable -> L72
            o.i24 r3 = (o.i24) r3     // Catch: java.lang.Throwable -> L72
            r6.a(r3)     // Catch: java.lang.Throwable -> L72
            java.lang.Object r2 = r2.u()     // Catch: java.lang.Throwable -> L72
            java.lang.Object r3 = o.dr3.f()     // Catch: java.lang.Throwable -> L72
            if (r2 != r3) goto L78
            o.be1.c(r0)     // Catch: java.lang.Throwable -> L72
            goto L78
        L72:
            r0 = move-exception
            r5 = r0
            r0 = r6
            r6 = r7
            r7 = r5
            goto L8a
        L78:
            if (r2 != r1) goto L7b
            return r1
        L7b:
            r0 = r6
            r6 = r7
        L7d:
            T r6 = r6.element
            o.i24 r6 = (o.i24) r6
            if (r6 != 0) goto L84
            goto L87
        L84:
            r0.d(r6)
        L87:
            o.dd8 r6 = o.dd8.a
            return r6
        L8a:
            T r6 = r6.element
            o.i24 r6 = (o.i24) r6
            if (r6 != 0) goto L91
            goto L94
        L91:
            r0.d(r6)
        L94:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: coil.util.Lifecycles.a(androidx.lifecycle.Lifecycle, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
