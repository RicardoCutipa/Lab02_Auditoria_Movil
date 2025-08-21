package o;

import java.net.InetSocketAddress;
import java.net.Proxy;
/* loaded from: classes5.dex */
public final class cm6 {
    public final rd a;
    public final Proxy b;
    public final InetSocketAddress c;

    public cm6(rd rdVar, Proxy proxy, InetSocketAddress inetSocketAddress) {
        cr3.f(rdVar, "address");
        cr3.f(proxy, "proxy");
        cr3.f(inetSocketAddress, "socketAddress");
        this.a = rdVar;
        this.b = proxy;
        this.c = inetSocketAddress;
    }

    public final rd a() {
        return this.a;
    }

    public final Proxy b() {
        return this.b;
    }

    public final boolean c() {
        if (this.a.k() != null && this.b.type() == Proxy.Type.HTTP) {
            return true;
        }
        return false;
    }

    public final InetSocketAddress d() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (obj instanceof cm6) {
            cm6 cm6Var = (cm6) obj;
            if (cr3.a(cm6Var.a, this.a) && cr3.a(cm6Var.b, this.b) && cr3.a(cm6Var.c, this.c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((527 + this.a.hashCode()) * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
    }

    public String toString() {
        return "Route{" + this.c + '}';
    }
}
