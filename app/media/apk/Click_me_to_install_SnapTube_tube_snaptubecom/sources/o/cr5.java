package o;

import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.Security;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import okhttp3.Protocol;
/* loaded from: classes5.dex */
public class cr5 {
    public static final a a;
    public static volatile cr5 b;
    public static final Logger c;

    /* loaded from: classes5.dex */
    public static final class a {
        public a() {
        }

        public final List b(List list) {
            cr3.f(list, "protocols");
            ArrayList<Protocol> arrayList = new ArrayList();
            for (Object obj : list) {
                if (((Protocol) obj) != Protocol.HTTP_1_0) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(wu0.t(arrayList, 10));
            for (Protocol protocol : arrayList) {
                arrayList2.add(protocol.toString());
            }
            return arrayList2;
        }

        public final byte[] c(List list) {
            cr3.f(list, "protocols");
            qd0 qd0Var = new qd0();
            for (String str : b(list)) {
                qd0Var.writeByte(str.length());
                qd0Var.writeUtf8(str);
            }
            return qd0Var.readByteArray();
        }

        public final cr5 d() {
            lh.a.b();
            cr5 a = zg.e.a();
            if (a == null) {
                cr5 a2 = th.f.a();
                cr3.c(a2);
                return a2;
            }
            return a;
        }

        public final cr5 e() {
            ci5 a;
            jc0 a2;
            u21 b;
            if (j() && (b = u21.e.b()) != null) {
                return b;
            }
            if (i() && (a2 = jc0.e.a()) != null) {
                return a2;
            }
            if (k() && (a = ci5.e.a()) != null) {
                return a;
            }
            gt3 a3 = gt3.d.a();
            if (a3 != null) {
                return a3;
            }
            cr5 a4 = ft3.i.a();
            if (a4 != null) {
                return a4;
            }
            return new cr5();
        }

        public final cr5 f() {
            if (h()) {
                return d();
            }
            return e();
        }

        public final cr5 g() {
            return cr5.b;
        }

        public final boolean h() {
            return cr3.a("Dalvik", System.getProperty("java.vm.name"));
        }

        public final boolean i() {
            return cr3.a("BC", Security.getProviders()[0].getName());
        }

        public final boolean j() {
            return cr3.a("Conscrypt", Security.getProviders()[0].getName());
        }

        public final boolean k() {
            return cr3.a("OpenJSSE", Security.getProviders()[0].getName());
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    static {
        a aVar = new a(null);
        a = aVar;
        b = aVar.f();
        c = Logger.getLogger(ee5.class.getName());
    }

    public static /* synthetic */ void l(cr5 cr5Var, String str, int i, Throwable th, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 2) != 0) {
                i = 4;
            }
            if ((i2 & 4) != 0) {
                th = null;
            }
            cr5Var.k(str, i, th);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: log");
    }

    public void b(SSLSocket sSLSocket) {
        cr3.f(sSLSocket, "sslSocket");
    }

    public tj0 c(X509TrustManager x509TrustManager) {
        cr3.f(x509TrustManager, "trustManager");
        return new b80(d(x509TrustManager));
    }

    public p98 d(X509TrustManager x509TrustManager) {
        cr3.f(x509TrustManager, "trustManager");
        X509Certificate[] acceptedIssuers = x509TrustManager.getAcceptedIssuers();
        cr3.e(acceptedIssuers, "trustManager.acceptedIssuers");
        return new i80((X509Certificate[]) Arrays.copyOf(acceptedIssuers, acceptedIssuers.length));
    }

    public void e(SSLSocket sSLSocket, String str, List list) {
        cr3.f(sSLSocket, "sslSocket");
        cr3.f(list, "protocols");
    }

    public void f(Socket socket, InetSocketAddress inetSocketAddress, int i) {
        cr3.f(socket, "socket");
        cr3.f(inetSocketAddress, "address");
        socket.connect(inetSocketAddress, i);
    }

    public final String g() {
        return "OkHttp";
    }

    public String h(SSLSocket sSLSocket) {
        cr3.f(sSLSocket, "sslSocket");
        return null;
    }

    public Object i(String str) {
        cr3.f(str, "closer");
        if (c.isLoggable(Level.FINE)) {
            return new Throwable(str);
        }
        return null;
    }

    public boolean j(String str) {
        cr3.f(str, "hostname");
        return true;
    }

    public void k(String str, int i, Throwable th) {
        Level level;
        cr3.f(str, "message");
        if (i == 5) {
            level = Level.WARNING;
        } else {
            level = Level.INFO;
        }
        c.log(level, str, th);
    }

    public void m(String str, Object obj) {
        cr3.f(str, "message");
        if (obj == null) {
            str = cr3.o(str, " To see where this was allocated, set the OkHttpClient logger level to FINE: Logger.getLogger(OkHttpClient.class.getName()).setLevel(Level.FINE);");
        }
        k(str, 5, (Throwable) obj);
    }

    public SSLContext n() {
        SSLContext sSLContext = SSLContext.getInstance("TLS");
        cr3.e(sSLContext, "getInstance(\"TLS\")");
        return sSLContext;
    }

    public SSLSocketFactory o(X509TrustManager x509TrustManager) {
        cr3.f(x509TrustManager, "trustManager");
        try {
            SSLContext n = n();
            n.init(null, new TrustManager[]{x509TrustManager}, null);
            SSLSocketFactory socketFactory = n.getSocketFactory();
            cr3.e(socketFactory, "newSSLContext().apply {\n…ll)\n      }.socketFactory");
            return socketFactory;
        } catch (GeneralSecurityException e) {
            throw new AssertionError(cr3.o("No System TLS: ", e), e);
        }
    }

    public X509TrustManager p() {
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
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

    public String toString() {
        String simpleName = getClass().getSimpleName();
        cr3.e(simpleName, "javaClass.simpleName");
        return simpleName;
    }
}
