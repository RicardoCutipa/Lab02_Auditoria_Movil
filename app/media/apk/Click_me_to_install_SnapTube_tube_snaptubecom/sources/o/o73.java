package o;

import coil.fetch.HttpFetcher;
import o.ig0;
/* loaded from: classes.dex */
public final class o73 extends HttpFetcher {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o73(ig0.a aVar) {
        super(aVar);
        cr3.f(aVar, "callFactory");
    }

    @Override // o.vg2
    /* renamed from: g */
    public String c(m73 m73Var) {
        cr3.f(m73Var, "data");
        String m73Var2 = m73Var.toString();
        cr3.e(m73Var2, "data.toString()");
        return m73Var2;
    }

    @Override // coil.fetch.HttpFetcher
    /* renamed from: h */
    public m73 f(m73 m73Var) {
        cr3.f(m73Var, "<this>");
        return m73Var;
    }
}
