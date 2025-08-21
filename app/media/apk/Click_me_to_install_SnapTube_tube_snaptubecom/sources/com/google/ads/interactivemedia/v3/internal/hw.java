package com.google.ads.interactivemedia.v3.internal;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;
/* loaded from: classes2.dex */
public final class hw implements fq {
    private static final int a = vf.h("ID3");
    private final long b;
    private final hx c;
    private final ut d;
    private boolean e;

    public hw() {
        this(0L);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0041, code lost:
        r8.a();
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x004a, code lost:
        if ((r4 - r3) < 8192) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x004c, code lost:
        return false;
     */
    @Override // com.google.ads.interactivemedia.v3.internal.fq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean a(com.google.ads.interactivemedia.v3.internal.fr r8) throws java.io.IOException, java.lang.InterruptedException {
        /*
            r7 = this;
            com.google.ads.interactivemedia.v3.internal.ut r0 = new com.google.ads.interactivemedia.v3.internal.ut
            r1 = 10
            r0.<init>(r1)
            r2 = 0
            r3 = 0
        L9:
            byte[] r4 = r0.a
            r8.c(r4, r2, r1)
            r0.c(r2)
            int r4 = r0.i()
            int r5 = com.google.ads.interactivemedia.v3.internal.hw.a
            if (r4 != r5) goto L28
            r4 = 3
            r0.d(r4)
            int r4 = r0.o()
            int r5 = r4 + 10
            int r3 = r3 + r5
            r8.c(r4)
            goto L9
        L28:
            r8.a()
            r8.c(r3)
            r4 = r3
        L2f:
            r1 = 0
        L30:
            byte[] r5 = r0.a
            r6 = 6
            r8.c(r5, r2, r6)
            r0.c(r2)
            int r5 = r0.f()
            r6 = 2935(0xb77, float:4.113E-42)
            if (r5 == r6) goto L51
            r8.a()
            int r4 = r4 + 1
            int r1 = r4 - r3
            r5 = 8192(0x2000, float:1.14794E-41)
            if (r1 < r5) goto L4d
            return r2
        L4d:
            r8.c(r4)
            goto L2f
        L51:
            r5 = 1
            int r1 = r1 + r5
            r6 = 4
            if (r1 < r6) goto L57
            return r5
        L57:
            byte[] r5 = r0.a
            int r5 = com.google.ads.interactivemedia.v3.internal.da.a(r5)
            r6 = -1
            if (r5 != r6) goto L61
            return r2
        L61:
            int r5 = r5 + (-6)
            r8.c(r5)
            goto L30
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.ads.interactivemedia.v3.internal.hw.a(com.google.ads.interactivemedia.v3.internal.fr):boolean");
    }

    @Override // com.google.ads.interactivemedia.v3.internal.fq
    public final void c() {
    }

    private hw(long j) {
        this.b = 0L;
        this.c = new hx();
        this.d = new ut(2786);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.fq
    public final void a(fs fsVar) {
        this.c.a(fsVar, new jd(0, 1));
        fsVar.a();
        fsVar.a(new ga(C.TIME_UNSET));
    }

    @Override // com.google.ads.interactivemedia.v3.internal.fq
    public final void a(long j, long j2) {
        this.e = false;
        this.c.a();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.fq
    public final int a(fr frVar, fx fxVar) throws IOException, InterruptedException {
        int a2 = frVar.a(this.d.a, 0, 2786);
        if (a2 == -1) {
            return -1;
        }
        this.d.c(0);
        this.d.b(a2);
        if (!this.e) {
            this.c.a(this.b, 4);
            this.e = true;
        }
        this.c.a(this.d);
        return 0;
    }
}
