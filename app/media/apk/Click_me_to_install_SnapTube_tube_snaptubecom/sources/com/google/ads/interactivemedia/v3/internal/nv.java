package com.google.ads.interactivemedia.v3.internal;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;
/* loaded from: classes2.dex */
public final class nv extends ne {
    private final int l;
    private final bs m;
    private long n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f162o;

    public nv(sn snVar, sr srVar, bs bsVar, int i, Object obj, long j, long j2, long j3, int i2, bs bsVar2) {
        super(snVar, srVar, bsVar, i, obj, j, j2, C.TIME_UNSET, C.TIME_UNSET, j3);
        this.l = i2;
        this.m = bsVar2;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.to
    public final void a() {
    }

    @Override // com.google.ads.interactivemedia.v3.internal.to
    public final void b() throws IOException, InterruptedException {
        try {
            long a = this.j.a(this.c.a(this.n));
            if (a != -1) {
                a += this.n;
            }
            fr frVar = new fr(this.j, this.n, a);
            nj c = c();
            c.a(0L);
            gc a2 = c.a(this.l);
            a2.a(this.m);
            for (int i = 0; i != -1; i = a2.a(frVar, Integer.MAX_VALUE, true)) {
                this.n += i;
            }
            a2.a(this.h, 1, (int) this.n, 0, null);
            vf.a((sn) this.j);
            this.f162o = true;
        } catch (Throwable th) {
            vf.a((sn) this.j);
            throw th;
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ns
    public final boolean h() {
        return this.f162o;
    }
}
