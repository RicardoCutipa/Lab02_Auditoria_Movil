package o;

import com.mbridge.msdk.playercommon.exoplayer2.C;
/* loaded from: classes2.dex */
public final class g96 {
    public boolean c;
    public boolean d;
    public boolean e;
    public final o38 a = new o38(0);
    public long f = C.TIME_UNSET;
    public long g = C.TIME_UNSET;
    public long h = C.TIME_UNSET;
    public final em5 b = new em5();

    public static boolean a(byte[] bArr) {
        if ((bArr[0] & 196) != 68 || (bArr[2] & 4) != 4 || (bArr[4] & 4) != 4 || (bArr[5] & 1) != 1 || (bArr[8] & 3) != 3) {
            return false;
        }
        return true;
    }

    public static long l(em5 em5Var) {
        int c = em5Var.c();
        if (em5Var.a() < 9) {
            return C.TIME_UNSET;
        }
        byte[] bArr = new byte[9];
        em5Var.h(bArr, 0, 9);
        em5Var.M(c);
        if (!a(bArr)) {
            return C.TIME_UNSET;
        }
        return m(bArr);
    }

    public static long m(byte[] bArr) {
        byte b = bArr[0];
        byte b2 = bArr[2];
        return (((b & 56) >> 3) << 30) | ((b & 3) << 28) | ((bArr[1] & 255) << 20) | (((b2 & 248) >> 3) << 15) | ((b2 & 3) << 13) | ((bArr[3] & 255) << 5) | ((bArr[4] & 248) >> 3);
    }

    public final int b(mb2 mb2Var) {
        this.b.J(ni8.f);
        this.c = true;
        mb2Var.resetPeekPosition();
        return 0;
    }

    public long c() {
        return this.h;
    }

    public o38 d() {
        return this.a;
    }

    public boolean e() {
        return this.c;
    }

    public final int f(byte[] bArr, int i) {
        return (bArr[i + 3] & 255) | ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
    }

    public int g(mb2 mb2Var, y06 y06Var) {
        if (!this.e) {
            return j(mb2Var, y06Var);
        }
        if (this.g == C.TIME_UNSET) {
            return b(mb2Var);
        }
        if (!this.d) {
            return h(mb2Var, y06Var);
        }
        long j = this.f;
        if (j == C.TIME_UNSET) {
            return b(mb2Var);
        }
        this.h = this.a.b(this.g) - this.a.b(j);
        return b(mb2Var);
    }

    public final int h(mb2 mb2Var, y06 y06Var) {
        int min = (int) Math.min(20000L, mb2Var.getLength());
        long j = 0;
        if (mb2Var.getPosition() != j) {
            y06Var.a = j;
            return 1;
        }
        this.b.I(min);
        mb2Var.resetPeekPosition();
        mb2Var.peekFully(this.b.a, 0, min);
        this.f = i(this.b);
        this.d = true;
        return 0;
    }

    public final long i(em5 em5Var) {
        int d = em5Var.d();
        for (int c = em5Var.c(); c < d - 3; c++) {
            if (f(em5Var.a, c) == 442) {
                em5Var.M(c + 4);
                long l = l(em5Var);
                if (l != C.TIME_UNSET) {
                    return l;
                }
            }
        }
        return C.TIME_UNSET;
    }

    public final int j(mb2 mb2Var, y06 y06Var) {
        long length = mb2Var.getLength();
        int min = (int) Math.min(20000L, length);
        long j = length - min;
        if (mb2Var.getPosition() != j) {
            y06Var.a = j;
            return 1;
        }
        this.b.I(min);
        mb2Var.resetPeekPosition();
        mb2Var.peekFully(this.b.a, 0, min);
        this.g = k(this.b);
        this.e = true;
        return 0;
    }

    public final long k(em5 em5Var) {
        int c = em5Var.c();
        for (int d = em5Var.d() - 4; d >= c; d--) {
            if (f(em5Var.a, d) == 442) {
                em5Var.M(d + 4);
                long l = l(em5Var);
                if (l != C.TIME_UNSET) {
                    return l;
                }
            }
        }
        return C.TIME_UNSET;
    }
}
