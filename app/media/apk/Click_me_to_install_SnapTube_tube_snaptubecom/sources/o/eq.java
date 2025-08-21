package o;

import com.snaptube.premium.app.AppGenericDatabase;
/* loaded from: classes4.dex */
public final class eq implements a76 {
    public final vp a;
    public final a76 b;

    public eq(vp vpVar, a76 a76Var) {
        this.a = vpVar;
        this.b = a76Var;
    }

    public static p00 a(vp vpVar, AppGenericDatabase appGenericDatabase) {
        return (p00) d26.d(vpVar.i(appGenericDatabase));
    }

    public static eq b(vp vpVar, a76 a76Var) {
        return new eq(vpVar, a76Var);
    }

    @Override // o.a76
    /* renamed from: c */
    public p00 get() {
        return a(this.a, (AppGenericDatabase) this.b.get());
    }
}
