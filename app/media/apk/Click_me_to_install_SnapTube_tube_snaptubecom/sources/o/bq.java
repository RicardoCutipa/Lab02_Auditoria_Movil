package o;

import com.snaptube.premium.reyclerbin.db.AppDatabase;
/* loaded from: classes4.dex */
public final class bq implements a76 {
    public final vp a;

    public bq(vp vpVar) {
        this.a = vpVar;
    }

    public static AppDatabase a(vp vpVar) {
        return (AppDatabase) d26.d(vpVar.f());
    }

    public static bq b(vp vpVar) {
        return new bq(vpVar);
    }

    @Override // o.a76
    /* renamed from: c */
    public AppDatabase get() {
        return a(this.a);
    }
}
