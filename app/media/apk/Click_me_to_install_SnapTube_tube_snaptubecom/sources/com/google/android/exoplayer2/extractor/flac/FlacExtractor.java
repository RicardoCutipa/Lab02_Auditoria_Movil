package com.google.android.exoplayer2.extractor.flac;

import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.flac.FlacExtractor;
import com.google.android.exoplayer2.metadata.Metadata;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import o.ac2;
import o.an2;
import o.em5;
import o.h17;
import o.ju;
import o.mb2;
import o.ni8;
import o.tb2;
import o.um2;
import o.wm2;
import o.x68;
import o.xm2;
import o.y06;
import o.zm2;
/* loaded from: classes2.dex */
public final class FlacExtractor implements Extractor {

    /* renamed from: o  reason: collision with root package name */
    public static final ac2 f187o = new ac2() { // from class: o.vm2
        @Override // o.ac2
        public final Extractor[] createExtractors() {
            Extractor[] i;
            i = FlacExtractor.i();
            return i;
        }
    };
    public final byte[] a;
    public final em5 b;
    public final boolean c;
    public final wm2.a d;
    public tb2 e;
    public x68 f;
    public int g;
    public Metadata h;
    public an2 i;
    public int j;
    public int k;
    public um2 l;
    public int m;
    public long n;

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes2.dex */
    public @interface Flags {
    }

    public FlacExtractor() {
        this(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Extractor[] i() {
        return new Extractor[]{new FlacExtractor()};
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public boolean a(mb2 mb2Var) {
        xm2.c(mb2Var, false);
        return xm2.a(mb2Var);
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void b(tb2 tb2Var) {
        this.e = tb2Var;
        this.f = tb2Var.track(0, 1);
        tb2Var.endTracks();
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public int d(mb2 mb2Var, y06 y06Var) {
        int i = this.g;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i == 5) {
                                return k(mb2Var, y06Var);
                            }
                            throw new IllegalStateException();
                        }
                        f(mb2Var);
                        return 0;
                    }
                    m(mb2Var);
                    return 0;
                }
                n(mb2Var);
                return 0;
            }
            h(mb2Var);
            return 0;
        }
        l(mb2Var);
        return 0;
    }

    public final long e(em5 em5Var, boolean z) {
        boolean z2;
        ju.e(this.i);
        int c = em5Var.c();
        while (c <= em5Var.d() - 16) {
            em5Var.M(c);
            if (wm2.d(em5Var, this.i, this.k, this.d)) {
                em5Var.M(c);
                return this.d.a;
            }
            c++;
        }
        if (z) {
            while (c <= em5Var.d() - this.j) {
                em5Var.M(c);
                boolean z3 = false;
                try {
                    z2 = wm2.d(em5Var, this.i, this.k, this.d);
                } catch (IndexOutOfBoundsException unused) {
                    z2 = false;
                }
                if (em5Var.c() <= em5Var.d()) {
                    z3 = z2;
                }
                if (z3) {
                    em5Var.M(c);
                    return this.d.a;
                }
                c++;
            }
            em5Var.M(em5Var.d());
            return -1L;
        }
        em5Var.M(c);
        return -1L;
    }

    public final void f(mb2 mb2Var) {
        this.k = xm2.b(mb2Var);
        ((tb2) ni8.j(this.e)).h(g(mb2Var.getPosition(), mb2Var.getLength()));
        this.g = 5;
    }

    public final h17 g(long j, long j2) {
        ju.e(this.i);
        an2 an2Var = this.i;
        if (an2Var.k != null) {
            return new zm2(an2Var, j);
        }
        if (j2 != -1 && an2Var.j > 0) {
            um2 um2Var = new um2(an2Var, this.k, j, j2);
            this.l = um2Var;
            return um2Var.b();
        }
        return new h17.b(an2Var.h());
    }

    public final void h(mb2 mb2Var) {
        byte[] bArr = this.a;
        mb2Var.peekFully(bArr, 0, bArr.length);
        mb2Var.resetPeekPosition();
        this.g = 2;
    }

    public final void j() {
        ((x68) ni8.j(this.f)).a((this.n * 1000000) / ((an2) ni8.j(this.i)).e, 1, this.m, 0, null);
    }

    public final int k(mb2 mb2Var, y06 y06Var) {
        boolean z;
        ju.e(this.f);
        ju.e(this.i);
        um2 um2Var = this.l;
        if (um2Var != null && um2Var.d()) {
            return this.l.c(mb2Var, y06Var);
        }
        if (this.n == -1) {
            this.n = wm2.i(mb2Var, this.i);
            return 0;
        }
        int d = this.b.d();
        if (d < 32768) {
            int read = mb2Var.read(this.b.a, d, 32768 - d);
            if (read == -1) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                this.b.L(d + read);
            } else if (this.b.a() == 0) {
                j();
                return -1;
            }
        } else {
            z = false;
        }
        int c = this.b.c();
        int i = this.m;
        int i2 = this.j;
        if (i < i2) {
            em5 em5Var = this.b;
            em5Var.N(Math.min(i2 - i, em5Var.a()));
        }
        long e = e(this.b, z);
        int c2 = this.b.c() - c;
        this.b.M(c);
        this.f.d(this.b, c2);
        this.m += c2;
        if (e != -1) {
            j();
            this.m = 0;
            this.n = e;
        }
        if (this.b.a() < 16) {
            em5 em5Var2 = this.b;
            byte[] bArr = em5Var2.a;
            int c3 = em5Var2.c();
            em5 em5Var3 = this.b;
            System.arraycopy(bArr, c3, em5Var3.a, 0, em5Var3.a());
            em5 em5Var4 = this.b;
            em5Var4.I(em5Var4.a());
        }
        return 0;
    }

    public final void l(mb2 mb2Var) {
        this.h = xm2.d(mb2Var, !this.c);
        this.g = 1;
    }

    public final void m(mb2 mb2Var) {
        xm2.a aVar = new xm2.a(this.i);
        boolean z = false;
        while (!z) {
            z = xm2.e(mb2Var, aVar);
            this.i = (an2) ni8.j(aVar.a);
        }
        ju.e(this.i);
        this.j = Math.max(this.i.c, 6);
        ((x68) ni8.j(this.f)).c(this.i.i(this.a, this.h));
        this.g = 4;
    }

    public final void n(mb2 mb2Var) {
        xm2.j(mb2Var);
        this.g = 3;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void release() {
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void seek(long j, long j2) {
        long j3 = 0;
        if (j == 0) {
            this.g = 0;
        } else {
            um2 um2Var = this.l;
            if (um2Var != null) {
                um2Var.h(j2);
            }
        }
        if (j2 != 0) {
            j3 = -1;
        }
        this.n = j3;
        this.m = 0;
        this.b.H();
    }

    public FlacExtractor(int i) {
        this.a = new byte[42];
        this.b = new em5(new byte[32768], 0);
        this.c = (i & 1) != 0;
        this.d = new wm2.a();
        this.g = 0;
    }
}
