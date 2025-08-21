package o;
/* loaded from: classes2.dex */
public final class yp6 implements gd2 {
    public final a76 a;
    public final a76 b;
    public final a76 c;
    public final a76 d;
    public final a76 e;

    public yp6(a76 a76Var, a76 a76Var2, a76 a76Var3, a76 a76Var4, a76 a76Var5) {
        this.a = a76Var;
        this.b = a76Var2;
        this.c = a76Var3;
        this.d = a76Var4;
        this.e = a76Var5;
    }

    public static yp6 a(a76 a76Var, a76 a76Var2, a76 a76Var3, a76 a76Var4, a76 a76Var5) {
        return new yp6(a76Var, a76Var2, a76Var3, a76Var4, a76Var5);
    }

    public static xp6 c(xt0 xt0Var, xt0 xt0Var2, Object obj, Object obj2, a76 a76Var) {
        return new xp6(xt0Var, xt0Var2, (o52) obj, (cv6) obj2, a76Var);
    }

    @Override // o.a76
    /* renamed from: b */
    public xp6 get() {
        return c((xt0) this.a.get(), (xt0) this.b.get(), this.c.get(), this.d.get(), this.e);
    }
}
