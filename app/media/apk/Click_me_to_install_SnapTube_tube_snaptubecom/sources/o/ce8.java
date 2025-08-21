package o;

import o.gk6;
import o.iq3;
import org.jsoup.helper.HttpConnection;
/* loaded from: classes4.dex */
public final class ce8 implements iq3 {
    public final gk6 a(gk6 gk6Var, di6 di6Var) {
        hk6 a;
        if (gk6Var.a() == null) {
            return gk6Var;
        }
        gk6.a t = gk6Var.x().t(di6Var);
        if (wq7.x("gzip", gk6.o(gk6Var, HttpConnection.CONTENT_ENCODING, null, 2, null), true) && d73.b(gk6Var) && (a = gk6Var.a()) != null) {
            a13 a13Var = new a13(a.source());
            t.l(gk6Var.t().d().i(HttpConnection.CONTENT_ENCODING).i("Content-Length").f());
            t.b(new tc6(gk6.o(gk6Var, "Content-Type", null, 2, null), -1L, se5.d(a13Var)));
        }
        return t.c();
    }

    @Override // o.iq3
    public gk6 intercept(iq3.a aVar) {
        cr3.f(aVar, "chain");
        di6 request = aVar.request();
        return a(aVar.a(request), request);
    }
}
