package o;

import java.util.concurrent.Executor;
/* loaded from: classes2.dex */
public final class z49 implements gd2 {
    public final a76 a;
    public final a76 b;
    public final a76 c;
    public final a76 d;

    public z49(a76 a76Var, a76 a76Var2, a76 a76Var3, a76 a76Var4) {
        this.a = a76Var;
        this.b = a76Var2;
        this.c = a76Var3;
        this.d = a76Var4;
    }

    public static z49 a(a76 a76Var, a76 a76Var2, a76 a76Var3, a76 a76Var4) {
        return new z49(a76Var, a76Var2, a76Var3, a76Var4);
    }

    public static y49 c(Executor executor, n52 n52Var, o59 o59Var, cu7 cu7Var) {
        return new y49(executor, n52Var, o59Var, cu7Var);
    }

    @Override // o.a76
    /* renamed from: b */
    public y49 get() {
        return c((Executor) this.a.get(), (n52) this.b.get(), (o59) this.c.get(), (cu7) this.d.get());
    }
}
