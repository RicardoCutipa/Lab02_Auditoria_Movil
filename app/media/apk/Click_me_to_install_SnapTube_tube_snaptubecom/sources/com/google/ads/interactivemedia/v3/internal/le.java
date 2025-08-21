package com.google.ads.interactivemedia.v3.internal;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;
/* loaded from: classes2.dex */
public final class le implements ll, lm {
    public final ll a;
    long c;
    private lm d;
    private lf[] e = new lf[0];
    private long f = 0;
    long b = 0;

    public le(ll llVar, boolean z, long j, long j2) {
        this.a = llVar;
        this.c = j2;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ll
    public final void a(lm lmVar, long j) {
        this.d = lmVar;
        this.a.a(this, j);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ll
    public final void a_() throws IOException {
        this.a.a_();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ll
    public final mz b() {
        return this.a.b();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ll
    public final long c() {
        if (f()) {
            long j = this.f;
            this.f = C.TIME_UNSET;
            long c = c();
            return c != C.TIME_UNSET ? c : j;
        }
        long c2 = this.a.c();
        if (c2 == C.TIME_UNSET) {
            return C.TIME_UNSET;
        }
        boolean z = false;
        qi.c(c2 >= this.b);
        long j2 = this.c;
        qi.c((j2 == Long.MIN_VALUE || c2 <= j2) ? true : true);
        return c2;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ll, com.google.ads.interactivemedia.v3.internal.mu
    public final long d() {
        long d = this.a.d();
        if (d != Long.MIN_VALUE) {
            long j = this.c;
            if (j == Long.MIN_VALUE || d < j) {
                return d;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ll, com.google.ads.interactivemedia.v3.internal.mu
    public final long e() {
        long e = this.a.e();
        if (e != Long.MIN_VALUE) {
            long j = this.c;
            if (j == Long.MIN_VALUE || e < j) {
                return e;
            }
        }
        return Long.MIN_VALUE;
    }

    public final boolean f() {
        if (this.f != C.TIME_UNSET) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0032, code lost:
        if (r0 > r7) goto L18;
     */
    @Override // com.google.ads.interactivemedia.v3.internal.ll
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long b(long r7) {
        /*
            r6 = this;
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r6.f = r0
            com.google.ads.interactivemedia.v3.internal.lf[] r0 = r6.e
            int r1 = r0.length
            r2 = 0
            r3 = 0
        Lc:
            if (r3 >= r1) goto L18
            r4 = r0[r3]
            if (r4 == 0) goto L15
            r4.a()
        L15:
            int r3 = r3 + 1
            goto Lc
        L18:
            com.google.ads.interactivemedia.v3.internal.ll r0 = r6.a
            long r0 = r0.b(r7)
            int r3 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r3 == 0) goto L34
            long r7 = r6.b
            int r3 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r3 < 0) goto L35
            long r7 = r6.c
            r3 = -9223372036854775808
            int r5 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r5 == 0) goto L34
            int r3 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r3 > 0) goto L35
        L34:
            r2 = 1
        L35:
            com.google.ads.interactivemedia.v3.internal.qi.c(r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.ads.interactivemedia.v3.internal.le.b(long):long");
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0076, code lost:
        if (r1 > r3) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0082  */
    @Override // com.google.ads.interactivemedia.v3.internal.ll
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long a(com.google.ads.interactivemedia.v3.internal.rt[] r14, boolean[] r15, com.google.ads.interactivemedia.v3.internal.mt[] r16, boolean[] r17, long r18) {
        /*
            r13 = this;
            r0 = r13
            r8 = r14
            r9 = r16
            int r1 = r9.length
            com.google.ads.interactivemedia.v3.internal.lf[] r1 = new com.google.ads.interactivemedia.v3.internal.lf[r1]
            r0.e = r1
            int r1 = r9.length
            com.google.ads.interactivemedia.v3.internal.mt[] r10 = new com.google.ads.interactivemedia.v3.internal.mt[r1]
            r11 = 0
            r1 = 0
        Le:
            int r2 = r9.length
            r12 = 0
            if (r1 >= r2) goto L23
            com.google.ads.interactivemedia.v3.internal.lf[] r2 = r0.e
            r3 = r9[r1]
            com.google.ads.interactivemedia.v3.internal.lf r3 = (com.google.ads.interactivemedia.v3.internal.lf) r3
            r2[r1] = r3
            if (r3 == 0) goto L1e
            com.google.ads.interactivemedia.v3.internal.mt r12 = r3.a
        L1e:
            r10[r1] = r12
            int r1 = r1 + 1
            goto Le
        L23:
            com.google.ads.interactivemedia.v3.internal.ll r1 = r0.a
            r2 = r14
            r3 = r15
            r4 = r10
            r5 = r17
            r6 = r18
            long r1 = r1.a(r2, r3, r4, r5, r6)
            boolean r3 = r13.f()
            if (r3 == 0) goto L5b
            long r3 = r0.b
            int r5 = (r18 > r3 ? 1 : (r18 == r3 ? 0 : -1))
            if (r5 != 0) goto L5b
            r5 = 0
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r7 == 0) goto L5b
            int r3 = r8.length
            r4 = 0
        L44:
            if (r4 >= r3) goto L5b
            r5 = r8[r4]
            if (r5 == 0) goto L58
            com.google.ads.interactivemedia.v3.internal.bs r5 = r5.h()
            java.lang.String r5 = r5.h
            boolean r5 = com.google.ads.interactivemedia.v3.internal.un.a(r5)
            if (r5 != 0) goto L58
            r3 = r1
            goto L60
        L58:
            int r4 = r4 + 1
            goto L44
        L5b:
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
        L60:
            r0.f = r3
            int r3 = (r1 > r18 ? 1 : (r1 == r18 ? 0 : -1))
            if (r3 == 0) goto L7b
            long r3 = r0.b
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 < 0) goto L79
            long r3 = r0.c
            r5 = -9223372036854775808
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r7 == 0) goto L7b
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 > 0) goto L79
            goto L7b
        L79:
            r3 = 0
            goto L7c
        L7b:
            r3 = 1
        L7c:
            com.google.ads.interactivemedia.v3.internal.qi.c(r3)
        L7f:
            int r3 = r9.length
            if (r11 >= r3) goto La9
            r3 = r10[r11]
            if (r3 != 0) goto L8b
            com.google.ads.interactivemedia.v3.internal.lf[] r3 = r0.e
            r3[r11] = r12
            goto La0
        L8b:
            r4 = r9[r11]
            if (r4 == 0) goto L97
            com.google.ads.interactivemedia.v3.internal.lf[] r4 = r0.e
            r4 = r4[r11]
            com.google.ads.interactivemedia.v3.internal.mt r4 = r4.a
            if (r4 == r3) goto La0
        L97:
            com.google.ads.interactivemedia.v3.internal.lf[] r4 = r0.e
            com.google.ads.interactivemedia.v3.internal.lf r5 = new com.google.ads.interactivemedia.v3.internal.lf
            r5.<init>(r13, r3)
            r4[r11] = r5
        La0:
            com.google.ads.interactivemedia.v3.internal.lf[] r3 = r0.e
            r3 = r3[r11]
            r9[r11] = r3
            int r11 = r11 + 1
            goto L7f
        La9:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.ads.interactivemedia.v3.internal.le.a(com.google.ads.interactivemedia.v3.internal.rt[], boolean[], com.google.ads.interactivemedia.v3.internal.mt[], boolean[], long):long");
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ll, com.google.ads.interactivemedia.v3.internal.mu
    public final boolean c(long j) {
        return this.a.c(j);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ll
    public final void a(long j, boolean z) {
        this.a.a(j, z);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ll, com.google.ads.interactivemedia.v3.internal.mu
    public final void a(long j) {
        this.a.a(j);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ll
    public final long a(long j, cm cmVar) {
        long j2 = this.b;
        if (j == j2) {
            return j2;
        }
        long a = vf.a(cmVar.c, 0L, j - j2);
        long j3 = cmVar.d;
        long j4 = this.c;
        long a2 = vf.a(j3, 0L, j4 == Long.MIN_VALUE ? Long.MAX_VALUE : j4 - j);
        if (a != cmVar.c || a2 != cmVar.d) {
            cmVar = new cm(a, a2);
        }
        return this.a.a(j, cmVar);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.ads.interactivemedia.v3.internal.lm
    public final void a(ll llVar) {
        this.d.a((ll) this);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.mv
    public final /* synthetic */ void a(ll llVar) {
        this.d.a((lm) this);
    }
}
