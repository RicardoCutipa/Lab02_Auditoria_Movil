package o;

import android.support.v4.media.session.PlaybackStateCompat;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import o.h17;
/* loaded from: classes2.dex */
public abstract class t90 {
    public final a a;
    public final f b;
    public c c;
    public final int d;

    /* loaded from: classes2.dex */
    public static class a implements h17 {
        public final d a;
        public final long b;
        public final long c;
        public final long d;
        public final long e;
        public final long f;
        public final long g;

        public a(d dVar, long j, long j2, long j3, long j4, long j5, long j6) {
            this.a = dVar;
            this.b = j;
            this.c = j2;
            this.d = j3;
            this.e = j4;
            this.f = j5;
            this.g = j6;
        }

        public long g(long j) {
            return this.a.a(j);
        }

        @Override // o.h17
        public long getDurationUs() {
            return this.b;
        }

        @Override // o.h17
        public h17.a getSeekPoints(long j) {
            return new h17.a(new j17(j, c.h(this.a.a(j), this.c, this.d, this.e, this.f, this.g)));
        }

        @Override // o.h17
        public boolean isSeekable() {
            return true;
        }
    }

    /* loaded from: classes2.dex */
    public static class c {
        public final long a;
        public final long b;
        public final long c;
        public long d;
        public long e;
        public long f;
        public long g;
        public long h;

        public c(long j, long j2, long j3, long j4, long j5, long j6, long j7) {
            this.a = j;
            this.b = j2;
            this.d = j3;
            this.e = j4;
            this.f = j5;
            this.g = j6;
            this.c = j7;
            this.h = h(j2, j3, j4, j5, j6, j7);
        }

        public static long h(long j, long j2, long j3, long j4, long j5, long j6) {
            if (j4 + 1 < j5 && j2 + 1 < j3) {
                long j7 = ((float) (j - j2)) * (((float) (j5 - j4)) / ((float) (j3 - j2)));
                return ni8.s(((j7 + j4) - j6) - (j7 / 20), j4, j5 - 1);
            }
            return j4;
        }

        public final long i() {
            return this.g;
        }

        public final long j() {
            return this.f;
        }

        public final long k() {
            return this.h;
        }

        public final long l() {
            return this.a;
        }

        public final long m() {
            return this.b;
        }

        public final void n() {
            this.h = h(this.b, this.d, this.e, this.f, this.g, this.c);
        }

        public final void o(long j, long j2) {
            this.e = j;
            this.g = j2;
            n();
        }

        public final void p(long j, long j2) {
            this.d = j;
            this.f = j2;
            n();
        }
    }

    /* loaded from: classes2.dex */
    public interface d {
        long a(long j);
    }

    /* loaded from: classes2.dex */
    public static final class e {
        public static final e d = new e(-3, C.TIME_UNSET, -1);
        public final int a;
        public final long b;
        public final long c;

        public e(int i, long j, long j2) {
            this.a = i;
            this.b = j;
            this.c = j2;
        }

        public static e d(long j, long j2) {
            return new e(-1, j, j2);
        }

        public static e e(long j) {
            return new e(0, C.TIME_UNSET, j);
        }

        public static e f(long j, long j2) {
            return new e(-2, j, j2);
        }
    }

    /* loaded from: classes2.dex */
    public interface f {
        e a(mb2 mb2Var, long j);

        void b();
    }

    public t90(d dVar, f fVar, long j, long j2, long j3, long j4, long j5, long j6, int i) {
        this.b = fVar;
        this.d = i;
        this.a = new a(dVar, j, j2, j3, j4, j5, j6);
    }

    public c a(long j) {
        return new c(j, this.a.g(j), this.a.c, this.a.d, this.a.e, this.a.f, this.a.g);
    }

    public final h17 b() {
        return this.a;
    }

    public int c(mb2 mb2Var, y06 y06Var) {
        f fVar = (f) ju.e(this.b);
        while (true) {
            c cVar = (c) ju.e(this.c);
            long j = cVar.j();
            long i = cVar.i();
            long k = cVar.k();
            if (i - j <= this.d) {
                e(false, j);
                return g(mb2Var, j, y06Var);
            } else if (!i(mb2Var, k)) {
                return g(mb2Var, k, y06Var);
            } else {
                mb2Var.resetPeekPosition();
                e a2 = fVar.a(mb2Var, cVar.m());
                int i2 = a2.a;
                if (i2 != -3) {
                    if (i2 == -2) {
                        cVar.p(a2.b, a2.c);
                    } else if (i2 == -1) {
                        cVar.o(a2.b, a2.c);
                    } else if (i2 == 0) {
                        e(true, a2.c);
                        i(mb2Var, a2.c);
                        return g(mb2Var, a2.c, y06Var);
                    } else {
                        throw new IllegalStateException("Invalid case");
                    }
                } else {
                    e(false, k);
                    return g(mb2Var, k, y06Var);
                }
            }
        }
    }

    public final boolean d() {
        if (this.c != null) {
            return true;
        }
        return false;
    }

    public final void e(boolean z, long j) {
        this.c = null;
        this.b.b();
        f(z, j);
    }

    public final int g(mb2 mb2Var, long j, y06 y06Var) {
        if (j == mb2Var.getPosition()) {
            return 0;
        }
        y06Var.a = j;
        return 1;
    }

    public final void h(long j) {
        c cVar = this.c;
        if (cVar != null && cVar.l() == j) {
            return;
        }
        this.c = a(j);
    }

    public final boolean i(mb2 mb2Var, long j) {
        long position = j - mb2Var.getPosition();
        if (position >= 0 && position <= PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
            mb2Var.skipFully((int) position);
            return true;
        }
        return false;
    }

    /* loaded from: classes2.dex */
    public static final class b implements d {
        @Override // o.t90.d
        public long a(long j) {
            return j;
        }
    }

    public void f(boolean z, long j) {
    }
}
