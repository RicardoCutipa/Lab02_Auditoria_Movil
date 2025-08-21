package o;

import java.util.concurrent.Executor;
/* loaded from: classes2.dex */
public final class ci1 implements gd2 {
    public final a76 a;
    public final a76 b;
    public final a76 c;
    public final a76 d;
    public final a76 e;

    public ci1(a76 a76Var, a76 a76Var2, a76 a76Var3, a76 a76Var4, a76 a76Var5) {
        this.a = a76Var;
        this.b = a76Var2;
        this.c = a76Var3;
        this.d = a76Var4;
        this.e = a76Var5;
    }

    public static ci1 a(a76 a76Var, a76 a76Var2, a76 a76Var3, a76 a76Var4, a76 a76Var5) {
        return new ci1(a76Var, a76Var2, a76Var3, a76Var4, a76Var5);
    }

    public static bi1 c(Executor executor, pz pzVar, o59 o59Var, n52 n52Var, cu7 cu7Var) {
        return new bi1(executor, pzVar, o59Var, n52Var, cu7Var);
    }

    @Override // o.a76
    /* renamed from: b */
    public bi1 get() {
        return c((Executor) this.a.get(), (pz) this.b.get(), (o59) this.c.get(), (n52) this.d.get(), (cu7) this.e.get());
    }
}
