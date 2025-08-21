package com.google.ads.interactivemedia.v3.internal;

import com.mbridge.msdk.playercommon.exoplayer2.C;
/* loaded from: classes2.dex */
public final class om {
    final nh a;
    public final oy b;
    public final ok c;
    private final long d;
    private final long e;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public om(long r12, int r14, com.google.ads.interactivemedia.v3.internal.oy r15, boolean r16, boolean r17, com.google.ads.interactivemedia.v3.internal.gc r18) {
        /*
            r11 = this;
            r3 = r15
            com.google.ads.interactivemedia.v3.internal.bs r0 = r3.a
            java.lang.String r0 = r0.g
            boolean r1 = com.google.ads.interactivemedia.v3.internal.un.c(r0)
            r2 = 0
            if (r1 != 0) goto L74
            java.lang.String r1 = "application/ttml+xml"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L15
            goto L74
        L15:
            java.lang.String r1 = "application/x-rawcc"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L25
            com.google.ads.interactivemedia.v3.internal.hv r0 = new com.google.ads.interactivemedia.v3.internal.hv
            com.google.ads.interactivemedia.v3.internal.bs r1 = r3.a
            r0.<init>(r1)
            goto L6a
        L25:
            java.lang.String r1 = "video/webm"
            boolean r1 = r0.startsWith(r1)
            if (r1 != 0) goto L64
            java.lang.String r1 = "audio/webm"
            boolean r1 = r0.startsWith(r1)
            if (r1 != 0) goto L64
            java.lang.String r1 = "application/webm"
            boolean r0 = r0.startsWith(r1)
            if (r0 == 0) goto L3e
            goto L64
        L3e:
            r0 = 0
            if (r16 == 0) goto L44
            r1 = 4
            r5 = 4
            goto L45
        L44:
            r5 = 0
        L45:
            if (r17 == 0) goto L53
            java.lang.String r1 = "application/cea-608"
            com.google.ads.interactivemedia.v3.internal.bs r0 = com.google.ads.interactivemedia.v3.internal.bs.a(r2, r1, r0, r2)
            java.util.List r0 = java.util.Collections.singletonList(r0)
        L51:
            r9 = r0
            goto L58
        L53:
            java.util.List r0 = java.util.Collections.emptyList()
            goto L51
        L58:
            com.google.ads.interactivemedia.v3.internal.hg r0 = new com.google.ads.interactivemedia.v3.internal.hg
            r7 = 0
            r8 = 0
            r6 = 0
            r4 = r0
            r10 = r18
            r4.<init>(r5, r6, r7, r8, r9, r10)
            goto L6a
        L64:
            com.google.ads.interactivemedia.v3.internal.gi r0 = new com.google.ads.interactivemedia.v3.internal.gi
            r1 = 1
            r0.<init>(r1)
        L6a:
            com.google.ads.interactivemedia.v3.internal.nh r1 = new com.google.ads.interactivemedia.v3.internal.nh
            com.google.ads.interactivemedia.v3.internal.bs r2 = r3.a
            r4 = r14
            r1.<init>(r0, r14, r2)
            r4 = r1
            goto L75
        L74:
            r4 = r2
        L75:
            r5 = 0
            com.google.ads.interactivemedia.v3.internal.ok r7 = r15.e()
            r0 = r11
            r1 = r12
            r3 = r15
            r0.<init>(r1, r3, r4, r5, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.ads.interactivemedia.v3.internal.om.<init>(long, int, com.google.ads.interactivemedia.v3.internal.oy, boolean, boolean, com.google.ads.interactivemedia.v3.internal.gc):void");
    }

    public final om a(long j, oy oyVar) throws ld {
        ok e = this.b.e();
        ok e2 = oyVar.e();
        if (e == null) {
            return new om(j, oyVar, this.a, this.e, e);
        }
        if (!e.b()) {
            return new om(j, oyVar, this.a, this.e, e2);
        }
        int c = e.c(j);
        if (c == 0) {
            return new om(j, oyVar, this.a, this.e, e2);
        }
        long b_ = e.b_() + c;
        long j2 = b_ - 1;
        long a = e.a(j2) + e.b(j2, j);
        long b_2 = e2.b_();
        long a2 = e2.a(b_2);
        long j3 = this.e;
        int i = (a > a2 ? 1 : (a == a2 ? 0 : -1));
        if (i != 0) {
            if (i >= 0) {
                b_ = e.a(a2, j);
            } else {
                throw new ld();
            }
        }
        return new om(j, oyVar, this.a, j3 + (b_ - b_2), e2);
    }

    public final int b() {
        return this.c.c(this.d);
    }

    public final long c(long j) {
        return this.c.a(j, this.d) + this.e;
    }

    public final ox d(long j) {
        return this.c.b(j - this.e);
    }

    public final long b(long j) {
        return a(j) + this.c.b(j - this.e, this.d);
    }

    public final long b(tc tcVar, int i, long j) {
        long a;
        int b = b();
        if (b == -1) {
            a = c((j - at.b(tcVar.a)) - at.b(tcVar.a(i).b));
        } else {
            a = a() + b;
        }
        return a - 1;
    }

    private om(long j, oy oyVar, nh nhVar, long j2, ok okVar) {
        this.d = j;
        this.b = oyVar;
        this.e = j2;
        this.a = nhVar;
        this.c = okVar;
    }

    public final om a(ok okVar) {
        return new om(this.d, this.b, this.a, this.e, okVar);
    }

    public final long a() {
        return this.c.b_() + this.e;
    }

    public final long a(long j) {
        return this.c.a(j - this.e);
    }

    public final long a(tc tcVar, int i, long j) {
        if (b() == -1 && tcVar.f != C.TIME_UNSET) {
            return Math.max(a(), c(((j - at.b(tcVar.a)) - at.b(tcVar.a(i).b)) - at.b(tcVar.f)));
        }
        return a();
    }
}
