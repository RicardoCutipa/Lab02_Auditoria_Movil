package com.google.ads.interactivemedia.v3.internal;

import android.util.Pair;
import com.mbridge.msdk.playercommon.exoplayer2.C;
/* loaded from: classes2.dex */
public abstract class cq {
    public static final cq a = new cr();

    private final int e() {
        if (a()) {
            return -1;
        }
        return b() - 1;
    }

    public abstract int a(Object obj);

    public abstract cs a(int i, cs csVar, boolean z);

    public abstract ct a(int i, ct ctVar, boolean z, long j);

    public abstract Object a(int i);

    public final boolean a() {
        return b() == 0;
    }

    public abstract int b();

    public final int c() {
        if (a()) {
            return -1;
        }
        return 0;
    }

    public abstract int d();

    public final ct a(int i, ct ctVar) {
        return a(i, ctVar, false, 0L);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0035 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int a(int r2, com.google.ads.interactivemedia.v3.internal.cs r3, com.google.ads.interactivemedia.v3.internal.ct r4, int r5, boolean r6) {
        /*
            r1 = this;
            r6 = 0
            com.google.ads.interactivemedia.v3.internal.cs r3 = r1.a(r2, r3, r6)
            int r3 = r3.b
            com.google.ads.interactivemedia.v3.internal.ct r6 = r1.a(r3, r4)
            int r6 = r6.c
            r0 = 1
            if (r6 != r2) goto L3d
            r2 = -1
            if (r5 == 0) goto L2c
            if (r5 == r0) goto L33
            r6 = 2
            if (r5 != r6) goto L26
            int r5 = r1.e()
            if (r3 != r5) goto L23
            int r3 = r1.c()
            goto L33
        L23:
            int r3 = r3 + 1
            goto L33
        L26:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            r2.<init>()
            throw r2
        L2c:
            int r5 = r1.e()
            if (r3 != r5) goto L23
            r3 = -1
        L33:
            if (r3 != r2) goto L36
            return r2
        L36:
            com.google.ads.interactivemedia.v3.internal.ct r2 = r1.a(r3, r4)
            int r2 = r2.b
            return r2
        L3d:
            int r2 = r2 + r0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.ads.interactivemedia.v3.internal.cq.a(int, com.google.ads.interactivemedia.v3.internal.cs, com.google.ads.interactivemedia.v3.internal.ct, int, boolean):int");
    }

    public final Pair<Object, Long> a(ct ctVar, cs csVar, int i, long j) {
        return (Pair) qi.a(a(ctVar, csVar, i, j, 0L));
    }

    public final Pair<Object, Long> a(ct ctVar, cs csVar, int i, long j, long j2) {
        qi.a(i, 0, b());
        a(i, ctVar, false, j2);
        if (j == C.TIME_UNSET) {
            j = ctVar.d;
            if (j == C.TIME_UNSET) {
                return null;
            }
        }
        int i2 = ctVar.b;
        long j3 = ctVar.f + j;
        long j4 = a(i2, csVar, true).c;
        while (j4 != C.TIME_UNSET && j3 >= j4 && i2 < ctVar.c) {
            j3 -= j4;
            i2++;
            j4 = a(i2, csVar, true).c;
        }
        return Pair.create(qi.a(csVar.a), Long.valueOf(j3));
    }

    public final cs a(Object obj, cs csVar) {
        return a(a(obj), csVar, true);
    }
}
