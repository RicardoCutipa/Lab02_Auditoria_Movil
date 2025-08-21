package o;

import o.x15;
/* loaded from: classes.dex */
public final class y15 {
    public boolean b;
    public boolean c;
    public String e;
    public boolean f;
    public boolean g;
    public final x15.a a = new x15.a();
    public int d = -1;

    public final void a(vu2 vu2Var) {
        cr3.f(vu2Var, "animBuilder");
        di diVar = new di();
        vu2Var.invoke(diVar);
        this.a.b(diVar.a()).c(diVar.b()).e(diVar.c()).f(diVar.d());
    }

    public final x15 b() {
        x15.a aVar = this.a;
        aVar.d(c());
        aVar.j(f());
        if (e() != null) {
            aVar.h(e(), this.f, this.g);
        } else {
            aVar.g(d(), this.f, this.g);
        }
        return aVar.a();
    }

    public final boolean c() {
        return this.b;
    }

    public final int d() {
        return this.d;
    }

    public final String e() {
        return this.e;
    }

    public final boolean f() {
        return this.c;
    }

    public final void g(int i, vu2 vu2Var) {
        cr3.f(vu2Var, "popUpToBuilder");
        i(i);
        j(null);
        s06 s06Var = new s06();
        vu2Var.invoke(s06Var);
        this.f = s06Var.a();
        this.g = s06Var.b();
    }

    public final void h(boolean z) {
        this.b = z;
    }

    public final void i(int i) {
        this.d = i;
        this.f = false;
    }

    public final void j(String str) {
        if (str != null) {
            if (!wq7.A(str)) {
                this.e = str;
                this.f = false;
                return;
            }
            throw new IllegalArgumentException("Cannot pop up to an empty route".toString());
        }
    }
}
