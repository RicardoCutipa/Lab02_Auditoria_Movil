package o;

import net.pubnative.mediation.insights.model.PubnativeInsightCrashModel;
/* loaded from: classes5.dex */
public final class gv3 extends nu3 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gv3(ru3 ru3Var, e47 e47Var) {
        super(ru3Var, e47Var, null);
        cr3.f(ru3Var, PubnativeInsightCrashModel.ERROR_CONFIG);
        cr3.f(e47Var, "module");
        g();
    }

    public final void g() {
        if (cr3.a(a(), f47.a())) {
            return;
        }
        a().a(new a06(e().k(), e().c()));
    }
}
