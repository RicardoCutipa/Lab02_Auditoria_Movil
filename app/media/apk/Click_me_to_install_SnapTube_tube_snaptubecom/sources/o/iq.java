package o;

import com.snaptube.premium.reyclerbin.db.AppDatabase;
/* loaded from: classes4.dex */
public final class iq implements a76 {
    public final vp a;
    public final a76 b;

    public iq(vp vpVar, a76 a76Var) {
        this.a = vpVar;
        this.b = a76Var;
    }

    public static iq a(vp vpVar, a76 a76Var) {
        return new iq(vpVar, a76Var);
    }

    public static hk1 b(vp vpVar, AppDatabase appDatabase) {
        return (hk1) d26.d(vpVar.m(appDatabase));
    }

    @Override // o.a76
    /* renamed from: c */
    public hk1 get() {
        return b(this.a, (AppDatabase) this.b.get());
    }
}
