package o;
/* loaded from: classes4.dex */
public final class th8 implements a76 {
    public final rh8 a;
    public final a76 b;
    public final a76 c;

    public th8(rh8 rh8Var, a76 a76Var, a76 a76Var2) {
        this.a = rh8Var;
        this.b = a76Var;
        this.c = a76Var2;
    }

    public static th8 a(rh8 rh8Var, a76 a76Var, a76 a76Var2) {
        return new th8(rh8Var, a76Var, a76Var2);
    }

    public static l66 c(rh8 rh8Var, k66 k66Var, tw5 tw5Var) {
        return (l66) d26.d(rh8Var.b(k66Var, tw5Var));
    }

    @Override // o.a76
    /* renamed from: b */
    public l66 get() {
        return c(this.a, (k66) this.b.get(), (tw5) this.c.get());
    }
}
