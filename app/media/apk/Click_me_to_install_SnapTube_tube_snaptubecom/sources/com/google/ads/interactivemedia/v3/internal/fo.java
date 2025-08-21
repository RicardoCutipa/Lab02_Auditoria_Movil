package com.google.ads.interactivemedia.v3.internal;

import com.mbridge.msdk.playercommon.exoplayer2.C;
/* loaded from: classes2.dex */
public class fo implements fy {
    private final long a;
    private final long b;
    private final int c;
    private final long d;
    private final int e;
    private final long f;

    public fo(long j, long j2, int i, int i2) {
        this.a = j;
        this.b = j2;
        this.c = i2 == -1 ? 1 : i2;
        this.e = i;
        if (j == -1) {
            this.d = -1L;
            this.f = C.TIME_UNSET;
            return;
        }
        this.d = j - j2;
        this.f = a(j, j2, i);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.fy
    public final boolean a() {
        return this.d != -1;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.fy
    public final long b() {
        return this.f;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.fy
    public final fz a(long j) {
        long j2 = this.d;
        if (j2 == -1) {
            return new fz(new gb(0L, this.b));
        }
        int i = this.c;
        long a = this.b + vf.a((((this.e * j) / 8000000) / i) * i, 0L, j2 - i);
        long b = b(a);
        gb gbVar = new gb(b, a);
        if (b < j) {
            int i2 = this.c;
            if (i2 + a < this.a) {
                long j3 = a + i2;
                return new fz(gbVar, new gb(b(j3), j3));
            }
        }
        return new fz(gbVar);
    }

    public final long b(long j) {
        return a(j, this.b, this.e);
    }

    private static long a(long j, long j2, int i) {
        return ((Math.max(0L, j - j2) << 3) * 1000000) / i;
    }
}
