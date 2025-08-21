package com.google.ads.interactivemedia.v3.internal;

import android.view.Surface;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
/* loaded from: classes2.dex */
public final class cu implements cf, di, dl, lq, si, vt, vu {
    private final CopyOnWriteArraySet<cy> a;
    private final ua b;
    private final ct c;
    private final cx d;
    private cd e;

    public cu(cd cdVar, ua uaVar) {
        if (cdVar != null) {
            this.e = cdVar;
        }
        this.b = (ua) qi.a(uaVar);
        this.a = new CopyOnWriteArraySet<>();
        this.d = new cx();
        this.c = new ct();
    }

    private final cz e() {
        return a(this.d.b());
    }

    private final cz f() {
        return a(this.d.a());
    }

    private final cz g() {
        return a(this.d.c());
    }

    private final cz h() {
        return a(this.d.d());
    }

    @Override // com.google.ads.interactivemedia.v3.internal.dl
    public final void a(int i, long j, long j2) {
        g();
        Iterator<cy> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().z();
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.cf
    public final void a_(int i) {
        this.d.f();
        f();
        Iterator<cy> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().c();
        }
    }

    public final void b() {
        if (this.d.e()) {
            return;
        }
        f();
        this.d.g();
        Iterator<cy> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().d();
        }
    }

    public final void c() {
        ArrayList arrayList;
        arrayList = this.d.a;
        ArrayList arrayList2 = new ArrayList(arrayList);
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            cw cwVar = (cw) obj;
            b(cwVar.c, cwVar.a);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.vt
    public final void d() {
    }

    @Override // com.google.ads.interactivemedia.v3.internal.dl
    public final void d(ew ewVar) {
        e();
        Iterator<cy> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().x();
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.di, com.google.ads.interactivemedia.v3.internal.dl
    public final void a(int i) {
        g();
        Iterator<cy> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().y();
        }
    }

    private final cz d(int i, lo loVar) {
        qi.a(this.e);
        if (loVar != null) {
            cw a = this.d.a(loVar);
            if (a != null) {
                return a(a);
            }
            return a(cq.a, i, loVar);
        }
        cq l = this.e.l();
        if (i >= l.b()) {
            l = cq.a;
        }
        return a(l, i, (lo) null);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.dl
    public final void c(ew ewVar) {
        f();
        Iterator<cy> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().u();
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.dl
    public final void b(String str, long j, long j2) {
        g();
        Iterator<cy> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().v();
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.vu
    public final void a(ew ewVar) {
        f();
        Iterator<cy> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().u();
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.lq
    public final void c(int i, lo loVar, mc mcVar, md mdVar) {
        d(i, loVar);
        Iterator<cy> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().l();
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.dl
    public final void b(bs bsVar) {
        g();
        Iterator<cy> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().w();
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.vu
    public final void a(String str, long j, long j2) {
        g();
        Iterator<cy> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().v();
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.lq
    public final void c(int i, lo loVar) {
        this.d.c(loVar);
        d(i, loVar);
        Iterator<cy> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().r();
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.vu
    public final void b(ew ewVar) {
        e();
        Iterator<cy> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().x();
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.vu
    public final void a(bs bsVar) {
        g();
        Iterator<cy> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().w();
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.lq
    public final void b(int i, lo loVar) {
        d(i, loVar);
        if (this.d.b(loVar)) {
            Iterator<cy> it2 = this.a.iterator();
            while (it2.hasNext()) {
                it2.next().q();
            }
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.vu
    public final void a(int i, long j) {
        e();
        Iterator<cy> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().A();
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.vu
    public final void a(Surface surface) {
        g();
        Iterator<cy> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().C();
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.lq
    public final void b(int i, lo loVar, mc mcVar, md mdVar) {
        d(i, loVar);
        Iterator<cy> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().k();
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.vt
    public final void a(int i, int i2, int i3, float f) {
        g();
        Iterator<cy> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().B();
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.lq
    public final void b(int i, lo loVar, md mdVar) {
        d(i, loVar);
        Iterator<cy> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().n();
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.vt
    public final void a(int i, int i2) {
        g();
        Iterator<cy> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().t();
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.si
    public final void b(int i, long j, long j2) {
        h();
        Iterator<cy> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().s();
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.lq
    public final void a(int i, lo loVar) {
        this.d.a(i, loVar);
        d(i, loVar);
        Iterator<cy> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().p();
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.lq
    public final void a(int i, lo loVar, mc mcVar, md mdVar) {
        d(i, loVar);
        Iterator<cy> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().j();
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.lq
    public final void a(int i, lo loVar, mc mcVar, md mdVar, IOException iOException, boolean z) {
        d(i, loVar);
        Iterator<cy> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().m();
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.lq
    public final void a(int i, lo loVar, md mdVar) {
        d(i, loVar);
        Iterator<cy> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().o();
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.cf
    public final void a(cq cqVar, Object obj, int i) {
        this.d.a(cqVar);
        f();
        Iterator<cy> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().b();
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.cf
    public final void a(mz mzVar, rw rwVar) {
        f();
        Iterator<cy> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().i();
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.cf
    public final void a(boolean z) {
        f();
        Iterator<cy> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().g();
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.cf
    public final void a(boolean z, int i) {
        f();
        Iterator<cy> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().a();
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.cf
    public final void a(aw awVar) {
        if (awVar.a == 0) {
            h();
        } else {
            f();
        }
        Iterator<cy> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().h();
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.cf
    public final void a(cc ccVar) {
        f();
        Iterator<cy> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().f();
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.cf
    public final void a() {
        if (this.d.e()) {
            this.d.h();
            f();
            Iterator<cy> it2 = this.a.iterator();
            while (it2.hasNext()) {
                it2.next().e();
            }
        }
    }

    private final cz a(cq cqVar, int i, lo loVar) {
        if (cqVar.a()) {
            loVar = null;
        }
        lo loVar2 = loVar;
        long a = this.b.a();
        boolean z = cqVar == this.e.l() && i == this.e.e();
        long j = 0;
        if (loVar2 == null || !loVar2.a()) {
            if (z) {
                j = this.e.k();
            } else if (!cqVar.a()) {
                j = at.a(cqVar.a(i, this.c).d);
            }
        } else if (z && this.e.i() == loVar2.b && this.e.j() == loVar2.c) {
            j = this.e.g();
        }
        return new cz(a, cqVar, i, loVar2, j, this.e.g(), this.e.h());
    }

    private final cz a(cw cwVar) {
        qi.a(this.e);
        if (cwVar == null) {
            int e = this.e.e();
            cw a = this.d.a(e);
            if (a == null) {
                cq l = this.e.l();
                if (e >= l.b()) {
                    l = cq.a;
                }
                return a(l, e, (lo) null);
            }
            cwVar = a;
        }
        return a(cwVar.b, cwVar.c, cwVar.a);
    }
}
