package o;

import net.pubnative.mediation.dragger.PubnativeMediationDelegate;
/* loaded from: classes4.dex */
public final class ef implements a76 {
    public final te a;

    public ef(te teVar) {
        this.a = teVar;
    }

    public static ef a(te teVar) {
        return new ef(teVar);
    }

    public static PubnativeMediationDelegate c(te teVar) {
        return (PubnativeMediationDelegate) d26.d(teVar.l());
    }

    @Override // o.a76
    /* renamed from: b */
    public PubnativeMediationDelegate get() {
        return c(this.a);
    }
}
