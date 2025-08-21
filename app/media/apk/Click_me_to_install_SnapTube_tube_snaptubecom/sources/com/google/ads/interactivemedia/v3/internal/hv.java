package com.google.ads.interactivemedia.v3.internal;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;
/* loaded from: classes2.dex */
public final class hv implements fq {
    private static final int a = vf.h("RCC\u0001");
    private final bs b;
    private gc d;
    private int f;
    private long g;
    private int h;
    private int i;
    private final ut c = new ut(9);
    private int e = 0;

    public hv(bs bsVar) {
        this.b = bsVar;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.fq
    public final void a(fs fsVar) {
        fsVar.a(new ga(C.TIME_UNSET));
        this.d = fsVar.a(0, 3);
        fsVar.a();
        this.d.a(this.b);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.fq
    public final void c() {
    }

    @Override // com.google.ads.interactivemedia.v3.internal.fq
    public final boolean a(fr frVar) throws IOException, InterruptedException {
        this.c.a();
        frVar.c(this.c.a, 0, 8);
        return this.c.l() == a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0079, code lost:
        r10.e = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x007b, code lost:
        return -1;
     */
    @Override // com.google.ads.interactivemedia.v3.internal.fq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int a(com.google.ads.interactivemedia.v3.internal.fr r11, com.google.ads.interactivemedia.v3.internal.fx r12) throws java.io.IOException, java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 221
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.ads.interactivemedia.v3.internal.hv.a(com.google.ads.interactivemedia.v3.internal.fr, com.google.ads.interactivemedia.v3.internal.fx):int");
    }

    @Override // com.google.ads.interactivemedia.v3.internal.fq
    public final void a(long j, long j2) {
        this.e = 0;
    }
}
