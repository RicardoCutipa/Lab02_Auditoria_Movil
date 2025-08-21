package o;
/* loaded from: classes2.dex */
public final class i8 {
    public final bf9 a;

    public i8(bf9 bf9Var) {
        this.a = bf9Var;
    }

    public static i8 a(hc hcVar) {
        bf9 bf9Var = (bf9) hcVar;
        zh9.c(hcVar, "AdSession is null");
        zh9.l(bf9Var);
        zh9.g(bf9Var);
        i8 i8Var = new i8(bf9Var);
        bf9Var.w().h(i8Var);
        return i8Var;
    }

    public void b() {
        zh9.g(this.a);
        zh9.j(this.a);
        if (!this.a.t()) {
            try {
                this.a.g();
            } catch (Exception unused) {
            }
        }
        if (this.a.t()) {
            this.a.A();
        }
    }

    public void c(ck8 ck8Var) {
        zh9.c(ck8Var, "VastProperties is null");
        zh9.f(this.a);
        zh9.j(this.a);
        this.a.l(ck8Var.a());
    }
}
