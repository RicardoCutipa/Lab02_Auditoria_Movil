package o;
/* loaded from: classes5.dex */
public final class dw0 {
    public String a;
    public String b;
    public ee5 c;
    public yh3 d;
    public wh3 e;
    public gh3 f;
    public boolean g = true;

    /* loaded from: classes5.dex */
    public static final class a {
        public String a;
        public String b;
        public ee5 c;
        public yh3 d;
        public wh3 e;
        public gh3 f;
        public boolean g = true;

        public final dw0 a() {
            dw0 dw0Var = new dw0();
            dw0Var.h(this.a);
            dw0Var.l(this.b);
            dw0Var.j(this.c);
            dw0Var.k(this.d);
            dw0Var.n(this.e);
            dw0Var.i(this.f);
            dw0Var.m(this.g);
            return dw0Var;
        }

        public final a b(ee5 ee5Var) {
            cr3.f(ee5Var, "okHttpClient");
            this.c = ee5Var;
            return this;
        }

        public final a c(gh3 gh3Var) {
            cr3.f(gh3Var, "updateResultListener");
            this.f = gh3Var;
            return this;
        }

        public final a d(boolean z) {
            this.g = z;
            return this;
        }

        public final a e(wh3 wh3Var) {
            cr3.f(wh3Var, "callback");
            this.e = wh3Var;
            return this;
        }

        public final a f(yh3 yh3Var) {
            cr3.f(yh3Var, "scanCallback");
            this.d = yh3Var;
            return this;
        }
    }

    public final String a() {
        return this.a;
    }

    public final gh3 b() {
        return this.f;
    }

    public final ee5 c() {
        return this.c;
    }

    public final yh3 d() {
        return this.d;
    }

    public final String e() {
        return this.b;
    }

    public final wh3 f() {
        return this.e;
    }

    public final boolean g() {
        return this.g;
    }

    public final void h(String str) {
        this.a = str;
    }

    public final void i(gh3 gh3Var) {
        this.f = gh3Var;
    }

    public final void j(ee5 ee5Var) {
        this.c = ee5Var;
    }

    public final void k(yh3 yh3Var) {
        this.d = yh3Var;
    }

    public final void l(String str) {
        this.b = str;
    }

    public final void m(boolean z) {
        this.g = z;
    }

    public final void n(wh3 wh3Var) {
        this.e = wh3Var;
    }
}
