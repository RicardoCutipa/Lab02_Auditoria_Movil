package com.google.ads.interactivemedia.v3.internal;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;
/* loaded from: classes2.dex */
public final class gp implements fq {
    private static final kn a = gq.a;
    private static final int b = vf.h("Xing");
    private static final int c = vf.h("Info");
    private static final int d = vf.h("VBRI");
    private final int e;
    private final long f;
    private final ut g;
    private final fw h;
    private final fu i;
    private final fv j;
    private fs k;
    private gc l;
    private int m;
    private js n;

    /* renamed from: o  reason: collision with root package name */
    private gr f143o;
    private long p;
    private long q;
    private int r;

    public gp() {
        this(0);
    }

    public static final /* synthetic */ boolean a(int i, int i2, int i3, int i4, int i5) {
        if (i2 == 67 && i3 == 79 && i4 == 77 && (i5 == 77 || i == 2)) {
            return true;
        }
        if (i2 == 77 && i3 == 76 && i4 == 76) {
            return i5 == 84 || i == 2;
        }
        return false;
    }

    private final boolean b(fr frVar) throws IOException, InterruptedException {
        if ((this.f143o != null && frVar.b() == this.f143o.c()) || !frVar.b(this.g.a, 0, 4, true)) {
            return true;
        }
        return false;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.fq
    public final void c() {
    }

    private gp(int i) {
        this(0, C.TIME_UNSET);
    }

    private static boolean a(int i, long j) {
        return ((long) (i & (-128000))) == (j & (-128000));
    }

    private final gr c(fr frVar) throws IOException, InterruptedException {
        frVar.c(this.g.a, 0, 4);
        this.g.c(0);
        fw.a(this.g.l(), this.h);
        return new gn(frVar.d(), frVar.c(), this.h);
    }

    public gp(int i, long j) {
        this.e = i;
        this.f = j;
        this.g = new ut(10);
        this.h = new fw();
        this.i = new fu();
        this.p = C.TIME_UNSET;
        this.j = new fv();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.fq
    public final boolean a(fr frVar) throws IOException, InterruptedException {
        return a(frVar, true);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.fq
    public final void a(fs fsVar) {
        this.k = fsVar;
        this.l = fsVar.a(0, 1);
        this.k.a();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.fq
    public final void a(long j, long j2) {
        this.m = 0;
        this.p = C.TIME_UNSET;
        this.q = 0L;
        this.r = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0156  */
    @Override // com.google.ads.interactivemedia.v3.internal.fq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int a(com.google.ads.interactivemedia.v3.internal.fr r30, com.google.ads.interactivemedia.v3.internal.fx r31) throws java.io.IOException, java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 540
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.ads.interactivemedia.v3.internal.gp.a(com.google.ads.interactivemedia.v3.internal.fr, com.google.ads.interactivemedia.v3.internal.fx):int");
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x009f, code lost:
        if (r12 == false) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00a1, code lost:
        r11.b(r2 + r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00a6, code lost:
        r11.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00a9, code lost:
        r10.m = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00ab, code lost:
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean a(com.google.ads.interactivemedia.v3.internal.fr r11, boolean r12) throws java.io.IOException, java.lang.InterruptedException {
        /*
            r10 = this;
            if (r12 == 0) goto L5
            r0 = 16384(0x4000, float:2.2959E-41)
            goto L7
        L5:
            r0 = 131072(0x20000, float:1.83671E-40)
        L7:
            r11.a()
            long r1 = r11.c()
            r3 = 0
            r5 = 0
            int r6 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r6 != 0) goto L3c
            int r1 = r10.e
            r1 = r1 & 2
            if (r1 != 0) goto L1d
            r1 = 0
            goto L1f
        L1d:
            com.google.ads.interactivemedia.v3.internal.kn r1 = com.google.ads.interactivemedia.v3.internal.gp.a
        L1f:
            com.google.ads.interactivemedia.v3.internal.fv r2 = r10.j
            com.google.ads.interactivemedia.v3.internal.js r1 = r2.a(r11, r1)
            r10.n = r1
            if (r1 == 0) goto L2e
            com.google.ads.interactivemedia.v3.internal.fu r2 = r10.i
            r2.a(r1)
        L2e:
            long r1 = r11.b()
            int r2 = (int) r1
            if (r12 != 0) goto L38
            r11.b(r2)
        L38:
            r1 = 0
        L39:
            r3 = 0
            r4 = 0
            goto L3f
        L3c:
            r1 = 0
            r2 = 0
            goto L39
        L3f:
            boolean r6 = r10.b(r11)
            r7 = 1
            if (r6 == 0) goto L4f
            if (r3 <= 0) goto L49
            goto L9f
        L49:
            java.io.EOFException r11 = new java.io.EOFException
            r11.<init>()
            throw r11
        L4f:
            com.google.ads.interactivemedia.v3.internal.ut r6 = r10.g
            r6.c(r5)
            com.google.ads.interactivemedia.v3.internal.ut r6 = r10.g
            int r6 = r6.l()
            if (r1 == 0) goto L63
            long r8 = (long) r1
            boolean r8 = a(r6, r8)
            if (r8 == 0) goto L6a
        L63:
            int r8 = com.google.ads.interactivemedia.v3.internal.fw.a(r6)
            r9 = -1
            if (r8 != r9) goto L8b
        L6a:
            int r1 = r4 + 1
            if (r4 != r0) goto L79
            if (r12 == 0) goto L71
            return r5
        L71:
            com.google.ads.interactivemedia.v3.internal.ca r11 = new com.google.ads.interactivemedia.v3.internal.ca
            java.lang.String r12 = "Searched too many bytes."
            r11.<init>(r12)
            throw r11
        L79:
            if (r12 == 0) goto L84
            r11.a()
            int r3 = r2 + r1
            r11.c(r3)
            goto L87
        L84:
            r11.b(r7)
        L87:
            r4 = r1
            r1 = 0
            r3 = 0
            goto L3f
        L8b:
            int r3 = r3 + 1
            if (r3 != r7) goto L96
            com.google.ads.interactivemedia.v3.internal.fw r1 = r10.h
            com.google.ads.interactivemedia.v3.internal.fw.a(r6, r1)
            r1 = r6
            goto L99
        L96:
            r6 = 4
            if (r3 == r6) goto L9f
        L99:
            int r8 = r8 + (-4)
            r11.c(r8)
            goto L3f
        L9f:
            if (r12 == 0) goto La6
            int r2 = r2 + r4
            r11.b(r2)
            goto La9
        La6:
            r11.a()
        La9:
            r10.m = r1
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.ads.interactivemedia.v3.internal.gp.a(com.google.ads.interactivemedia.v3.internal.fr, boolean):boolean");
    }
}
