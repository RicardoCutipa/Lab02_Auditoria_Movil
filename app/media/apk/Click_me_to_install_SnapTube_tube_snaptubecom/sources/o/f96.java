package o;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import o.t90;
/* loaded from: classes2.dex */
public final class f96 extends t90 {

    /* loaded from: classes2.dex */
    public static final class b implements t90.f {
        public final o38 a;
        public final em5 b;

        public static void d(em5 em5Var) {
            int k;
            int d = em5Var.d();
            if (em5Var.a() < 10) {
                em5Var.M(d);
                return;
            }
            em5Var.N(9);
            int z = em5Var.z() & 7;
            if (em5Var.a() < z) {
                em5Var.M(d);
                return;
            }
            em5Var.N(z);
            if (em5Var.a() < 4) {
                em5Var.M(d);
                return;
            }
            if (f96.k(em5Var.a, em5Var.c()) == 443) {
                em5Var.N(4);
                int F = em5Var.F();
                if (em5Var.a() < F) {
                    em5Var.M(d);
                    return;
                }
                em5Var.N(F);
            }
            while (em5Var.a() >= 4 && (k = f96.k(em5Var.a, em5Var.c())) != 442 && k != 441 && (k >>> 8) == 1) {
                em5Var.N(4);
                if (em5Var.a() < 2) {
                    em5Var.M(d);
                    return;
                }
                em5Var.M(Math.min(em5Var.d(), em5Var.c() + em5Var.F()));
            }
        }

        @Override // o.t90.f
        public t90.e a(mb2 mb2Var, long j) {
            long position = mb2Var.getPosition();
            int min = (int) Math.min(20000L, mb2Var.getLength() - position);
            this.b.I(min);
            mb2Var.peekFully(this.b.a, 0, min);
            return c(this.b, j, position);
        }

        @Override // o.t90.f
        public void b() {
            this.b.J(ni8.f);
        }

        public final t90.e c(em5 em5Var, long j, long j2) {
            int i = -1;
            long j3 = -9223372036854775807L;
            int i2 = -1;
            while (em5Var.a() >= 4) {
                if (f96.k(em5Var.a, em5Var.c()) != 442) {
                    em5Var.N(1);
                } else {
                    em5Var.N(4);
                    long l = g96.l(em5Var);
                    if (l != C.TIME_UNSET) {
                        long b = this.a.b(l);
                        if (b > j) {
                            if (j3 == C.TIME_UNSET) {
                                return t90.e.d(b, j2);
                            }
                            return t90.e.e(j2 + i2);
                        } else if (100000 + b > j) {
                            return t90.e.e(j2 + em5Var.c());
                        } else {
                            i2 = em5Var.c();
                            j3 = b;
                        }
                    }
                    d(em5Var);
                    i = em5Var.c();
                }
            }
            if (j3 != C.TIME_UNSET) {
                return t90.e.f(j3, j2 + i);
            }
            return t90.e.d;
        }

        public b(o38 o38Var) {
            this.a = o38Var;
            this.b = new em5();
        }
    }

    public f96(o38 o38Var, long j, long j2) {
        super(new t90.b(), new b(o38Var), j, 0L, j + 1, 0L, j2, 188L, 1000);
    }

    public static int k(byte[] bArr, int i) {
        return (bArr[i + 3] & 255) | ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
    }
}
