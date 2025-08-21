package com.google.ads.interactivemedia.v3.internal;

import android.util.Pair;
/* loaded from: classes2.dex */
final class go implements gr {
    private final long[] a;
    private final long[] b;
    private final long c;

    private go(long[] jArr, long[] jArr2) {
        this.a = jArr;
        this.b = jArr2;
        this.c = at.b(jArr2[jArr2.length - 1]);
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
    public final long c() {
        return -1L;
    }

    public static go a(long j, ks ksVar) {
        int length = ksVar.d.length;
        int i = length + 1;
        long[] jArr = new long[i];
        long[] jArr2 = new long[i];
        jArr[0] = j;
        long j2 = 0;
        jArr2[0] = 0;
        for (int i2 = 1; i2 <= length; i2++) {
            int i3 = i2 - 1;
            j += ksVar.a + ksVar.d[i3];
            j2 += ksVar.b + ksVar.e[i3];
            jArr[i2] = j;
            jArr2[i2] = j2;
        }
        return new go(jArr, jArr2);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.gr
    public final long c(long j) {
        return at.b(((Long) a(j, this.a, this.b).second).longValue());
    }

    @Override // com.google.ads.interactivemedia.v3.internal.fy
    public final fz a(long j) {
        Pair<Long, Long> a = a(at.a(vf.a(j, 0L, this.c)), this.b, this.a);
        return new fz(new gb(at.b(((Long) a.first).longValue()), ((Long) a.second).longValue()));
    }

    private static Pair<Long, Long> a(long j, long[] jArr, long[] jArr2) {
        int a = vf.a(jArr, j, true, true);
        long j2 = jArr[a];
        long j3 = jArr2[a];
        int i = a + 1;
        if (i == jArr.length) {
            return Pair.create(Long.valueOf(j2), Long.valueOf(j3));
        }
        long j4 = jArr[i];
        return Pair.create(Long.valueOf(j), Long.valueOf(((long) ((j4 == j2 ? 0.0d : (j - j2) / (j4 - j2)) * (jArr2[i] - j3))) + j3));
    }
}
