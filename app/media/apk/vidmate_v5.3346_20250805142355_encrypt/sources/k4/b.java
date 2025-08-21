package k4;

import java.util.concurrent.atomic.AtomicReference;
import k4.c;
/* compiled from: AtomicThrowable.java */
/* loaded from: classes.dex */
public final class b extends AtomicReference<Throwable> {
    /* JADX WARN: Code restructure failed: missing block: B:20:0x002d, code lost:
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean a(java.lang.Throwable r6) {
        /*
            r5 = this;
            k4.c$a r0 = k4.c.f2171a
        L2:
            java.lang.Object r0 = r5.get()
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            k4.c$a r1 = k4.c.f2171a
            r2 = 0
            r3 = 1
            if (r0 != r1) goto Lf
            goto L30
        Lf:
            if (r0 != 0) goto L13
            r1 = r6
            goto L1f
        L13:
            y3.a r1 = new y3.a
            r4 = 2
            java.lang.Throwable[] r4 = new java.lang.Throwable[r4]
            r4[r2] = r0
            r4[r3] = r6
            r1.<init>(r4)
        L1f:
            boolean r4 = r5.compareAndSet(r0, r1)
            if (r4 == 0) goto L27
            r2 = 1
            goto L2d
        L27:
            java.lang.Object r4 = r5.get()
            if (r4 == r0) goto L1f
        L2d:
            if (r2 == 0) goto L2
            r2 = 1
        L30:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: k4.b.a(java.lang.Throwable):boolean");
    }

    public final Throwable b() {
        c.a aVar = c.f2171a;
        Throwable th = get();
        c.a aVar2 = c.f2171a;
        if (th != aVar2) {
            return getAndSet(aVar2);
        }
        return th;
    }
}
