package o;

import androidx.recyclerview.widget.k;
import com.google.android.exoplayer2.extractor.Extractor;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import o.h17;
/* loaded from: classes2.dex */
public final class to2 implements Extractor {
    public static final ac2 q = new ac2() { // from class: o.so2
        @Override // o.ac2
        public final Extractor[] createExtractors() {
            Extractor[] g;
            g = to2.g();
            return g;
        }
    };
    public tb2 f;
    public boolean h;
    public long i;
    public int j;
    public int k;
    public int l;
    public long m;
    public boolean n;

    /* renamed from: o  reason: collision with root package name */
    public com.google.android.exoplayer2.extractor.flv.a f658o;
    public com.google.android.exoplayer2.extractor.flv.b p;
    public final em5 a = new em5(4);
    public final em5 b = new em5(9);
    public final em5 c = new em5(11);
    public final em5 d = new em5();
    public final aw6 e = new aw6();
    public int g = 1;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Extractor[] g() {
        return new Extractor[]{new to2()};
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public boolean a(mb2 mb2Var) {
        mb2Var.peekFully(this.a.a, 0, 3);
        this.a.M(0);
        if (this.a.C() != 4607062) {
            return false;
        }
        mb2Var.peekFully(this.a.a, 0, 2);
        this.a.M(0);
        if ((this.a.F() & k.e.DEFAULT_SWIPE_ANIMATION_DURATION) != 0) {
            return false;
        }
        mb2Var.peekFully(this.a.a, 0, 4);
        this.a.M(0);
        int k = this.a.k();
        mb2Var.resetPeekPosition();
        mb2Var.advancePeekPosition(k);
        mb2Var.peekFully(this.a.a, 0, 4);
        this.a.M(0);
        if (this.a.k() != 0) {
            return false;
        }
        return true;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void b(tb2 tb2Var) {
        this.f = tb2Var;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public int d(mb2 mb2Var, y06 y06Var) {
        while (true) {
            int i = this.g;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            if (j(mb2Var)) {
                                return 0;
                            }
                        } else {
                            throw new IllegalStateException();
                        }
                    } else if (!k(mb2Var)) {
                        return -1;
                    }
                } else {
                    l(mb2Var);
                }
            } else if (!i(mb2Var)) {
                return -1;
            }
        }
    }

    public final void e() {
        if (!this.n) {
            this.f.h(new h17.b(C.TIME_UNSET));
            this.n = true;
        }
    }

    public final long f() {
        if (this.h) {
            return this.i + this.m;
        }
        if (this.e.d() == C.TIME_UNSET) {
            return 0L;
        }
        return this.m;
    }

    public final em5 h(mb2 mb2Var) {
        if (this.l > this.d.b()) {
            em5 em5Var = this.d;
            em5Var.K(new byte[Math.max(em5Var.b() * 2, this.l)], 0);
        } else {
            this.d.M(0);
        }
        this.d.L(this.l);
        mb2Var.readFully(this.d.a, 0, this.l);
        return this.d;
    }

    public final boolean i(mb2 mb2Var) {
        boolean z;
        boolean z2 = false;
        if (!mb2Var.readFully(this.b.a, 0, 9, true)) {
            return false;
        }
        this.b.M(0);
        this.b.N(4);
        int z3 = this.b.z();
        if ((z3 & 4) != 0) {
            z = true;
        } else {
            z = false;
        }
        if ((z3 & 1) != 0) {
            z2 = true;
        }
        if (z && this.f658o == null) {
            this.f658o = new com.google.android.exoplayer2.extractor.flv.a(this.f.track(8, 1));
        }
        if (z2 && this.p == null) {
            this.p = new com.google.android.exoplayer2.extractor.flv.b(this.f.track(9, 2));
        }
        this.f.endTracks();
        this.j = this.b.k() - 5;
        this.g = 2;
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean j(o.mb2 r8) {
        /*
            r7 = this;
            long r0 = r7.f()
            int r2 = r7.k
            r3 = 8
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r6 = 1
            if (r2 != r3) goto L23
            com.google.android.exoplayer2.extractor.flv.a r3 = r7.f658o
            if (r3 == 0) goto L23
            r7.e()
            com.google.android.exoplayer2.extractor.flv.a r2 = r7.f658o
            o.em5 r8 = r7.h(r8)
            boolean r8 = r2.a(r8, r0)
        L21:
            r0 = 1
            goto L69
        L23:
            r3 = 9
            if (r2 != r3) goto L39
            com.google.android.exoplayer2.extractor.flv.b r3 = r7.p
            if (r3 == 0) goto L39
            r7.e()
            com.google.android.exoplayer2.extractor.flv.b r2 = r7.p
            o.em5 r8 = r7.h(r8)
            boolean r8 = r2.a(r8, r0)
            goto L21
        L39:
            r3 = 18
            if (r2 != r3) goto L62
            boolean r2 = r7.n
            if (r2 != 0) goto L62
            o.aw6 r2 = r7.e
            o.em5 r8 = r7.h(r8)
            boolean r8 = r2.a(r8, r0)
            o.aw6 r0 = r7.e
            long r0 = r0.d()
            int r2 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r2 == 0) goto L21
            o.tb2 r2 = r7.f
            o.h17$b r3 = new o.h17$b
            r3.<init>(r0)
            r2.h(r3)
            r7.n = r6
            goto L21
        L62:
            int r0 = r7.l
            r8.skipFully(r0)
            r8 = 0
            r0 = 0
        L69:
            boolean r1 = r7.h
            if (r1 != 0) goto L83
            if (r8 == 0) goto L83
            r7.h = r6
            o.aw6 r8 = r7.e
            long r1 = r8.d()
            int r8 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r8 != 0) goto L7f
            long r1 = r7.m
            long r1 = -r1
            goto L81
        L7f:
            r1 = 0
        L81:
            r7.i = r1
        L83:
            r8 = 4
            r7.j = r8
            r8 = 2
            r7.g = r8
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: o.to2.j(o.mb2):boolean");
    }

    public final boolean k(mb2 mb2Var) {
        if (!mb2Var.readFully(this.c.a, 0, 11, true)) {
            return false;
        }
        this.c.M(0);
        this.k = this.c.z();
        this.l = this.c.C();
        this.m = this.c.C();
        this.m = ((this.c.z() << 24) | this.m) * 1000;
        this.c.N(3);
        this.g = 4;
        return true;
    }

    public final void l(mb2 mb2Var) {
        mb2Var.skipFully(this.j);
        this.j = 0;
        this.g = 3;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void seek(long j, long j2) {
        this.g = 1;
        this.h = false;
        this.j = 0;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void release() {
    }
}
