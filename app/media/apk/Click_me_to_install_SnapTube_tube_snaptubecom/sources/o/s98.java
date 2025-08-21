package o;

import com.mbridge.msdk.playercommon.exoplayer2.C;
/* loaded from: classes2.dex */
public final class s98 {
    public boolean c;
    public boolean d;
    public boolean e;
    public final o38 a = new o38(0);
    public long f = C.TIME_UNSET;
    public long g = C.TIME_UNSET;
    public long h = C.TIME_UNSET;
    public final em5 b = new em5();

    public final int a(mb2 mb2Var) {
        this.b.J(ni8.f);
        this.c = true;
        mb2Var.resetPeekPosition();
        return 0;
    }

    public long b() {
        return this.h;
    }

    public o38 c() {
        return this.a;
    }

    public boolean d() {
        return this.c;
    }

    public int e(mb2 mb2Var, y06 y06Var, int i) {
        if (i <= 0) {
            return a(mb2Var);
        }
        if (!this.e) {
            return h(mb2Var, y06Var, i);
        }
        if (this.g == C.TIME_UNSET) {
            return a(mb2Var);
        }
        if (!this.d) {
            return f(mb2Var, y06Var, i);
        }
        long j = this.f;
        if (j == C.TIME_UNSET) {
            return a(mb2Var);
        }
        this.h = this.a.b(this.g) - this.a.b(j);
        return a(mb2Var);
    }

    public final int f(mb2 mb2Var, y06 y06Var, int i) {
        int min = (int) Math.min(112800L, mb2Var.getLength());
        long j = 0;
        if (mb2Var.getPosition() != j) {
            y06Var.a = j;
            return 1;
        }
        this.b.I(min);
        mb2Var.resetPeekPosition();
        mb2Var.peekFully(this.b.a, 0, min);
        this.f = g(this.b, i);
        this.d = true;
        return 0;
    }

    public final long g(em5 em5Var, int i) {
        int d = em5Var.d();
        for (int c = em5Var.c(); c < d; c++) {
            if (em5Var.a[c] == 71) {
                long b = u98.b(em5Var, c, i);
                if (b != C.TIME_UNSET) {
                    return b;
                }
            }
        }
        return C.TIME_UNSET;
    }

    public final int h(mb2 mb2Var, y06 y06Var, int i) {
        long length = mb2Var.getLength();
        int min = (int) Math.min(112800L, length);
        long j = length - min;
        if (mb2Var.getPosition() != j) {
            y06Var.a = j;
            return 1;
        }
        this.b.I(min);
        mb2Var.resetPeekPosition();
        mb2Var.peekFully(this.b.a, 0, min);
        this.g = i(this.b, i);
        this.e = true;
        return 0;
    }

    public final long i(em5 em5Var, int i) {
        int c = em5Var.c();
        int d = em5Var.d();
        while (true) {
            d--;
            if (d < c) {
                return C.TIME_UNSET;
            }
            if (em5Var.a[d] == 71) {
                long b = u98.b(em5Var, d, i);
                if (b != C.TIME_UNSET) {
                    return b;
                }
            }
        }
    }
}
