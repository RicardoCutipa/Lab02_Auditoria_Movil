package o;

import java.util.List;
import javax.net.ssl.SSLSocket;
/* loaded from: classes5.dex */
public final class ti1 implements qh7 {
    public final a a;
    public qh7 b;

    /* loaded from: classes5.dex */
    public interface a {
        boolean a(SSLSocket sSLSocket);

        qh7 b(SSLSocket sSLSocket);
    }

    public ti1(a aVar) {
        cr3.f(aVar, "socketAdapterFactory");
        this.a = aVar;
    }

    @Override // o.qh7
    public boolean a(SSLSocket sSLSocket) {
        cr3.f(sSLSocket, "sslSocket");
        return this.a.a(sSLSocket);
    }

    @Override // o.qh7
    public String b(SSLSocket sSLSocket) {
        cr3.f(sSLSocket, "sslSocket");
        qh7 d = d(sSLSocket);
        if (d == null) {
            return null;
        }
        return d.b(sSLSocket);
    }

    @Override // o.qh7
    public void c(SSLSocket sSLSocket, String str, List list) {
        cr3.f(sSLSocket, "sslSocket");
        cr3.f(list, "protocols");
        qh7 d = d(sSLSocket);
        if (d != null) {
            d.c(sSLSocket, str, list);
        }
    }

    public final synchronized qh7 d(SSLSocket sSLSocket) {
        try {
            if (this.b == null && this.a.a(sSLSocket)) {
                this.b = this.a.b(sSLSocket);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.b;
    }

    @Override // o.qh7
    public boolean isSupported() {
        return true;
    }
}
