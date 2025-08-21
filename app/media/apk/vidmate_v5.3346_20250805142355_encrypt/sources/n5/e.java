package n5;

import g5.u;
import g5.v;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.NoSuchAlgorithmException;
import java.security.Security;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.Nullable;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import p0.j;
/* compiled from: Platform.java */
/* loaded from: classes.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    public static final e f3243a;

    /* renamed from: b  reason: collision with root package name */
    public static final Logger f3244b;

    static {
        e eVar;
        boolean equals;
        boolean z5;
        j jVar;
        j jVar2;
        d dVar = null;
        try {
            try {
                Class.forName("com.android.org.conscrypt.SSLParametersImpl");
            } catch (ClassNotFoundException unused) {
                Class.forName("org.apache.harmony.xnet.provider.jsse.SSLParametersImpl");
            }
            j jVar3 = new j(null, "setUseSessionTickets", new Class[]{Boolean.TYPE});
            j jVar4 = new j(null, "setHostname", new Class[]{String.class});
            if (Security.getProvider("GMSCore_OpenSSL") == null) {
                try {
                    Class.forName("android.net.Network");
                } catch (ClassNotFoundException unused2) {
                    z5 = false;
                }
            }
            z5 = true;
            if (z5) {
                jVar = new j(byte[].class, "getAlpnSelectedProtocol", new Class[0]);
                jVar2 = new j(null, "setAlpnProtocols", new Class[]{byte[].class});
            } else {
                jVar = null;
                jVar2 = null;
            }
            eVar = new a(jVar3, jVar4, jVar, jVar2);
        } catch (ClassNotFoundException unused3) {
            eVar = null;
        }
        if (eVar == null) {
            if ("conscrypt".equals(System.getProperty("okhttp.platform"))) {
                equals = true;
            } else {
                equals = "Conscrypt".equals(Security.getProviders()[0].getName());
            }
            if (!equals || (eVar = b.n()) == null) {
                try {
                    eVar = new c(SSLParameters.class.getMethod("setApplicationProtocols", String[].class), SSLSocket.class.getMethod("getApplicationProtocol", new Class[0]));
                } catch (NoSuchMethodException unused4) {
                    eVar = null;
                }
                if (eVar == null) {
                    try {
                        Class<?> cls = Class.forName("org.eclipse.jetty.alpn.ALPN");
                        dVar = new d(cls.getMethod("put", SSLSocket.class, Class.forName("org.eclipse.jetty.alpn.ALPN$Provider")), cls.getMethod("get", SSLSocket.class), cls.getMethod("remove", SSLSocket.class), Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider"), Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider"));
                    } catch (ClassNotFoundException | NoSuchMethodException unused5) {
                    }
                    if (dVar != null) {
                        eVar = dVar;
                    } else {
                        eVar = new e();
                    }
                }
            }
        }
        f3243a = eVar;
        f3244b = Logger.getLogger(u.class.getName());
    }

    public static ArrayList b(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i6 = 0; i6 < size; i6++) {
            v vVar = (v) list.get(i6);
            if (vVar != v.f1744b) {
                arrayList.add(vVar.f1750a);
            }
        }
        return arrayList;
    }

    public void a(SSLSocket sSLSocket) {
    }

    public a2.a c(X509TrustManager x509TrustManager) {
        return new p5.a(d(x509TrustManager));
    }

    public p5.d d(X509TrustManager x509TrustManager) {
        return new p5.b(x509TrustManager.getAcceptedIssuers());
    }

    public void e(SSLSocketFactory sSLSocketFactory) {
    }

    public void f(SSLSocket sSLSocket, @Nullable String str, List<v> list) {
    }

    public void g(Socket socket, InetSocketAddress inetSocketAddress, int i6) {
        socket.connect(inetSocketAddress, i6);
    }

    public SSLContext h() {
        if ("1.7".equals(System.getProperty("java.specification.version"))) {
            try {
                return SSLContext.getInstance("TLSv1.2");
            } catch (NoSuchAlgorithmException unused) {
            }
        }
        try {
            return SSLContext.getInstance("TLS");
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("No TLS provider", e);
        }
    }

    @Nullable
    public String i(SSLSocket sSLSocket) {
        return null;
    }

    public Object j() {
        if (f3244b.isLoggable(Level.FINE)) {
            return new Throwable("response.body().close()");
        }
        return null;
    }

    public boolean k(String str) {
        return true;
    }

    public void l(int i6, String str, @Nullable Throwable th) {
        Level level;
        if (i6 == 5) {
            level = Level.WARNING;
        } else {
            level = Level.INFO;
        }
        f3244b.log(level, str, th);
    }

    public void m(Object obj, String str) {
        if (obj == null) {
            str = k3.e.e(str, " To see where this was allocated, set the OkHttpClient logger level to FINE: Logger.getLogger(OkHttpClient.class.getName()).setLevel(Level.FINE);");
        }
        l(5, str, (Throwable) obj);
    }

    public final String toString() {
        return getClass().getSimpleName();
    }
}
