package o;

import android.content.Context;
import java.util.concurrent.Executor;
/* loaded from: classes2.dex */
public final class af8 implements gd2 {
    public final a76 a;
    public final a76 b;
    public final a76 c;
    public final a76 d;
    public final a76 e;
    public final a76 f;
    public final a76 g;
    public final a76 h;
    public final a76 i;

    public af8(a76 a76Var, a76 a76Var2, a76 a76Var3, a76 a76Var4, a76 a76Var5, a76 a76Var6, a76 a76Var7, a76 a76Var8, a76 a76Var9) {
        this.a = a76Var;
        this.b = a76Var2;
        this.c = a76Var3;
        this.d = a76Var4;
        this.e = a76Var5;
        this.f = a76Var6;
        this.g = a76Var7;
        this.h = a76Var8;
        this.i = a76Var9;
    }

    public static af8 a(a76 a76Var, a76 a76Var2, a76 a76Var3, a76 a76Var4, a76 a76Var5, a76 a76Var6, a76 a76Var7, a76 a76Var8, a76 a76Var9) {
        return new af8(a76Var, a76Var2, a76Var3, a76Var4, a76Var5, a76Var6, a76Var7, a76Var8, a76Var9);
    }

    public static ze8 c(Context context, pz pzVar, n52 n52Var, o59 o59Var, Executor executor, cu7 cu7Var, xt0 xt0Var, xt0 xt0Var2, ft0 ft0Var) {
        return new ze8(context, pzVar, n52Var, o59Var, executor, cu7Var, xt0Var, xt0Var2, ft0Var);
    }

    @Override // o.a76
    /* renamed from: b */
    public ze8 get() {
        return c((Context) this.a.get(), (pz) this.b.get(), (n52) this.c.get(), (o59) this.d.get(), (Executor) this.e.get(), (cu7) this.f.get(), (xt0) this.g.get(), (xt0) this.h.get(), (ft0) this.i.get());
    }
}
