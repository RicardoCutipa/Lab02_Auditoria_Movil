package o;

import net.pubnative.mediation.utils.WaterfallPlugin;
/* loaded from: classes4.dex */
public final class rq implements a76 {
    public final vp a;

    public rq(vp vpVar) {
        this.a = vpVar;
    }

    public static rq a(vp vpVar) {
        return new rq(vpVar);
    }

    public static WaterfallPlugin.PlacementHandler c(vp vpVar) {
        return (WaterfallPlugin.PlacementHandler) d26.d(vpVar.v());
    }

    @Override // o.a76
    /* renamed from: b */
    public WaterfallPlugin.PlacementHandler get() {
        return c(this.a);
    }
}
