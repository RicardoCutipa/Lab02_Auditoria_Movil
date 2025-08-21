package o;

import net.pubnative.mediation.utils.WaterfallPlugin;
/* loaded from: classes4.dex */
public final class nq implements a76 {
    public final vp a;

    public nq(vp vpVar) {
        this.a = vpVar;
    }

    public static nq a(vp vpVar) {
        return new nq(vpVar);
    }

    public static WaterfallPlugin.NetworkHandler c(vp vpVar) {
        return (WaterfallPlugin.NetworkHandler) d26.d(vpVar.r());
    }

    @Override // o.a76
    /* renamed from: b */
    public WaterfallPlugin.NetworkHandler get() {
        return c(this.a);
    }
}
