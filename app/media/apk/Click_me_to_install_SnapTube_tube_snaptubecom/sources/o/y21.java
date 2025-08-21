package o;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import o.h17;
/* loaded from: classes2.dex */
public class y21 implements h17 {
    public final long a;
    public final long b;
    public final int c;
    public final long d;
    public final int e;
    public final long f;

    public y21(long j, long j2, int i, int i2) {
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
        this.f = d(j, j2, i);
    }

    public static long d(long j, long j2, int i) {
        return (Math.max(0L, j - j2) * 8000000) / i;
    }

    public final long a(long j) {
        int i = this.c;
        return this.b + ni8.s((((j * this.e) / 8000000) / i) * i, 0L, this.d - i);
    }

    public long b(long j) {
        return d(j, this.b, this.e);
    }

    @Override // o.h17
    public long getDurationUs() {
        return this.f;
    }

    @Override // o.h17
    public h17.a getSeekPoints(long j) {
        if (this.d == -1) {
            return new h17.a(new j17(0L, this.b));
        }
        long a = a(j);
        long b = b(a);
        j17 j17Var = new j17(b, a);
        if (b < j) {
            int i = this.c;
            if (i + a < this.a) {
                long j2 = a + i;
                return new h17.a(j17Var, new j17(b(j2), j2));
            }
        }
        return new h17.a(j17Var);
    }

    @Override // o.h17
    public boolean isSeekable() {
        if (this.d != -1) {
            return true;
        }
        return false;
    }
}
