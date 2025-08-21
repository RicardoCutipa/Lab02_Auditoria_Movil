package o;

import com.google.android.exoplayer2.Format;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import o.h17;
/* loaded from: classes2.dex */
public abstract class qp7 {
    public final zd5 a = new zd5();
    public x68 b;
    public tb2 c;
    public be5 d;
    public long e;
    public long f;
    public long g;
    public int h;
    public int i;
    public b j;
    public long k;
    public boolean l;
    public boolean m;

    /* loaded from: classes2.dex */
    public static class b {
        public Format a;
        public be5 b;
    }

    public long a(long j) {
        return (j * 1000000) / this.i;
    }

    public long b(long j) {
        return (this.i * j) / 1000000;
    }

    public void c(tb2 tb2Var, x68 x68Var) {
        this.c = tb2Var;
        this.b = x68Var;
        j(true);
    }

    public void d(long j) {
        this.g = j;
    }

    public abstract long e(em5 em5Var);

    public final int f(mb2 mb2Var, y06 y06Var) {
        int i = this.h;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    return i(mb2Var, y06Var);
                }
                throw new IllegalStateException();
            }
            mb2Var.skipFully((int) this.f);
            this.h = 2;
            return 0;
        }
        return g(mb2Var);
    }

    public final int g(mb2 mb2Var) {
        boolean z;
        boolean z2 = true;
        while (z2) {
            if (!this.a.d(mb2Var)) {
                this.h = 3;
                return -1;
            }
            this.k = mb2Var.getPosition() - this.f;
            z2 = h(this.a.c(), this.f, this.j);
            if (z2) {
                this.f = mb2Var.getPosition();
            }
        }
        Format format = this.j.a;
        this.i = format.w;
        if (!this.m) {
            this.b.c(format);
            this.m = true;
        }
        be5 be5Var = this.j.b;
        if (be5Var != null) {
            this.d = be5Var;
        } else if (mb2Var.getLength() == -1) {
            this.d = new c();
        } else {
            ae5 b2 = this.a.b();
            if ((b2.b & 4) != 0) {
                z = true;
            } else {
                z = false;
            }
            this.d = new ug1(this, this.f, mb2Var.getLength(), b2.h + b2.i, b2.c, z);
        }
        this.j = null;
        this.h = 2;
        this.a.f();
        return 0;
    }

    public abstract boolean h(em5 em5Var, long j, b bVar);

    public final int i(mb2 mb2Var, y06 y06Var) {
        long a2 = this.d.a(mb2Var);
        if (a2 >= 0) {
            y06Var.a = a2;
            return 1;
        }
        if (a2 < -1) {
            d(-(a2 + 2));
        }
        if (!this.l) {
            this.c.h(this.d.createSeekMap());
            this.l = true;
        }
        if (this.k <= 0 && !this.a.d(mb2Var)) {
            this.h = 3;
            return -1;
        }
        this.k = 0L;
        em5 c2 = this.a.c();
        long e = e(c2);
        if (e >= 0) {
            long j = this.g;
            if (j + e >= this.e) {
                long a3 = a(j);
                this.b.d(c2, c2.d());
                this.b.a(a3, 1, c2.d(), 0, null);
                this.e = -1L;
            }
        }
        this.g += e;
        return 0;
    }

    public void j(boolean z) {
        if (z) {
            this.j = new b();
            this.f = 0L;
            this.h = 0;
        } else {
            this.h = 1;
        }
        this.e = -1L;
        this.g = 0L;
    }

    public final void k(long j, long j2) {
        this.a.e();
        if (j == 0) {
            j(!this.l);
        } else if (this.h != 0) {
            long b2 = b(j2);
            this.e = b2;
            this.d.startSeek(b2);
            this.h = 2;
        }
    }

    /* loaded from: classes2.dex */
    public static final class c implements be5 {
        public c() {
        }

        @Override // o.be5
        public long a(mb2 mb2Var) {
            return -1L;
        }

        @Override // o.be5
        public h17 createSeekMap() {
            return new h17.b(C.TIME_UNSET);
        }

        @Override // o.be5
        public void startSeek(long j) {
        }
    }
}
