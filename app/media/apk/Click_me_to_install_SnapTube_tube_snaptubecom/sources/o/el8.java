package o;

import o.h17;
/* loaded from: classes2.dex */
public final class el8 implements com.google.android.exoplayer2.extractor.mp3.a {
    public final long[] a;
    public final long[] b;
    public final long c;
    public final long d;

    public el8(long[] jArr, long[] jArr2, long j, long j2) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j;
        this.d = j2;
    }

    public static el8 a(long j, long j2, yv4 yv4Var, em5 em5Var) {
        int i;
        int z;
        em5Var.N(10);
        int k = em5Var.k();
        if (k <= 0) {
            return null;
        }
        int i2 = yv4Var.d;
        long j3 = k;
        if (i2 >= 32000) {
            i = 1152;
        } else {
            i = 576;
        }
        long E0 = ni8.E0(j3, i * 1000000, i2);
        int F = em5Var.F();
        int F2 = em5Var.F();
        int F3 = em5Var.F();
        em5Var.N(2);
        long j4 = j2 + yv4Var.c;
        long[] jArr = new long[F];
        long[] jArr2 = new long[F];
        int i3 = 0;
        long j5 = j2;
        while (i3 < F) {
            int i4 = F2;
            long j6 = j4;
            jArr[i3] = (i3 * E0) / F;
            jArr2[i3] = Math.max(j5, j6);
            if (F3 != 1) {
                if (F3 != 2) {
                    if (F3 != 3) {
                        if (F3 != 4) {
                            return null;
                        }
                        z = em5Var.D();
                    } else {
                        z = em5Var.C();
                    }
                } else {
                    z = em5Var.F();
                }
            } else {
                z = em5Var.z();
            }
            j5 += z * i4;
            i3++;
            j4 = j6;
            F2 = i4;
        }
        if (j != -1 && j != j5) {
            ga4.i("VbriSeeker", "VBRI data size mismatch: " + j + ", " + j5);
        }
        return new el8(jArr, jArr2, E0, j5);
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.a
    public long c() {
        return this.d;
    }

    @Override // o.h17
    public long getDurationUs() {
        return this.c;
    }

    @Override // o.h17
    public h17.a getSeekPoints(long j) {
        int i = ni8.i(this.a, j, true, true);
        j17 j17Var = new j17(this.a[i], this.b[i]);
        if (j17Var.a < j && i != this.a.length - 1) {
            int i2 = i + 1;
            return new h17.a(j17Var, new j17(this.a[i2], this.b[i2]));
        }
        return new h17.a(j17Var);
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.a
    public long getTimeUs(long j) {
        return this.a[ni8.i(this.b, j, true, true)];
    }

    @Override // o.h17
    public boolean isSeekable() {
        return true;
    }
}
