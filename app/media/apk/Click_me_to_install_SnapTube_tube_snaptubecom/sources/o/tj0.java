package o;

import java.util.List;
import javax.net.ssl.X509TrustManager;
/* loaded from: classes5.dex */
public abstract class tj0 {
    public static final a a = new a(null);

    /* loaded from: classes5.dex */
    public static final class a {
        public a() {
        }

        public final tj0 a(X509TrustManager x509TrustManager) {
            cr3.f(x509TrustManager, "trustManager");
            return cr5.a.g().c(x509TrustManager);
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public abstract List a(List list, String str);
}
