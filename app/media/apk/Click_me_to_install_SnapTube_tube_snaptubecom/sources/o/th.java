package o;

import android.os.Build;
import android.security.NetworkSecurityPolicy;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.cert.TrustAnchor;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;
import o.sm7;
/* loaded from: classes5.dex */
public final class th extends cr5 {
    public static final a f = new a(null);
    public static final boolean g;
    public final List d;
    public final yt0 e;

    /* loaded from: classes5.dex */
    public static final class a {
        public a() {
        }

        public final cr5 a() {
            if (b()) {
                return new th();
            }
            return null;
        }

        public final boolean b() {
            return th.g;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes5.dex */
    public static final class b implements p98 {
        public final X509TrustManager a;
        public final Method b;

        public b(X509TrustManager x509TrustManager, Method method) {
            cr3.f(x509TrustManager, "trustManager");
            cr3.f(method, "findByIssuerAndSignatureMethod");
            this.a = x509TrustManager;
            this.b = method;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (cr3.a(this.a, bVar.a) && cr3.a(this.b, bVar.b)) {
                return true;
            }
            return false;
        }

        @Override // o.p98
        public X509Certificate findByIssuerAndSignature(X509Certificate x509Certificate) {
            cr3.f(x509Certificate, "cert");
            try {
                Object invoke = this.b.invoke(this.a, x509Certificate);
                if (invoke != null) {
                    return ((TrustAnchor) invoke).getTrustedCert();
                }
                throw new NullPointerException("null cannot be cast to non-null type java.security.cert.TrustAnchor");
            } catch (IllegalAccessException e) {
                throw new AssertionError("unable to get issues and signature", e);
            } catch (InvocationTargetException unused) {
                return null;
            }
        }

        public int hashCode() {
            return (this.a.hashCode() * 31) + this.b.hashCode();
        }

        public String toString() {
            return "CustomTrustRootIndex(trustManager=" + this.a + ", findByIssuerAndSignatureMethod=" + this.b + ')';
        }
    }

    static {
        boolean z = false;
        if (cr5.a.h() && Build.VERSION.SDK_INT < 30) {
            z = true;
        }
        g = z;
    }

    public th() {
        List n = vu0.n(sm7.a.b(sm7.j, null, 1, null), new ti1(zh.f.d()), new ti1(v21.a.a()), new ti1(kc0.a.a()));
        ArrayList arrayList = new ArrayList();
        for (Object obj : n) {
            if (((qh7) obj).isSupported()) {
                arrayList.add(obj);
            }
        }
        this.d = arrayList;
        this.e = yt0.d.a();
    }

    @Override // o.cr5
    public tj0 c(X509TrustManager x509TrustManager) {
        cr3.f(x509TrustManager, "trustManager");
        ch a2 = ch.d.a(x509TrustManager);
        if (a2 == null) {
            return super.c(x509TrustManager);
        }
        return a2;
    }

    @Override // o.cr5
    public p98 d(X509TrustManager x509TrustManager) {
        cr3.f(x509TrustManager, "trustManager");
        try {
            Method declaredMethod = x509TrustManager.getClass().getDeclaredMethod("findTrustAnchorByIssuerAndSignature", X509Certificate.class);
            declaredMethod.setAccessible(true);
            cr3.e(declaredMethod, "method");
            return new b(x509TrustManager, declaredMethod);
        } catch (NoSuchMethodException unused) {
            return super.d(x509TrustManager);
        }
    }

    @Override // o.cr5
    public void e(SSLSocket sSLSocket, String str, List list) {
        Object obj;
        cr3.f(sSLSocket, "sslSocket");
        cr3.f(list, "protocols");
        Iterator it2 = this.d.iterator();
        while (true) {
            if (it2.hasNext()) {
                obj = it2.next();
                if (((qh7) obj).a(sSLSocket)) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        qh7 qh7Var = (qh7) obj;
        if (qh7Var != null) {
            qh7Var.c(sSLSocket, str, list);
        }
    }

    @Override // o.cr5
    public void f(Socket socket, InetSocketAddress inetSocketAddress, int i) {
        cr3.f(socket, "socket");
        cr3.f(inetSocketAddress, "address");
        try {
            socket.connect(inetSocketAddress, i);
        } catch (ClassCastException e) {
            if (Build.VERSION.SDK_INT == 26) {
                throw new IOException("Exception in connect", e);
            }
            throw e;
        }
    }

    @Override // o.cr5
    public String h(SSLSocket sSLSocket) {
        Object obj;
        cr3.f(sSLSocket, "sslSocket");
        Iterator it2 = this.d.iterator();
        while (true) {
            if (it2.hasNext()) {
                obj = it2.next();
                if (((qh7) obj).a(sSLSocket)) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        qh7 qh7Var = (qh7) obj;
        if (qh7Var == null) {
            return null;
        }
        return qh7Var.b(sSLSocket);
    }

    @Override // o.cr5
    public Object i(String str) {
        cr3.f(str, "closer");
        return this.e.a(str);
    }

    @Override // o.cr5
    public boolean j(String str) {
        NetworkSecurityPolicy networkSecurityPolicy;
        boolean isCleartextTrafficPermitted;
        NetworkSecurityPolicy networkSecurityPolicy2;
        boolean isCleartextTrafficPermitted2;
        cr3.f(str, "hostname");
        int i = Build.VERSION.SDK_INT;
        if (i >= 24) {
            networkSecurityPolicy2 = NetworkSecurityPolicy.getInstance();
            isCleartextTrafficPermitted2 = networkSecurityPolicy2.isCleartextTrafficPermitted(str);
            return isCleartextTrafficPermitted2;
        } else if (i >= 23) {
            networkSecurityPolicy = NetworkSecurityPolicy.getInstance();
            isCleartextTrafficPermitted = networkSecurityPolicy.isCleartextTrafficPermitted();
            return isCleartextTrafficPermitted;
        } else {
            return true;
        }
    }

    @Override // o.cr5
    public void m(String str, Object obj) {
        cr3.f(str, "message");
        if (!this.e.b(obj)) {
            cr5.l(this, str, 5, null, 4, null);
        }
    }
}
