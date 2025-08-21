package o;

import o.h17;
/* loaded from: classes2.dex */
public final class j69 implements com.google.android.exoplayer2.extractor.mp3.a {
    public final long a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;
    public final long[] f;

    public j69(long j, int i, long j2) {
        this(j, i, j2, -1L, null);
    }

    public static j69 a(long j, long j2, yv4 yv4Var, em5 em5Var) {
        int D;
        int i = yv4Var.g;
        int i2 = yv4Var.d;
        int k = em5Var.k();
        if ((k & 1) == 1 && (D = em5Var.D()) != 0) {
            long E0 = ni8.E0(D, i * 1000000, i2);
            if ((k & 6) != 6) {
                return new j69(j2, yv4Var.c, E0);
            }
            long B = em5Var.B();
            long[] jArr = new long[100];
            for (int i3 = 0; i3 < 100; i3++) {
                jArr[i3] = em5Var.z();
            }
            if (j != -1) {
                long j3 = j2 + B;
                if (j != j3) {
                    ga4.i("XingSeeker", "XING data size mismatch: " + j + ", " + j3);
                }
            }
            return new j69(j2, yv4Var.c, E0, B, jArr);
        }
        return null;
    }

    public final long b(int i) {
        return (this.c * i) / 100;
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.a
    public long c() {
        return this.e;
    }

    @Override // o.h17
    public long getDurationUs() {
        return this.c;
    }

    @Override // o.h17
    public h17.a getSeekPoints(long j) {
        double d;
        if (!isSeekable()) {
            return new h17.a(new j17(0L, this.a + this.b));
        }
        long s = ni8.s(j, 0L, this.c);
        double d2 = (s * 100.0d) / this.c;
        double d3 = 0.0d;
        if (d2 > 0.0d) {
            if (d2 >= 100.0d) {
                d3 = 256.0d;
            } else {
                int i = (int) d2;
                long[] jArr = (long[]) ju.e(this.f);
                double d4 = jArr[i];
                if (i == 99) {
                    d = 256.0d;
                } else {
                    d = jArr[i + 1];
                }
                d3 = d4 + ((d2 - i) * (d - d4));
            }
        }
        return new h17.a(new j17(s, this.a + ni8.s(Math.round((d3 / 256.0d) * this.d), this.b, this.d - 1)));
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.a
    public long getTimeUs(long j) {
        long j2;
        double d;
        long j3 = j - this.a;
        if (isSeekable() && j3 > this.b) {
            long[] jArr = (long[]) ju.e(this.f);
            double d2 = (j3 * 256.0d) / this.d;
            int i = ni8.i(jArr, (long) d2, true, true);
            long b = b(i);
            long j4 = jArr[i];
            int i2 = i + 1;
            long b2 = b(i2);
            if (i == 99) {
                j2 = 256;
            } else {
                j2 = jArr[i2];
            }
            if (j4 == j2) {
                d = 0.0d;
            } else {
                d = (d2 - j4) / (j2 - j4);
            }
            return b + Math.round(d * (b2 - b));
        }
        return 0L;
    }

    @Override // o.h17
    public boolean isSeekable() {
        if (this.f != null) {
            return true;
        }
        return false;
    }

    public j69(long j, int i, long j2, long j3, long[] jArr) {
        this.a = j;
        this.b = i;
        this.c = j2;
        this.f = jArr;
        this.d = j3;
        this.e = j3 != -1 ? j + j3 : -1L;
    }
}
