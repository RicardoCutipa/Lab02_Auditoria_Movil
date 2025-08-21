package o;

import o.h17;
/* loaded from: classes2.dex */
public final class yx8 implements h17 {
    public final wx8 a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;

    public yx8(wx8 wx8Var, int i, long j, long j2) {
        this.a = wx8Var;
        this.b = i;
        this.c = j;
        long j3 = (j2 - j) / wx8Var.e;
        this.d = j3;
        this.e = a(j3);
    }

    public final long a(long j) {
        return ni8.E0(j * this.b, 1000000L, this.a.c);
    }

    @Override // o.h17
    public long getDurationUs() {
        return this.e;
    }

    @Override // o.h17
    public h17.a getSeekPoints(long j) {
        long s = ni8.s((this.a.c * j) / (this.b * 1000000), 0L, this.d - 1);
        long j2 = this.c + (this.a.e * s);
        long a = a(s);
        j17 j17Var = new j17(a, j2);
        if (a < j && s != this.d - 1) {
            long j3 = s + 1;
            return new h17.a(j17Var, new j17(a(j3), this.c + (this.a.e * j3)));
        }
        return new h17.a(j17Var);
    }

    @Override // o.h17
    public boolean isSeekable() {
        return true;
    }
}
