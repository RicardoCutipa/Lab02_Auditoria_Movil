package o;

import o.an2;
import o.h17;
/* loaded from: classes2.dex */
public final class zm2 implements h17 {
    public final an2 a;
    public final long b;

    public zm2(an2 an2Var, long j) {
        this.a = an2Var;
        this.b = j;
    }

    public final j17 a(long j, long j2) {
        return new j17((j * 1000000) / this.a.e, this.b + j2);
    }

    @Override // o.h17
    public long getDurationUs() {
        return this.a.h();
    }

    @Override // o.h17
    public h17.a getSeekPoints(long j) {
        long j2;
        ju.e(this.a.k);
        an2 an2Var = this.a;
        an2.a aVar = an2Var.k;
        long[] jArr = aVar.a;
        long[] jArr2 = aVar.b;
        int i = ni8.i(jArr, an2Var.k(j), true, false);
        long j3 = 0;
        if (i == -1) {
            j2 = 0;
        } else {
            j2 = jArr[i];
        }
        if (i != -1) {
            j3 = jArr2[i];
        }
        j17 a = a(j2, j3);
        if (a.a != j && i != jArr.length - 1) {
            int i2 = i + 1;
            return new h17.a(a, a(jArr[i2], jArr2[i2]));
        }
        return new h17.a(a);
    }

    @Override // o.h17
    public boolean isSeekable() {
        return true;
    }
}
