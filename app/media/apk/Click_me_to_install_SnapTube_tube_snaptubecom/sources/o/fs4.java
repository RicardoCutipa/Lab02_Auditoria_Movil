package o;

import android.content.Context;
/* loaded from: classes2.dex */
public final class fs4 implements gd2 {
    public final a76 a;
    public final a76 b;

    public fs4(a76 a76Var, a76 a76Var2) {
        this.a = a76Var;
        this.b = a76Var2;
    }

    public static fs4 a(a76 a76Var, a76 a76Var2) {
        return new fs4(a76Var, a76Var2);
    }

    public static es4 c(Context context, Object obj) {
        return new es4(context, (v71) obj);
    }

    @Override // o.a76
    /* renamed from: b */
    public es4 get() {
        return c((Context) this.a.get(), this.b.get());
    }
}
