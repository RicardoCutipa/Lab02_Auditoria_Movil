package o;

import com.snaptube.player_guide.IPlayerGuide;
/* loaded from: classes4.dex */
public final class sq implements a76 {
    public final vp a;

    public sq(vp vpVar) {
        this.a = vpVar;
    }

    public static sq a(vp vpVar) {
        return new sq(vpVar);
    }

    public static IPlayerGuide c(vp vpVar) {
        return (IPlayerGuide) d26.d(vpVar.w());
    }

    @Override // o.a76
    /* renamed from: b */
    public IPlayerGuide get() {
        return c(this.a);
    }
}
