package com.google.ads.interactivemedia.v3.internal;

import android.util.Log;
/* loaded from: classes2.dex */
final class gs implements gr {
    private final long[] a;
    private final long[] b;
    private final long c;
    private final long d;

    private gs(long[] jArr, long[] jArr2, long j, long j2) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j;
        this.d = j2;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.fy
    public final boolean a() {
        return true;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.fy
    public final long b() {
        return this.c;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.gr
    public final long c(long j) {
        return this.a[vf.a(this.b, j, true, true)];
    }

    public static gs a(long j, long j2, fw fwVar, ut utVar) {
        int e;
        utVar.d(10);
        int l = utVar.l();
        if (l <= 0) {
            return null;
        }
        int i = fwVar.d;
        long c = vf.c(l, (i >= 32000 ? 1152 : 576) * 1000000, i);
        int f = utVar.f();
        int f2 = utVar.f();
        int f3 = utVar.f();
        utVar.d(2);
        long j3 = j2 + fwVar.c;
        long[] jArr = new long[f];
        long[] jArr2 = new long[f];
        int i2 = 0;
        long j4 = j2;
        while (i2 < f) {
            int i3 = f2;
            long j5 = j3;
            jArr[i2] = (i2 * c) / f;
            jArr2[i2] = Math.max(j4, j5);
            if (f3 == 1) {
                e = utVar.e();
            } else if (f3 == 2) {
                e = utVar.f();
            } else if (f3 == 3) {
                e = utVar.i();
            } else if (f3 != 4) {
                return null;
            } else {
                e = utVar.p();
            }
            j4 += e * i3;
            i2++;
            j3 = j5;
            f2 = i3;
        }
        if (j != -1 && j != j4) {
            StringBuilder sb = new StringBuilder(67);
            sb.append("VBRI data size mismatch: ");
            sb.append(j);
            sb.append(", ");
            sb.append(j4);
            Log.w("VbriSeeker", sb.toString());
        }
        return new gs(jArr, jArr2, c, j4);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.gr
    public final long c() {
        return this.d;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.fy
    public final fz a(long j) {
        int a = vf.a(this.a, j, true, true);
        gb gbVar = new gb(this.a[a], this.b[a]);
        if (gbVar.b < j && a != this.a.length - 1) {
            int i = a + 1;
            return new fz(gbVar, new gb(this.a[i], this.b[i]));
        }
        return new fz(gbVar);
    }
}
