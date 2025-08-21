package com.google.ads.interactivemedia.v3.internal;

import com.mbridge.msdk.playercommon.exoplayer2.C;
/* loaded from: classes2.dex */
public final class mw extends cq {
    private static final Object b = new Object();
    private final long c;
    private final long d;
    private final long e;
    private final long f;
    private final long g;
    private final long h;
    private final boolean i;
    private final boolean j;
    private final Object k;

    public mw(long j, boolean z, boolean z2, Object obj) {
        this(j, j, 0L, 0L, z, false, obj);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x002e, code lost:
        if (r1 > r4) goto L11;
     */
    @Override // com.google.ads.interactivemedia.v3.internal.cq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.ads.interactivemedia.v3.internal.ct a(int r19, com.google.ads.interactivemedia.v3.internal.ct r20, boolean r21, long r22) {
        /*
            r18 = this;
            r0 = r18
            r1 = 0
            r2 = 1
            r3 = r19
            com.google.ads.interactivemedia.v3.internal.qi.a(r3, r1, r2)
            if (r21 == 0) goto Lf
            java.lang.Object r1 = r0.k
        Ld:
            r3 = r1
            goto L11
        Lf:
            r1 = 0
            goto Ld
        L11:
            long r1 = r0.h
            boolean r9 = r0.j
            if (r9 == 0) goto L31
            r4 = 0
            int r6 = (r22 > r4 ? 1 : (r22 == r4 ? 0 : -1))
            if (r6 == 0) goto L31
            long r4 = r0.f
            r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r8 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r8 != 0) goto L2a
        L28:
            r10 = r6
            goto L32
        L2a:
            long r1 = r1 + r22
            int r8 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r8 <= 0) goto L31
            goto L28
        L31:
            r10 = r1
        L32:
            long r4 = r0.c
            long r6 = r0.d
            boolean r8 = r0.i
            long r12 = r0.f
            r15 = 0
            long r1 = r0.g
            r14 = 0
            r16 = r1
            r2 = r20
            com.google.ads.interactivemedia.v3.internal.ct r1 = r2.a(r3, r4, r6, r8, r9, r10, r12, r14, r15, r16)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.ads.interactivemedia.v3.internal.mw.a(int, com.google.ads.interactivemedia.v3.internal.ct, boolean, long):com.google.ads.interactivemedia.v3.internal.ct");
    }

    @Override // com.google.ads.interactivemedia.v3.internal.cq
    public final int b() {
        return 1;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.cq
    public final int d() {
        return 1;
    }

    private mw(long j, long j2, long j3, long j4, boolean z, boolean z2, Object obj) {
        this(C.TIME_UNSET, C.TIME_UNSET, j, j2, 0L, 0L, z, z2, obj);
    }

    public mw(long j, long j2, long j3, long j4, long j5, long j6, boolean z, boolean z2, Object obj) {
        this.c = j;
        this.d = j2;
        this.e = j3;
        this.f = j4;
        this.g = j5;
        this.h = j6;
        this.i = z;
        this.j = z2;
        this.k = obj;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.cq
    public final cs a(int i, cs csVar, boolean z) {
        qi.a(i, 0, 1);
        return csVar.a(null, z ? b : null, 0, this.e, -this.g);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.cq
    public final int a(Object obj) {
        return b.equals(obj) ? 0 : -1;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.cq
    public final Object a(int i) {
        qi.a(i, 0, 1);
        return b;
    }
}
