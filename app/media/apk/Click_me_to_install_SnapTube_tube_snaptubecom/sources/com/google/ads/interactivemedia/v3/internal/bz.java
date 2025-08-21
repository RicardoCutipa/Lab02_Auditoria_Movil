package com.google.ads.interactivemedia.v3.internal;

import android.util.Pair;
import com.mbridge.msdk.playercommon.exoplayer2.C;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class bz {
    private long c;
    private int e;
    private boolean f;
    private bx g;
    private bx h;
    private bx i;
    private int j;
    private Object k;
    private long l;
    private final cs a = new cs();
    private final ct b = new ct();
    private cq d = cq.a;

    private final boolean i() {
        bx e = e();
        if (e == null) {
            return true;
        }
        int a = this.d.a(e.b);
        while (true) {
            a = this.d.a(a, this.a, this.b, this.e, this.f);
            while (e.f() != null && !e.f.f) {
                e = e.f();
            }
            bx f = e.f();
            if (a == -1 || f == null || this.d.a(f.b) != a) {
                break;
            }
            e = f;
        }
        boolean a2 = a(e);
        e.f = a(e.f);
        if (!a2 || !f()) {
            return true;
        }
        return false;
    }

    public final void a(cq cqVar) {
        this.d = cqVar;
    }

    public final bx b() {
        return this.i;
    }

    public final bx c() {
        return this.g;
    }

    public final bx d() {
        return this.h;
    }

    public final bx e() {
        if (f()) {
            return this.g;
        }
        return this.i;
    }

    public final boolean f() {
        if (this.g != null) {
            return true;
        }
        return false;
    }

    public final bx g() {
        boolean z;
        bx bxVar = this.h;
        if (bxVar != null && bxVar.f() != null) {
            z = true;
        } else {
            z = false;
        }
        qi.c(z);
        bx f = this.h.f();
        this.h = f;
        return f;
    }

    public final bx h() {
        bx bxVar = this.g;
        if (bxVar != null) {
            if (bxVar == this.h) {
                this.h = bxVar.f();
            }
            this.g.e();
            int i = this.j - 1;
            this.j = i;
            if (i == 0) {
                this.i = null;
                bx bxVar2 = this.g;
                this.k = bxVar2.b;
                this.l = bxVar2.f.a.d;
            }
            this.g = this.g.f();
        } else {
            bx bxVar3 = this.i;
            this.g = bxVar3;
            this.h = bxVar3;
        }
        return this.g;
    }

    public final boolean a(int i) {
        this.e = i;
        return i();
    }

    public final void b(boolean z) {
        bx e = e();
        if (e != null) {
            this.k = z ? e.b : null;
            this.l = e.f.a.d;
            e.e();
            a(e);
        } else if (!z) {
            this.k = null;
        }
        this.g = null;
        this.i = null;
        this.h = null;
        this.j = 0;
    }

    public final boolean a(boolean z) {
        this.f = z;
        return i();
    }

    public final boolean a(ll llVar) {
        bx bxVar = this.i;
        return bxVar != null && bxVar.a == llVar;
    }

    public final void a(long j) {
        bx bxVar = this.i;
        if (bxVar != null) {
            bxVar.c(j);
        }
    }

    public final boolean a() {
        bx bxVar = this.i;
        if (bxVar != null) {
            return !bxVar.f.g && bxVar.c() && this.i.f.e != C.TIME_UNSET && this.j < 100;
        }
        return true;
    }

    public final by a(long j, cb cbVar) {
        bx bxVar = this.i;
        if (bxVar == null) {
            return a(cbVar.c, cbVar.e, cbVar.d);
        }
        return a(bxVar, j);
    }

    private final by b(Object obj, long j, long j2) {
        int b = this.a.b(j);
        lo loVar = new lo(obj, j2, b);
        boolean a = a(loVar);
        boolean a2 = a(loVar, a);
        long a3 = b != -1 ? this.a.a(b) : -9223372036854775807L;
        return new by(loVar, j, C.TIME_UNSET, a3, (a3 == C.TIME_UNSET || a3 == Long.MIN_VALUE) ? this.a.c : a3, a, a2);
    }

    public final ll a(cj[] cjVarArr, rz rzVar, sf sfVar, ln lnVar, by byVar) {
        long a;
        bx bxVar = this.i;
        if (bxVar == null) {
            a = byVar.b;
        } else {
            a = bxVar.a() + this.i.f.e;
        }
        bx bxVar2 = new bx(cjVarArr, a, rzVar, sfVar, lnVar, byVar);
        if (this.i != null) {
            qi.c(f());
            this.i.a(bxVar2);
        }
        this.k = null;
        this.i = bxVar2;
        this.j++;
        return bxVar2.a;
    }

    public final boolean a(bx bxVar) {
        boolean z = false;
        qi.c(bxVar != null);
        this.i = bxVar;
        while (bxVar.f() != null) {
            bxVar = bxVar.f();
            if (bxVar == this.h) {
                this.h = this.g;
                z = true;
            }
            bxVar.e();
            this.j--;
        }
        this.i.a((bx) null);
        return z;
    }

    public final boolean a(long j, long j2) {
        by byVar;
        bx e = e();
        bx bxVar = null;
        while (e != null) {
            by byVar2 = e.f;
            if (bxVar == null) {
                byVar = a(byVar2);
            } else {
                by a = a(bxVar, j);
                if (a == null) {
                    return !a(bxVar);
                } else if (byVar2.b != a.b || !byVar2.a.equals(a.a)) {
                    return !a(bxVar);
                } else {
                    byVar = a;
                }
            }
            long j3 = byVar2.c;
            e.f = j3 == byVar.c ? byVar : new by(byVar.a, byVar.b, j3, byVar.d, byVar.e, byVar.f, byVar.g);
            long j4 = byVar2.e;
            long j5 = byVar.e;
            if (j4 != C.TIME_UNSET && j4 != j5) {
                return (a(e) || (e == this.h && ((j2 > Long.MIN_VALUE ? 1 : (j2 == Long.MIN_VALUE ? 0 : -1)) == 0 || (j2 > ((j5 > C.TIME_UNSET ? 1 : (j5 == C.TIME_UNSET ? 0 : -1)) == 0 ? Long.MAX_VALUE : e.a(j5)) ? 1 : (j2 == ((j5 > C.TIME_UNSET ? 1 : (j5 == C.TIME_UNSET ? 0 : -1)) == 0 ? Long.MAX_VALUE : e.a(j5)) ? 0 : -1)) >= 0))) ? false : true;
            }
            bxVar = e;
            e = e.f();
        }
        return true;
    }

    public final by a(by byVar) {
        long j;
        lo loVar = byVar.a;
        boolean a = a(loVar);
        boolean a2 = a(loVar, a);
        this.d.a(byVar.a.a, this.a);
        if (loVar.a()) {
            j = this.a.c(loVar.b, loVar.c);
        } else {
            j = byVar.d;
            if (j == C.TIME_UNSET || j == Long.MIN_VALUE) {
                j = this.a.c;
            }
        }
        return new by(loVar, byVar.b, byVar.c, byVar.d, j, a, a2);
    }

    public final lo a(Object obj, long j) {
        long j2;
        int a;
        int i = this.d.a(obj, this.a).b;
        Object obj2 = this.k;
        if (obj2 != null && (a = this.d.a(obj2)) != -1 && this.d.a(a, this.a, false).b == i) {
            j2 = this.l;
        } else {
            bx e = e();
            while (true) {
                if (e != null) {
                    if (e.b.equals(obj)) {
                        j2 = e.f.a.d;
                        break;
                    }
                    e = e.f();
                } else {
                    bx e2 = e();
                    while (true) {
                        if (e2 != null) {
                            int a2 = this.d.a(e2.b);
                            if (a2 != -1 && this.d.a(a2, this.a, false).b == i) {
                                j2 = e2.f.a.d;
                                break;
                            }
                            e2 = e2.f();
                        } else {
                            j2 = this.c;
                            this.c = 1 + j2;
                            break;
                        }
                    }
                }
            }
        }
        return a(obj, j, j2);
    }

    private final lo a(Object obj, long j, long j2) {
        this.d.a(obj, this.a);
        int a = this.a.a(j);
        if (a == -1) {
            return new lo(obj, j2, this.a.b(j));
        }
        return new lo(obj, a, this.a.b(a), j2);
    }

    private final by a(bx bxVar, long j) {
        long j2;
        Object obj;
        long j3;
        long j4;
        by byVar = bxVar.f;
        long a = (bxVar.a() + byVar.e) - j;
        long j5 = 0;
        if (byVar.f) {
            int a2 = this.d.a(this.d.a(byVar.a.a), this.a, this.b, this.e, this.f);
            if (a2 == -1) {
                return null;
            }
            int i = this.d.a(a2, this.a, true).b;
            Object obj2 = this.a.a;
            long j6 = byVar.a.d;
            if (this.d.a(i, this.b, false, 0L).b == a2) {
                Pair<Object, Long> a3 = this.d.a(this.b, this.a, i, C.TIME_UNSET, Math.max(0L, a));
                if (a3 == null) {
                    return null;
                }
                Object obj3 = a3.first;
                long longValue = ((Long) a3.second).longValue();
                bx f = bxVar.f();
                if (f != null && f.b.equals(obj3)) {
                    j4 = f.f.a.d;
                } else {
                    j4 = this.c;
                    this.c = 1 + j4;
                }
                j5 = longValue;
                j3 = j4;
                obj = obj3;
            } else {
                obj = obj2;
                j3 = j6;
            }
            long j7 = j5;
            return a(a(obj, j7, j3), j7, j5);
        }
        lo loVar = byVar.a;
        this.d.a(loVar.a, this.a);
        if (loVar.a()) {
            int i2 = loVar.b;
            int c = this.a.c(i2);
            if (c == -1) {
                return null;
            }
            int a4 = this.a.a(i2, loVar.c);
            if (a4 < c) {
                if (this.a.b(i2, a4)) {
                    return a(loVar.a, i2, a4, byVar.c, loVar.d);
                }
                return null;
            }
            long j8 = byVar.c;
            if (this.a.c() == 1 && this.a.a(0) == 0) {
                cq cqVar = this.d;
                ct ctVar = this.b;
                cs csVar = this.a;
                Pair<Object, Long> a5 = cqVar.a(ctVar, csVar, csVar.b, C.TIME_UNSET, Math.max(0L, a));
                if (a5 == null) {
                    return null;
                }
                j2 = ((Long) a5.second).longValue();
            } else {
                j2 = j8;
            }
            return b(loVar.a, j2, loVar.d);
        }
        int a6 = this.a.a(byVar.d);
        if (a6 == -1) {
            return b(loVar.a, byVar.e, loVar.d);
        }
        int b = this.a.b(a6);
        if (this.a.b(a6, b)) {
            return a(loVar.a, a6, b, byVar.e, loVar.d);
        }
        return null;
    }

    private final by a(lo loVar, long j, long j2) {
        this.d.a(loVar.a, this.a);
        if (loVar.a()) {
            if (this.a.b(loVar.b, loVar.c)) {
                return a(loVar.a, loVar.b, loVar.c, j, loVar.d);
            }
            return null;
        }
        return b(loVar.a, j2, loVar.d);
    }

    private final by a(Object obj, int i, int i2, long j, long j2) {
        lo loVar = new lo(obj, i, i2, j2);
        return new by(loVar, i2 == this.a.b(i) ? this.a.d() : 0L, j, C.TIME_UNSET, this.d.a(loVar.a, this.a).c(loVar.b, loVar.c), false, false);
    }

    private static boolean a(lo loVar) {
        return !loVar.a() && loVar.e == -1;
    }

    private final boolean a(lo loVar, boolean z) {
        int a = this.d.a(loVar.a);
        return !this.d.a(this.d.a(a, this.a, false).b, this.b, false, 0L).a && this.d.a(a, this.a, this.b, this.e, this.f) == -1 && z;
    }
}
