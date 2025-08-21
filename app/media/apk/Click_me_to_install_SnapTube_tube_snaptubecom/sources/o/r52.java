package o;

import android.content.Context;
/* loaded from: classes2.dex */
public final class r52 implements gd2 {
    public final a76 a;

    public r52(a76 a76Var) {
        this.a = a76Var;
    }

    public static r52 a(a76 a76Var) {
        return new r52(a76Var);
    }

    public static String c(Context context) {
        return (String) x16.c(p52.b(context), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // o.a76
    /* renamed from: b */
    public String get() {
        return c((Context) this.a.get());
    }
}
