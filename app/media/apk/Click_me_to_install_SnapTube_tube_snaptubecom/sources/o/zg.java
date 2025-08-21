package o;

import android.os.Build;
import android.security.NetworkSecurityPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;
/* loaded from: classes5.dex */
public final class zg extends cr5 {
    public static final a e = new a(null);
    public static final boolean f;
    public final List d;

    /* loaded from: classes5.dex */
    public static final class a {
        public a() {
        }

        public final cr5 a() {
            if (b()) {
                return new zg();
            }
            return null;
        }

        public final boolean b() {
            return zg.f;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    static {
        boolean z;
        if (cr5.a.h() && Build.VERSION.SDK_INT >= 29) {
            z = true;
        } else {
            z = false;
        }
        f = z;
    }

    public zg() {
        List n = vu0.n(ah.a.a(), new ti1(zh.f.d()), new ti1(v21.a.a()), new ti1(kc0.a.a()));
        ArrayList arrayList = new ArrayList();
        for (Object obj : n) {
            if (((qh7) obj).isSupported()) {
                arrayList.add(obj);
            }
        }
        this.d = arrayList;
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
    public boolean j(String str) {
        NetworkSecurityPolicy networkSecurityPolicy;
        boolean isCleartextTrafficPermitted;
        cr3.f(str, "hostname");
        networkSecurityPolicy = NetworkSecurityPolicy.getInstance();
        isCleartextTrafficPermitted = networkSecurityPolicy.isCleartextTrafficPermitted(str);
        return isCleartextTrafficPermitted;
    }
}
