package o;

import java.util.Arrays;
import o.h17;
/* loaded from: classes2.dex */
public final class jo0 implements h17 {
    public final int a;
    public final int[] b;
    public final long[] c;
    public final long[] d;
    public final long[] e;
    public final long f;

    public jo0(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
        this.b = iArr;
        this.c = jArr;
        this.d = jArr2;
        this.e = jArr3;
        int length = iArr.length;
        this.a = length;
        if (length > 0) {
            this.f = jArr2[length - 1] + jArr3[length - 1];
        } else {
            this.f = 0L;
        }
    }

    public int a(long j) {
        return ni8.i(this.e, j, true, true);
    }

    @Override // o.h17
    public long getDurationUs() {
        return this.f;
    }

    @Override // o.h17
    public h17.a getSeekPoints(long j) {
        int a = a(j);
        j17 j17Var = new j17(this.e[a], this.c[a]);
        if (j17Var.a < j && a != this.a - 1) {
            int i = a + 1;
            return new h17.a(j17Var, new j17(this.e[i], this.c[i]));
        }
        return new h17.a(j17Var);
    }

    @Override // o.h17
    public boolean isSeekable() {
        return true;
    }

    public String toString() {
        return "ChunkIndex(length=" + this.a + ", sizes=" + Arrays.toString(this.b) + ", offsets=" + Arrays.toString(this.c) + ", timeUs=" + Arrays.toString(this.e) + ", durationsUs=" + Arrays.toString(this.d) + ")";
    }
}
