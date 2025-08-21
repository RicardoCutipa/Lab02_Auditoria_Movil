package com.google.ads.interactivemedia.v3.internal;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;
/* loaded from: classes2.dex */
public final class np extends ne {
    private static final fx l = new fx();
    private final int m;
    private final long n;

    /* renamed from: o  reason: collision with root package name */
    private final nh f161o;
    private long p;
    private volatile boolean q;
    private boolean r;

    public np(sn snVar, sr srVar, bs bsVar, int i, Object obj, long j, long j2, long j3, long j4, long j5, int i2, long j6, nh nhVar) {
        super(snVar, srVar, bsVar, i, obj, j, j2, j3, j4, j5);
        this.m = i2;
        this.n = j6;
        this.f161o = nhVar;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.to
    public final void a() {
        this.q = true;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.to
    public final void b() throws IOException, InterruptedException {
        long j;
        long j2;
        sr a = this.c.a(this.p);
        try {
            ty tyVar = this.j;
            fr frVar = new fr(tyVar, a.d, tyVar.a(a));
            if (this.p == 0) {
                nj c = c();
                c.a(this.n);
                nh nhVar = this.f161o;
                long j3 = this.a;
                if (j3 == C.TIME_UNSET) {
                    j = -9223372036854775807L;
                } else {
                    j = j3 - this.n;
                }
                long j4 = this.b;
                if (j4 == C.TIME_UNSET) {
                    j2 = -9223372036854775807L;
                } else {
                    j2 = j4 - this.n;
                }
                nhVar.a(c, j, j2);
            }
            fq fqVar = this.f161o.a;
            boolean z = false;
            int i = 0;
            while (i == 0 && !this.q) {
                i = fqVar.a(frVar, l);
            }
            if (i != 1) {
                z = true;
            }
            qi.c(z);
            this.p = frVar.c() - this.c.d;
            vf.a((sn) this.j);
            this.r = true;
        } catch (Throwable th) {
            vf.a((sn) this.j);
            throw th;
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ns
    public final long g() {
        return this.k + this.m;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ns
    public final boolean h() {
        return this.r;
    }
}
