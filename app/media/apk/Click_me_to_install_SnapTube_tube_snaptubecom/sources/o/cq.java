package o;

import com.snaptube.premium.app.AppGenericDatabase;
/* loaded from: classes4.dex */
public final class cq implements a76 {
    public final vp a;

    public cq(vp vpVar) {
        this.a = vpVar;
    }

    public static AppGenericDatabase a(vp vpVar) {
        return (AppGenericDatabase) d26.d(vpVar.g());
    }

    public static cq b(vp vpVar) {
        return new cq(vpVar);
    }

    @Override // o.a76
    /* renamed from: c */
    public AppGenericDatabase get() {
        return a(this.a);
    }
}
