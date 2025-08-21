package o;

import com.github.luben.zstd.ZstdInputStream;
import o.iq3;
import org.jsoup.helper.HttpConnection;
/* loaded from: classes4.dex */
public final class je9 implements iq3 {
    public static final a a = new a(null);

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    @Override // o.iq3
    public gk6 intercept(iq3.a aVar) {
        cr3.f(aVar, "chain");
        gk6 a2 = aVar.a(aVar.request());
        if (cr3.a("zstd", gk6.o(a2, HttpConnection.CONTENT_ENCODING, null, 2, null)) && a2.a() != null) {
            hk6 a3 = a2.a();
            cr3.c(a3);
            return a2.x().s(HttpConnection.CONTENT_ENCODING).s("Content-Length").b(new tc6(gk6.o(a2, "Content-Type", null, 2, null), -1L, se5.d(se5.l(new ZstdInputStream(a3.byteStream()))))).c();
        }
        return a2;
    }
}
