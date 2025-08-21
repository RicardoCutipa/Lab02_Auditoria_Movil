package o;

import o.iq3;
/* loaded from: classes4.dex */
public final class pf0 implements iq3 {
    public static final a b = new a(null);
    public final k35 a;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public pf0(k35 k35Var) {
        cr3.f(k35Var, "networkMonitor");
        this.a = k35Var;
    }

    @Override // o.iq3
    public gk6 intercept(iq3.a aVar) {
        cr3.f(aVar, "chain");
        di6 request = aVar.request();
        if (!this.a.isConnected()) {
            request = request.i().c(gf0.p).b();
        }
        gk6 a2 = aVar.a(request);
        if (this.a.isConnected()) {
            return a2.x().k("Cache-Control", request.b().toString()).s("Pragma").c();
        }
        return a2.x().k("Cache-Control", "public, only-if-cached, max-stale=604800").s("Pragma").c();
    }
}
