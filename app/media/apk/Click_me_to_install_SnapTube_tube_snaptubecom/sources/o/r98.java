package o;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import o.t90;
/* loaded from: classes2.dex */
public final class r98 extends t90 {

    /* loaded from: classes2.dex */
    public static final class a implements t90.f {
        public final o38 a;
        public final em5 b = new em5();
        public final int c;

        public a(int i, o38 o38Var) {
            this.c = i;
            this.a = o38Var;
        }

        @Override // o.t90.f
        public t90.e a(mb2 mb2Var, long j) {
            long position = mb2Var.getPosition();
            int min = (int) Math.min(112800L, mb2Var.getLength() - position);
            this.b.I(min);
            mb2Var.peekFully(this.b.a, 0, min);
            return c(this.b, j, position);
        }

        @Override // o.t90.f
        public void b() {
            this.b.J(ni8.f);
        }

        public final t90.e c(em5 em5Var, long j, long j2) {
            int a;
            int a2;
            int d = em5Var.d();
            long j3 = -1;
            long j4 = -1;
            long j5 = -9223372036854775807L;
            while (em5Var.a() >= 188 && (a2 = (a = u98.a(em5Var.a, em5Var.c(), d)) + 188) <= d) {
                long b = u98.b(em5Var, a, this.c);
                if (b != C.TIME_UNSET) {
                    long b2 = this.a.b(b);
                    if (b2 > j) {
                        if (j5 == C.TIME_UNSET) {
                            return t90.e.d(b2, j2);
                        }
                        return t90.e.e(j2 + j4);
                    } else if (100000 + b2 > j) {
                        return t90.e.e(j2 + a);
                    } else {
                        j4 = a;
                        j5 = b2;
                    }
                }
                em5Var.M(a2);
                j3 = a2;
            }
            if (j5 != C.TIME_UNSET) {
                return t90.e.f(j5, j2 + j3);
            }
            return t90.e.d;
        }
    }

    public r98(o38 o38Var, long j, long j2, int i) {
        super(new t90.b(), new a(i, o38Var), j, 0L, j + 1, 0L, j2, 188L, 940);
    }
}
