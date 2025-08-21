package o;

import java.security.KeyStore;
import java.security.Provider;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import org.openjsse.net.ssl.OpenJSSE;
/* loaded from: classes5.dex */
public final class ci5 extends cr5 {
    public static final a e;
    public static final boolean f;
    public final Provider d;

    /* loaded from: classes5.dex */
    public static final class a {
        public a() {
        }

        public final ci5 a() {
            if (!b()) {
                return null;
            }
            return new ci5(null);
        }

        public final boolean b() {
            return ci5.f;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    static {
        a aVar = new a(null);
        e = aVar;
        boolean z = false;
        try {
            Class.forName("org.openjsse.net.ssl.OpenJSSE", false, aVar.getClass().getClassLoader());
            z = true;
        } catch (ClassNotFoundException unused) {
        }
        f = z;
    }

    public /* synthetic */ ci5(nf1 nf1Var) {
        this();
    }

    @Override // o.cr5
    public void e(SSLSocket sSLSocket, String str, List list) {
        cr3.f(sSLSocket, "sslSocket");
        cr3.f(list, "protocols");
        super.e(sSLSocket, str, list);
    }

    @Override // o.cr5
    public String h(SSLSocket sSLSocket) {
        cr3.f(sSLSocket, "sslSocket");
        return super.h(sSLSocket);
    }

    @Override // o.cr5
    public SSLContext n() {
        SSLContext sSLContext = SSLContext.getInstance("TLSv1.3", this.d);
        cr3.e(sSLContext, "getInstance(\"TLSv1.3\", provider)");
        return sSLContext;
    }

    @Override // o.cr5
    public X509TrustManager p() {
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm(), this.d);
        trustManagerFactory.init((KeyStore) null);
        TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
        cr3.c(trustManagers);
        if (trustManagers.length == 1) {
            TrustManager trustManager = trustManagers[0];
            if (trustManager instanceof X509TrustManager) {
                if (trustManager != null) {
                    return (X509TrustManager) trustManager;
                }
                throw new NullPointerException("null cannot be cast to non-null type javax.net.ssl.X509TrustManager");
            }
        }
        String arrays = Arrays.toString(trustManagers);
        cr3.e(arrays, "toString(this)");
        throw new IllegalStateException(cr3.o("Unexpected default trust managers: ", arrays).toString());
    }

    public ci5() {
        this.d = new OpenJSSE();
    }
}
