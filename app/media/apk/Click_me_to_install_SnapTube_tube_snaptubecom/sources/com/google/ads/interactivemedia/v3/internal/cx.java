package com.google.ads.interactivemedia.v3.internal;

import java.util.ArrayList;
import java.util.HashMap;
/* loaded from: classes2.dex */
final class cx {
    private cw d;
    private cw e;
    private boolean g;
    private final ArrayList<cw> a = new ArrayList<>();
    private final HashMap<lo, cw> b = new HashMap<>();
    private final cs c = new cs();
    private cq f = cq.a;

    private final void i() {
        if (!this.a.isEmpty()) {
            this.d = this.a.get(0);
        }
    }

    public final cw a() {
        if (this.a.isEmpty() || this.f.a() || this.g) {
            return null;
        }
        return this.a.get(0);
    }

    public final cw b() {
        return this.d;
    }

    public final cw c() {
        return this.e;
    }

    public final cw d() {
        if (this.a.isEmpty()) {
            return null;
        }
        ArrayList<cw> arrayList = this.a;
        return arrayList.get(arrayList.size() - 1);
    }

    public final boolean e() {
        return this.g;
    }

    public final void f() {
        i();
    }

    public final void g() {
        this.g = true;
    }

    public final void h() {
        this.g = false;
        i();
    }

    public final boolean b(lo loVar) {
        cw remove = this.b.remove(loVar);
        if (remove == null) {
            return false;
        }
        this.a.remove(remove);
        cw cwVar = this.e;
        if (cwVar == null || !loVar.equals(cwVar.a)) {
            return true;
        }
        this.e = this.a.isEmpty() ? null : this.a.get(0);
        return true;
    }

    public final void c(lo loVar) {
        this.e = this.b.get(loVar);
    }

    public final cw a(lo loVar) {
        return this.b.get(loVar);
    }

    public final cw a(int i) {
        cw cwVar = null;
        for (int i2 = 0; i2 < this.a.size(); i2++) {
            cw cwVar2 = this.a.get(i2);
            int a = this.f.a(cwVar2.a.a);
            if (a != -1 && this.f.a(a, this.c, false).b == i) {
                if (cwVar != null) {
                    return null;
                }
                cwVar = cwVar2;
            }
        }
        return cwVar;
    }

    public final void a(cq cqVar) {
        for (int i = 0; i < this.a.size(); i++) {
            cw a = a(this.a.get(i), cqVar);
            this.a.set(i, a);
            this.b.put(a.a, a);
        }
        cw cwVar = this.e;
        if (cwVar != null) {
            this.e = a(cwVar, cqVar);
        }
        this.f = cqVar;
        i();
    }

    public final void a(int i, lo loVar) {
        cw cwVar = new cw(loVar, this.f.a(loVar.a) != -1 ? this.f : cq.a, i);
        this.a.add(cwVar);
        this.b.put(loVar, cwVar);
        if (this.a.size() != 1 || this.f.a()) {
            return;
        }
        i();
    }

    private final cw a(cw cwVar, cq cqVar) {
        int a = cqVar.a(cwVar.a.a);
        if (a == -1) {
            return cwVar;
        }
        return new cw(cwVar.a, cqVar, cqVar.a(a, this.c, false).b);
    }
}
