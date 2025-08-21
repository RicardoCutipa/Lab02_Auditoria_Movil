package com.google.android.exoplayer2;

import android.util.Pair;
import com.google.android.exoplayer2.k;
import com.google.android.exoplayer2.source.g;
import o.ju;
import o.pn4;
import o.qn4;
/* loaded from: classes2.dex */
public final class g {
    public long c;
    public int e;
    public boolean f;
    public pn4 g;
    public pn4 h;
    public pn4 i;
    public int j;
    public Object k;
    public long l;
    public final k.b a = new k.b();
    public final k.c b = new k.c();
    public k d = k.a;

    public final boolean A() {
        pn4 pn4Var = this.g;
        if (pn4Var == null) {
            return true;
        }
        int b = this.d.b(pn4Var.b);
        while (true) {
            b = this.d.d(b, this.a, this.b, this.e, this.f);
            while (pn4Var.j() != null && !pn4Var.f.f) {
                pn4Var = pn4Var.j();
            }
            pn4 j = pn4Var.j();
            if (b == -1 || j == null || this.d.b(j.b) != b) {
                break;
            }
            pn4Var = j;
        }
        boolean u = u(pn4Var);
        pn4Var.f = p(pn4Var.f);
        return !u;
    }

    public boolean B(long j, long j2) {
        qn4 qn4Var;
        long z;
        boolean z2;
        pn4 pn4Var = null;
        for (pn4 pn4Var2 = this.g; pn4Var2 != null; pn4Var2 = pn4Var2.j()) {
            qn4 qn4Var2 = pn4Var2.f;
            if (pn4Var == null) {
                qn4Var = p(qn4Var2);
            } else {
                qn4 h = h(pn4Var, j);
                if (h == null) {
                    return !u(pn4Var);
                }
                if (!d(qn4Var2, h)) {
                    return !u(pn4Var);
                }
                qn4Var = h;
            }
            pn4Var2.f = qn4Var.a(qn4Var2.c);
            if (!c(qn4Var2.e, qn4Var.e)) {
                long j3 = qn4Var.e;
                if (j3 == com.mbridge.msdk.playercommon.exoplayer2.C.TIME_UNSET) {
                    z = Long.MAX_VALUE;
                } else {
                    z = pn4Var2.z(j3);
                }
                if (pn4Var2 == this.h && (j2 == Long.MIN_VALUE || j2 >= z)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!u(pn4Var2) && !z2) {
                    return true;
                }
                return false;
            }
            pn4Var = pn4Var2;
        }
        return true;
    }

    public boolean C(int i) {
        this.e = i;
        return A();
    }

    public boolean D(boolean z) {
        this.f = z;
        return A();
    }

    public pn4 a() {
        pn4 pn4Var = this.g;
        if (pn4Var == null) {
            return null;
        }
        if (pn4Var == this.h) {
            this.h = pn4Var.j();
        }
        this.g.t();
        int i = this.j - 1;
        this.j = i;
        if (i == 0) {
            this.i = null;
            pn4 pn4Var2 = this.g;
            this.k = pn4Var2.b;
            this.l = pn4Var2.f.a.d;
        }
        pn4 j = this.g.j();
        this.g = j;
        return j;
    }

    public pn4 b() {
        boolean z;
        pn4 pn4Var = this.h;
        if (pn4Var != null && pn4Var.j() != null) {
            z = true;
        } else {
            z = false;
        }
        ju.g(z);
        pn4 j = this.h.j();
        this.h = j;
        return j;
    }

    public final boolean c(long j, long j2) {
        return j == com.mbridge.msdk.playercommon.exoplayer2.C.TIME_UNSET || j == j2;
    }

    public final boolean d(qn4 qn4Var, qn4 qn4Var2) {
        if (qn4Var.b == qn4Var2.b && qn4Var.a.equals(qn4Var2.a)) {
            return true;
        }
        return false;
    }

    public void e(boolean z) {
        Object obj;
        pn4 pn4Var = this.g;
        if (pn4Var != null) {
            if (z) {
                obj = pn4Var.b;
            } else {
                obj = null;
            }
            this.k = obj;
            this.l = pn4Var.f.a.d;
            u(pn4Var);
            pn4Var.t();
        } else if (!z) {
            this.k = null;
        }
        this.g = null;
        this.i = null;
        this.h = null;
        this.j = 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0018, code lost:
        if (r1 != com.mbridge.msdk.playercommon.exoplayer2.C.TIME_UNSET) goto L7;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public o.pn4 f(com.google.android.exoplayer2.RendererCapabilities[] r12, o.b78 r13, o.dg r14, com.google.android.exoplayer2.source.g r15, o.qn4 r16, o.c78 r17) {
        /*
            r11 = this;
            r0 = r11
            r8 = r16
            o.pn4 r1 = r0.i
            if (r1 != 0) goto L1f
            com.google.android.exoplayer2.source.g$a r1 = r8.a
            boolean r1 = r1.b()
            if (r1 == 0) goto L1c
            long r1 = r8.c
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 == 0) goto L1c
        L1a:
            r3 = r1
            goto L2e
        L1c:
            r1 = 0
            goto L1a
        L1f:
            long r1 = r1.l()
            o.pn4 r3 = r0.i
            o.qn4 r3 = r3.f
            long r3 = r3.e
            long r1 = r1 + r3
            long r3 = r8.b
            long r1 = r1 - r3
            goto L1a
        L2e:
            o.pn4 r10 = new o.pn4
            r1 = r10
            r2 = r12
            r5 = r13
            r6 = r14
            r7 = r15
            r8 = r16
            r9 = r17
            r1.<init>(r2, r3, r5, r6, r7, r8, r9)
            o.pn4 r1 = r0.i
            if (r1 == 0) goto L44
            r1.w(r10)
            goto L48
        L44:
            r0.g = r10
            r0.h = r10
        L48:
            r1 = 0
            r0.k = r1
            r0.i = r10
            int r1 = r0.j
            int r1 = r1 + 1
            r0.j = r1
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.g.f(com.google.android.exoplayer2.RendererCapabilities[], o.b78, o.dg, com.google.android.exoplayer2.source.g, o.qn4, o.c78):o.pn4");
    }

    public final qn4 g(h hVar) {
        return j(hVar.b, hVar.d, hVar.c);
    }

    public final qn4 h(pn4 pn4Var, long j) {
        long j2;
        Object obj;
        long j3;
        long j4;
        long j5;
        qn4 qn4Var = pn4Var.f;
        long l = (pn4Var.l() + qn4Var.e) - j;
        long j6 = 0;
        if (qn4Var.f) {
            int d = this.d.d(this.d.b(qn4Var.a.a), this.a, this.b, this.e, this.f);
            if (d == -1) {
                return null;
            }
            int i = this.d.g(d, this.a, true).c;
            Object obj2 = this.a.b;
            long j7 = qn4Var.a.d;
            if (this.d.n(i, this.b).i == d) {
                Pair k = this.d.k(this.b, this.a, i, com.mbridge.msdk.playercommon.exoplayer2.C.TIME_UNSET, Math.max(0L, l));
                if (k == null) {
                    return null;
                }
                Object obj3 = k.first;
                long longValue = ((Long) k.second).longValue();
                pn4 j8 = pn4Var.j();
                if (j8 != null && j8.b.equals(obj3)) {
                    j5 = j8.f.a.d;
                } else {
                    j5 = this.c;
                    this.c = 1 + j5;
                }
                j4 = longValue;
                j6 = com.mbridge.msdk.playercommon.exoplayer2.C.TIME_UNSET;
                j3 = j5;
                obj = obj3;
            } else {
                obj = obj2;
                j3 = j7;
                j4 = 0;
            }
            return j(w(obj, j4, j3), j6, j4);
        }
        g.a aVar = qn4Var.a;
        this.d.h(aVar.a, this.a);
        if (aVar.b()) {
            int i2 = aVar.b;
            int a = this.a.a(i2);
            if (a == -1) {
                return null;
            }
            int k2 = this.a.k(i2, aVar.c);
            if (k2 < a) {
                if (!this.a.o(i2, k2)) {
                    return null;
                }
                return k(aVar.a, i2, k2, qn4Var.c, aVar.d);
            }
            long j9 = qn4Var.c;
            if (j9 == com.mbridge.msdk.playercommon.exoplayer2.C.TIME_UNSET) {
                k kVar = this.d;
                k.c cVar = this.b;
                k.b bVar = this.a;
                Pair k3 = kVar.k(cVar, bVar, bVar.c, com.mbridge.msdk.playercommon.exoplayer2.C.TIME_UNSET, Math.max(0L, l));
                if (k3 == null) {
                    return null;
                }
                j2 = ((Long) k3.second).longValue();
            } else {
                j2 = j9;
            }
            return l(aVar.a, j2, aVar.d);
        }
        int e = this.a.e(qn4Var.d);
        if (e == -1) {
            return l(aVar.a, qn4Var.e, aVar.d);
        }
        int j10 = this.a.j(e);
        if (!this.a.o(e, j10)) {
            return null;
        }
        return k(aVar.a, e, j10, qn4Var.e, aVar.d);
    }

    public pn4 i() {
        return this.i;
    }

    public final qn4 j(g.a aVar, long j, long j2) {
        this.d.h(aVar.a, this.a);
        if (aVar.b()) {
            if (!this.a.o(aVar.b, aVar.c)) {
                return null;
            }
            return k(aVar.a, aVar.b, aVar.c, j, aVar.d);
        }
        return l(aVar.a, j2, aVar.d);
    }

    public final qn4 k(Object obj, int i, int i2, long j, long j2) {
        long j3;
        g.a aVar = new g.a(obj, i, i2, j2);
        long b = this.d.h(aVar.a, this.a).b(aVar.b, aVar.c);
        if (i2 == this.a.j(i)) {
            j3 = this.a.g();
        } else {
            j3 = 0;
        }
        return new qn4(aVar, j3, j, com.mbridge.msdk.playercommon.exoplayer2.C.TIME_UNSET, b, false, false);
    }

    public final qn4 l(Object obj, long j, long j2) {
        long j3;
        long j4;
        int d = this.a.d(j);
        g.a aVar = new g.a(obj, j2, d);
        boolean q = q(aVar);
        boolean r = r(aVar, q);
        if (d != -1) {
            j3 = this.a.f(d);
        } else {
            j3 = -9223372036854775807L;
        }
        if (j3 != com.mbridge.msdk.playercommon.exoplayer2.C.TIME_UNSET && j3 != Long.MIN_VALUE) {
            j4 = j3;
        } else {
            j4 = this.a.d;
        }
        return new qn4(aVar, j, com.mbridge.msdk.playercommon.exoplayer2.C.TIME_UNSET, j3, j4, q, r);
    }

    public qn4 m(long j, h hVar) {
        pn4 pn4Var = this.i;
        if (pn4Var == null) {
            return g(hVar);
        }
        return h(pn4Var, j);
    }

    public pn4 n() {
        return this.g;
    }

    public pn4 o() {
        return this.h;
    }

    public qn4 p(qn4 qn4Var) {
        long j;
        g.a aVar = qn4Var.a;
        boolean q = q(aVar);
        boolean r = r(aVar, q);
        this.d.h(qn4Var.a.a, this.a);
        if (aVar.b()) {
            j = this.a.b(aVar.b, aVar.c);
        } else {
            j = qn4Var.d;
            if (j == com.mbridge.msdk.playercommon.exoplayer2.C.TIME_UNSET || j == Long.MIN_VALUE) {
                j = this.a.i();
            }
        }
        return new qn4(aVar, qn4Var.b, qn4Var.c, qn4Var.d, j, q, r);
    }

    public final boolean q(g.a aVar) {
        if (!aVar.b() && aVar.e == -1) {
            return true;
        }
        return false;
    }

    public final boolean r(g.a aVar, boolean z) {
        int b = this.d.b(aVar.a);
        if (!this.d.n(this.d.f(b, this.a).c, this.b).g && this.d.r(b, this.a, this.b, this.e, this.f) && z) {
            return true;
        }
        return false;
    }

    public boolean s(com.google.android.exoplayer2.source.f fVar) {
        pn4 pn4Var = this.i;
        if (pn4Var != null && pn4Var.a == fVar) {
            return true;
        }
        return false;
    }

    public void t(long j) {
        pn4 pn4Var = this.i;
        if (pn4Var != null) {
            pn4Var.s(j);
        }
    }

    public boolean u(pn4 pn4Var) {
        boolean z;
        boolean z2 = false;
        if (pn4Var != null) {
            z = true;
        } else {
            z = false;
        }
        ju.g(z);
        this.i = pn4Var;
        while (pn4Var.j() != null) {
            pn4Var = pn4Var.j();
            if (pn4Var == this.h) {
                this.h = this.g;
                z2 = true;
            }
            pn4Var.t();
            this.j--;
        }
        this.i.w(null);
        return z2;
    }

    public g.a v(Object obj, long j) {
        return w(obj, j, x(obj));
    }

    public final g.a w(Object obj, long j, long j2) {
        this.d.h(obj, this.a);
        int e = this.a.e(j);
        if (e == -1) {
            return new g.a(obj, j2, this.a.d(j));
        }
        return new g.a(obj, e, this.a.j(e), j2);
    }

    public final long x(Object obj) {
        int b;
        int i = this.d.h(obj, this.a).c;
        Object obj2 = this.k;
        if (obj2 != null && (b = this.d.b(obj2)) != -1 && this.d.f(b, this.a).c == i) {
            return this.l;
        }
        for (pn4 pn4Var = this.g; pn4Var != null; pn4Var = pn4Var.j()) {
            if (pn4Var.b.equals(obj)) {
                return pn4Var.f.a.d;
            }
        }
        for (pn4 pn4Var2 = this.g; pn4Var2 != null; pn4Var2 = pn4Var2.j()) {
            int b2 = this.d.b(pn4Var2.b);
            if (b2 != -1 && this.d.f(b2, this.a).c == i) {
                return pn4Var2.f.a.d;
            }
        }
        long j = this.c;
        this.c = 1 + j;
        if (this.g == null) {
            this.k = obj;
            this.l = j;
        }
        return j;
    }

    public void y(k kVar) {
        this.d = kVar;
    }

    public boolean z() {
        pn4 pn4Var = this.i;
        if (pn4Var != null && (pn4Var.f.g || !pn4Var.q() || this.i.f.e == com.mbridge.msdk.playercommon.exoplayer2.C.TIME_UNSET || this.j >= 100)) {
            return false;
        }
        return true;
    }
}
