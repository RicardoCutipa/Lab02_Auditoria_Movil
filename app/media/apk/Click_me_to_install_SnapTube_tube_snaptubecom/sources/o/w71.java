package o;

import android.content.Context;
/* loaded from: classes2.dex */
public final class w71 implements gd2 {
    public final a76 a;
    public final a76 b;
    public final a76 c;

    public w71(a76 a76Var, a76 a76Var2, a76 a76Var3) {
        this.a = a76Var;
        this.b = a76Var2;
        this.c = a76Var3;
    }

    public static w71 a(a76 a76Var, a76 a76Var2, a76 a76Var3) {
        return new w71(a76Var, a76Var2, a76Var3);
    }

    public static v71 c(Context context, xt0 xt0Var, xt0 xt0Var2) {
        return new v71(context, xt0Var, xt0Var2);
    }

    @Override // o.a76
    /* renamed from: b */
    public v71 get() {
        return c((Context) this.a.get(), (xt0) this.b.get(), (xt0) this.c.get());
    }
}
