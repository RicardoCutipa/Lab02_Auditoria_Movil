package o;
/* loaded from: classes2.dex */
public final class bc1 implements zb1 {
    public final jo0 a;
    public final long b;

    public bc1(jo0 jo0Var, long j) {
        this.a = jo0Var;
        this.b = j;
    }

    @Override // o.zb1
    public long a(long j, long j2) {
        return this.a.d[(int) j];
    }

    @Override // o.zb1
    public rb6 b(long j) {
        jo0 jo0Var = this.a;
        int i = (int) j;
        return new rb6(null, jo0Var.c[i], jo0Var.b[i]);
    }

    @Override // o.zb1
    public long c(long j, long j2) {
        return this.a.a(j + this.b);
    }

    @Override // o.zb1
    public int d(long j) {
        return this.a.a;
    }

    @Override // o.zb1
    public boolean e() {
        return true;
    }

    @Override // o.zb1
    public long f() {
        return 0L;
    }

    @Override // o.zb1
    public long getTimeUs(long j) {
        return this.a.e[(int) j] - this.b;
    }
}
