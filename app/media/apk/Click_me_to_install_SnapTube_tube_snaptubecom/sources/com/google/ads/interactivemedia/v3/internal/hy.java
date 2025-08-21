package com.google.ads.interactivemedia.v3.internal;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;
/* loaded from: classes2.dex */
public final class hy implements fq {
    private static final int a = vf.h("ID3");
    private final int b;
    private final hz c;
    private final ut d;
    private final ut e;
    private final us f;
    private final long g;
    private fs h;
    private long i;
    private long j;
    private int k;
    private boolean l;
    private boolean m;
    private boolean n;

    public hy() {
        this(0L);
    }

    private final int b(fr frVar) throws IOException, InterruptedException {
        int i = 0;
        while (true) {
            frVar.c(this.e.a, 0, 10);
            this.e.c(0);
            if (this.e.i() != a) {
                break;
            }
            this.e.d(3);
            int o2 = this.e.o();
            i += o2 + 10;
            frVar.c(o2);
        }
        frVar.a();
        frVar.c(i);
        if (this.j == -1) {
            this.j = i;
        }
        return i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0021, code lost:
        r9.a();
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x002a, code lost:
        if ((r3 - r0) < 8192) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x002c, code lost:
        return false;
     */
    @Override // com.google.ads.interactivemedia.v3.internal.fq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean a(com.google.ads.interactivemedia.v3.internal.fr r9) throws java.io.IOException, java.lang.InterruptedException {
        /*
            r8 = this;
            int r0 = r8.b(r9)
            r1 = 0
            r3 = r0
        L6:
            r2 = 0
            r4 = 0
        L8:
            com.google.ads.interactivemedia.v3.internal.ut r5 = r8.e
            byte[] r5 = r5.a
            r6 = 2
            r9.c(r5, r1, r6)
            com.google.ads.interactivemedia.v3.internal.ut r5 = r8.e
            r5.c(r1)
            com.google.ads.interactivemedia.v3.internal.ut r5 = r8.e
            int r5 = r5.f()
            boolean r5 = com.google.ads.interactivemedia.v3.internal.hz.a(r5)
            if (r5 != 0) goto L31
            r9.a()
            int r3 = r3 + 1
            int r2 = r3 - r0
            r4 = 8192(0x2000, float:1.14794E-41)
            if (r2 < r4) goto L2d
            return r1
        L2d:
            r9.c(r3)
            goto L6
        L31:
            r5 = 1
            int r2 = r2 + r5
            r6 = 4
            if (r2 < r6) goto L3b
            r7 = 188(0xbc, float:2.63E-43)
            if (r4 <= r7) goto L3b
            return r5
        L3b:
            com.google.ads.interactivemedia.v3.internal.ut r5 = r8.e
            byte[] r5 = r5.a
            r9.c(r5, r1, r6)
            com.google.ads.interactivemedia.v3.internal.us r5 = r8.f
            r6 = 14
            r5.a(r6)
            com.google.ads.interactivemedia.v3.internal.us r5 = r8.f
            r6 = 13
            int r5 = r5.c(r6)
            r6 = 6
            if (r5 > r6) goto L55
            return r1
        L55:
            int r6 = r5 + (-6)
            r9.c(r6)
            int r4 = r4 + r5
            goto L8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.ads.interactivemedia.v3.internal.hy.a(com.google.ads.interactivemedia.v3.internal.fr):boolean");
    }

    @Override // com.google.ads.interactivemedia.v3.internal.fq
    public final void c() {
    }

    private hy(long j) {
        this(0L, 0);
    }

    private hy(long j, int i) {
        this.g = j;
        this.i = j;
        this.b = 0;
        this.c = new hz(true);
        this.d = new ut(2048);
        this.k = -1;
        this.j = -1L;
        ut utVar = new ut(10);
        this.e = utVar;
        this.f = new us(utVar.a);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.fq
    public final void a(fs fsVar) {
        this.h = fsVar;
        this.c.a(fsVar, new jd(0, 1));
        fsVar.a();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.fq
    public final void a(long j, long j2) {
        this.m = false;
        this.c.a();
        this.i = this.g + j2;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.fq
    public final int a(fr frVar, fx fxVar) throws IOException, InterruptedException {
        long d = frVar.d();
        boolean z = ((this.b & 1) == 0 || d == -1) ? false : true;
        if (z && !this.l) {
            this.k = -1;
            frVar.a();
            long j = 0;
            if (frVar.c() == 0) {
                b(frVar);
            }
            int i = 0;
            while (true) {
                if (!frVar.b(this.e.a, 0, 2, true)) {
                    break;
                }
                this.e.c(0);
                if (!hz.a(this.e.f())) {
                    i = 0;
                    break;
                } else if (!frVar.b(this.e.a, 0, 4, true)) {
                    break;
                } else {
                    this.f.a(14);
                    int c = this.f.c(13);
                    if (c <= 6) {
                        this.l = true;
                        throw new ca("Malformed ADTS stream");
                    }
                    j += c;
                    i++;
                    if (i != 1000) {
                        if (!frVar.a(c - 6, true)) {
                            break;
                        }
                    } else {
                        break;
                    }
                }
            }
            frVar.a();
            if (i > 0) {
                this.k = (int) (j / i);
            } else {
                this.k = -1;
            }
            this.l = true;
        }
        int a2 = frVar.a(this.d.a, 0, 2048);
        boolean z2 = a2 == -1;
        if (!this.n) {
            boolean z3 = z && this.k > 0;
            if (!z3 || this.c.c() != C.TIME_UNSET || z2) {
                fs fsVar = (fs) qi.a(this.h);
                if (z3 && this.c.c() != C.TIME_UNSET) {
                    fsVar.a(new fo(d, this.j, (int) (((this.k << 3) * 1000000) / this.c.c()), this.k));
                } else {
                    fsVar.a(new ga(C.TIME_UNSET));
                }
                this.n = true;
            }
        }
        if (z2) {
            return -1;
        }
        this.d.c(0);
        this.d.b(a2);
        if (!this.m) {
            this.c.a(this.i, 4);
            this.m = true;
        }
        this.c.a(this.d);
        return 0;
    }
}
