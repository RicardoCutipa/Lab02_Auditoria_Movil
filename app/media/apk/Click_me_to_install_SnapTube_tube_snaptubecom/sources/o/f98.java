package o;
/* loaded from: classes2.dex */
public final class f98 implements gd2 {
    public final a76 a;
    public final a76 b;
    public final a76 c;
    public final a76 d;
    public final a76 e;

    public f98(a76 a76Var, a76 a76Var2, a76 a76Var3, a76 a76Var4, a76 a76Var5) {
        this.a = a76Var;
        this.b = a76Var2;
        this.c = a76Var3;
        this.d = a76Var4;
        this.e = a76Var5;
    }

    public static f98 a(a76 a76Var, a76 a76Var2, a76 a76Var3, a76 a76Var4, a76 a76Var5) {
        return new f98(a76Var, a76Var2, a76Var3, a76Var4, a76Var5);
    }

    public static d98 c(xt0 xt0Var, xt0 xt0Var2, gu6 gu6Var, ze8 ze8Var, y49 y49Var) {
        return new d98(xt0Var, xt0Var2, gu6Var, ze8Var, y49Var);
    }

    @Override // o.a76
    /* renamed from: b */
    public d98 get() {
        return c((xt0) this.a.get(), (xt0) this.b.get(), (gu6) this.c.get(), (ze8) this.d.get(), (y49) this.e.get());
    }
}
