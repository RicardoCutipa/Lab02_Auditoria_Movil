package o;
/* loaded from: classes2.dex */
public final class h8 {
    public final se9 a;

    public h8(se9 se9Var) {
        this.a = se9Var;
    }

    public static h8 a(gc gcVar) {
        se9 se9Var = (se9) gcVar;
        bi9.c(gcVar, "AdSession is null");
        bi9.j(se9Var);
        bi9.g(se9Var);
        h8 h8Var = new h8(se9Var);
        se9Var.p().f(h8Var);
        return h8Var;
    }

    public void b() {
        bi9.g(this.a);
        bi9.i(this.a);
        if (!this.a.m()) {
            try {
                this.a.d();
            } catch (Exception unused) {
            }
        }
        if (this.a.m()) {
            this.a.s();
        }
    }

    public void c() {
        bi9.f(this.a);
        bi9.i(this.a);
        this.a.t();
    }
}
