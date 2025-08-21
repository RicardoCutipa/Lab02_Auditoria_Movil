package o;

import android.content.Context;
/* loaded from: classes2.dex */
public final class dv6 implements gd2 {
    public final a76 a;
    public final a76 b;
    public final a76 c;

    public dv6(a76 a76Var, a76 a76Var2, a76 a76Var3) {
        this.a = a76Var;
        this.b = a76Var2;
        this.c = a76Var3;
    }

    public static dv6 a(a76 a76Var, a76 a76Var2, a76 a76Var3) {
        return new dv6(a76Var, a76Var2, a76Var3);
    }

    public static cv6 c(Context context, String str, int i) {
        return new cv6(context, str, i);
    }

    @Override // o.a76
    /* renamed from: b */
    public cv6 get() {
        return c((Context) this.a.get(), (String) this.b.get(), ((Integer) this.c.get()).intValue());
    }
}
