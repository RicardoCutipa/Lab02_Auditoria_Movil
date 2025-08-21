package com.google.ads.interactivemedia.v3.internal;

import com.mbridge.msdk.playercommon.exoplayer2.C;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class bx {
    public final ll a;
    public final Object b;
    public final mt[] c;
    public boolean d;
    public boolean e;
    public by f;
    private final boolean[] g;
    private final cj[] h;
    private final rz i;
    private final ln j;
    private bx k;
    private mz l;
    private sb m;
    private long n;

    public bx(cj[] cjVarArr, long j, rz rzVar, sf sfVar, ln lnVar, by byVar) {
        this.h = cjVarArr;
        this.n = j - byVar.b;
        this.i = rzVar;
        this.j = lnVar;
        lo loVar = byVar.a;
        this.b = loVar.a;
        this.f = byVar;
        this.c = new mt[cjVarArr.length];
        this.g = new boolean[cjVarArr.length];
        long j2 = byVar.d;
        ll a = lnVar.a(loVar, sfVar);
        if (j2 != C.TIME_UNSET && j2 != Long.MIN_VALUE) {
            a = new le(a, true, 0L, j2);
        }
        this.a = a;
    }

    private final void i() {
        sb sbVar = this.m;
        if (k() && sbVar != null) {
            for (int i = 0; i < sbVar.a; i++) {
                boolean a = sbVar.a(i);
                rt a2 = sbVar.c.a(i);
                if (a && a2 != null) {
                    a2.d();
                }
            }
        }
    }

    private final void j() {
        sb sbVar = this.m;
        if (k() && sbVar != null) {
            for (int i = 0; i < sbVar.a; i++) {
                boolean a = sbVar.a(i);
                rt a2 = sbVar.c.a(i);
                if (a && a2 != null) {
                    a2.e();
                }
            }
        }
    }

    private final boolean k() {
        if (this.k == null) {
            return true;
        }
        return false;
    }

    public final long a(long j) {
        return j + this.n;
    }

    public final long b(long j) {
        return j - this.n;
    }

    public final boolean c() {
        if (this.d) {
            return !this.e || this.a.d() == Long.MIN_VALUE;
        }
        return false;
    }

    public final long d() {
        if (!this.d) {
            return this.f.b;
        }
        long d = this.e ? this.a.d() : Long.MIN_VALUE;
        return d == Long.MIN_VALUE ? this.f.e : d;
    }

    public final void e() {
        j();
        this.m = null;
        long j = this.f.d;
        ln lnVar = this.j;
        ll llVar = this.a;
        try {
            if (j != C.TIME_UNSET && j != Long.MIN_VALUE) {
                lnVar.a(((le) llVar).a);
            } else {
                lnVar.a(llVar);
            }
        } catch (RuntimeException e) {
            uk.b("MediaPeriodHolder", "Period release failed.", e);
        }
    }

    public final bx f() {
        return this.k;
    }

    public final mz g() {
        return (mz) qi.a(this.l);
    }

    public final sb h() {
        return (sb) qi.a(this.m);
    }

    public final long a() {
        return this.n;
    }

    public final long b() {
        return this.f.b + this.n;
    }

    public final void a(float f, cq cqVar) throws aw {
        this.d = true;
        this.l = this.a.b();
        long a = a((sb) qi.a(b(f, cqVar)), this.f.b, false);
        long j = this.n;
        by byVar = this.f;
        long j2 = byVar.b;
        this.n = j + (j2 - a);
        if (a != j2) {
            byVar = new by(byVar.a, a, byVar.c, byVar.d, byVar.e, byVar.f, byVar.g);
        }
        this.f = byVar;
    }

    public final sb b(float f, cq cqVar) throws aw {
        rt[] a;
        sb a2 = this.i.a(this.h, g());
        sb sbVar = this.m;
        if (sbVar != null && sbVar.c.a == a2.c.a) {
            for (int i = 0; i < a2.c.a; i++) {
                if (a2.a(sbVar, i)) {
                }
            }
            return null;
        }
        for (rt rtVar : a2.c.a()) {
            if (rtVar != null) {
                rtVar.a(f);
            }
        }
        return a2;
    }

    public final void c(long j) {
        qi.c(k());
        if (this.d) {
            this.a.a(b(j));
        }
    }

    public final void d(long j) {
        qi.c(k());
        this.a.c(b(j));
    }

    public final long a(sb sbVar, long j, boolean z) {
        return a(sbVar, j, false, new boolean[this.h.length]);
    }

    public final long a(sb sbVar, long j, boolean z, boolean[] zArr) {
        int i = 0;
        while (true) {
            boolean z2 = true;
            if (i >= sbVar.a) {
                break;
            }
            boolean[] zArr2 = this.g;
            if (z || !sbVar.a(this.m, i)) {
                z2 = false;
            }
            zArr2[i] = z2;
            i++;
        }
        mt[] mtVarArr = this.c;
        int i2 = 0;
        while (true) {
            cj[] cjVarArr = this.h;
            if (i2 >= cjVarArr.length) {
                break;
            }
            if (cjVarArr[i2].a() == 6) {
                mtVarArr[i2] = null;
            }
            i2++;
        }
        j();
        this.m = sbVar;
        i();
        rw rwVar = sbVar.c;
        long a = this.a.a(rwVar.a(), this.g, this.c, zArr, j);
        mt[] mtVarArr2 = this.c;
        sb sbVar2 = (sb) qi.a(this.m);
        int i3 = 0;
        while (true) {
            cj[] cjVarArr2 = this.h;
            if (i3 >= cjVarArr2.length) {
                break;
            }
            if (cjVarArr2[i3].a() == 6 && sbVar2.a(i3)) {
                mtVarArr2[i3] = new li();
            }
            i3++;
        }
        this.e = false;
        int i4 = 0;
        while (true) {
            mt[] mtVarArr3 = this.c;
            if (i4 >= mtVarArr3.length) {
                return a;
            }
            if (mtVarArr3[i4] != null) {
                qi.c(sbVar.a(i4));
                if (this.h[i4].a() != 6) {
                    this.e = true;
                }
            } else {
                qi.c(rwVar.a(i4) == null);
            }
            i4++;
        }
    }

    public final void a(bx bxVar) {
        if (bxVar == this.k) {
            return;
        }
        j();
        this.k = bxVar;
        i();
    }
}
