package com.google.ads.interactivemedia.v3.internal;

import android.util.Log;
/* loaded from: classes2.dex */
final class gt implements gr {
    private final long a;
    private final int b;
    private final long c;
    private final long d;
    private final long e;
    private final long[] f;

    private gt(long j, int i, long j2) {
        this(j, i, j2, -1L, null);
    }

    public static gt a(long j, long j2, fw fwVar, ut utVar) {
        int p;
        int i = fwVar.g;
        int i2 = fwVar.d;
        int l = utVar.l();
        if ((l & 1) != 1 || (p = utVar.p()) == 0) {
            return null;
        }
        long c = vf.c(p, i * 1000000, i2);
        if ((l & 6) != 6) {
            return new gt(j2, fwVar.c, c);
        }
        long p2 = utVar.p();
        long[] jArr = new long[100];
        for (int i3 = 0; i3 < 100; i3++) {
            jArr[i3] = utVar.e();
        }
        if (j != -1) {
            long j3 = j2 + p2;
            if (j != j3) {
                StringBuilder sb = new StringBuilder(67);
                sb.append("XING data size mismatch: ");
                sb.append(j);
                sb.append(", ");
                sb.append(j3);
                Log.w("XingSeeker", sb.toString());
            }
        }
        return new gt(j2, fwVar.c, c, p2, jArr);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.fy
    public final long b() {
        return this.c;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.gr
    public final long c(long j) {
        long j2 = j - this.a;
        if (!a() || j2 <= this.b) {
            return 0L;
        }
        long[] jArr = (long[]) qi.a(this.f);
        double d = (j2 * 256.0d) / this.d;
        int a = vf.a(jArr, (long) d, true, true);
        long a2 = a(a);
        long j3 = jArr[a];
        int i = a + 1;
        long a3 = a(i);
        long j4 = a == 99 ? 256L : jArr[i];
        return a2 + Math.round((j3 == j4 ? 0.0d : (d - j3) / (j4 - j3)) * (a3 - a2));
    }

    private gt(long j, int i, long j2, long j3, long[] jArr) {
        this.a = j;
        this.b = i;
        this.c = j2;
        this.f = jArr;
        this.d = j3;
        this.e = j3 != -1 ? j + j3 : -1L;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.gr
    public final long c() {
        return this.e;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.fy
    public final boolean a() {
        return this.f != null;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.fy
    public final fz a(long j) {
        long[] jArr;
        if (!a()) {
            return new fz(new gb(0L, this.a + this.b));
        }
        long a = vf.a(j, 0L, this.c);
        double d = (a * 100.0d) / this.c;
        double d2 = 0.0d;
        if (d > 0.0d) {
            if (d >= 100.0d) {
                d2 = 256.0d;
            } else {
                int i = (int) d;
                double d3 = ((long[]) qi.a(this.f))[i];
                d2 = d3 + ((d - i) * ((i == 99 ? 256.0d : jArr[i + 1]) - d3));
            }
        }
        return new fz(new gb(a, this.a + vf.a(Math.round((d2 / 256.0d) * this.d), this.b, this.d - 1)));
    }

    private final long a(int i) {
        return (this.c * i) / 100;
    }
}
