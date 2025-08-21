package a4;

import java.util.concurrent.atomic.AtomicReference;
/* compiled from: SequentialDisposable.java */
/* loaded from: classes.dex */
public final class e extends AtomicReference<x3.b> implements x3.b {
    /* JADX WARN: Code restructure failed: missing block: B:16:0x001f, code lost:
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(x3.b r4) {
        /*
            r3 = this;
        L0:
            java.lang.Object r0 = r3.get()
            x3.b r0 = (x3.b) r0
            a4.b r1 = a4.b.f138a
            r2 = 0
            if (r0 != r1) goto L11
            if (r4 == 0) goto L21
            r4.g()
            goto L21
        L11:
            boolean r1 = r3.compareAndSet(r0, r4)
            if (r1 == 0) goto L19
            r2 = 1
            goto L1f
        L19:
            java.lang.Object r1 = r3.get()
            if (r1 == r0) goto L11
        L1f:
            if (r2 == 0) goto L0
        L21:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: a4.e.a(x3.b):void");
    }

    @Override // x3.b
    public final void g() {
        b.f(this);
    }
}
