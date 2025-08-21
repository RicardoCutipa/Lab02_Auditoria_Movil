package o;

import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import java.util.Objects;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import o.m73;
import okhttp3.CertificatePinner;
/* loaded from: classes5.dex */
public final class rd {
    public final qo1 a;
    public final SocketFactory b;
    public final SSLSocketFactory c;
    public final HostnameVerifier d;
    public final CertificatePinner e;
    public final fx f;
    public final Proxy g;
    public final ProxySelector h;
    public final m73 i;
    public final List j;
    public final List k;

    public rd(String str, int i, qo1 qo1Var, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, CertificatePinner certificatePinner, fx fxVar, Proxy proxy, List list, List list2, ProxySelector proxySelector) {
        String str2;
        cr3.f(str, "uriHost");
        cr3.f(qo1Var, "dns");
        cr3.f(socketFactory, "socketFactory");
        cr3.f(fxVar, "proxyAuthenticator");
        cr3.f(list, "protocols");
        cr3.f(list2, "connectionSpecs");
        cr3.f(proxySelector, "proxySelector");
        this.a = qo1Var;
        this.b = socketFactory;
        this.c = sSLSocketFactory;
        this.d = hostnameVerifier;
        this.e = certificatePinner;
        this.f = fxVar;
        this.g = proxy;
        this.h = proxySelector;
        m73.a aVar = new m73.a();
        if (sSLSocketFactory != null) {
            str2 = "https";
        } else {
            str2 = "http";
        }
        this.i = aVar.F(str2).r(str).x(i).f();
        this.j = si8.V(list);
        this.k = si8.V(list2);
    }

    public final CertificatePinner a() {
        return this.e;
    }

    public final List b() {
        return this.k;
    }

    public final qo1 c() {
        return this.a;
    }

    public final boolean d(rd rdVar) {
        cr3.f(rdVar, "that");
        if (cr3.a(this.a, rdVar.a) && cr3.a(this.f, rdVar.f) && cr3.a(this.j, rdVar.j) && cr3.a(this.k, rdVar.k) && cr3.a(this.h, rdVar.h) && cr3.a(this.g, rdVar.g) && cr3.a(this.c, rdVar.c) && cr3.a(this.d, rdVar.d) && cr3.a(this.e, rdVar.e) && this.i.o() == rdVar.i.o()) {
            return true;
        }
        return false;
    }

    public final HostnameVerifier e() {
        return this.d;
    }

    public boolean equals(Object obj) {
        if (obj instanceof rd) {
            rd rdVar = (rd) obj;
            if (cr3.a(this.i, rdVar.i) && d(rdVar)) {
                return true;
            }
        }
        return false;
    }

    public final List f() {
        return this.j;
    }

    public final Proxy g() {
        return this.g;
    }

    public final fx h() {
        return this.f;
    }

    public int hashCode() {
        return ((((((((((((((((((527 + this.i.hashCode()) * 31) + this.a.hashCode()) * 31) + this.f.hashCode()) * 31) + this.j.hashCode()) * 31) + this.k.hashCode()) * 31) + this.h.hashCode()) * 31) + Objects.hashCode(this.g)) * 31) + Objects.hashCode(this.c)) * 31) + Objects.hashCode(this.d)) * 31) + Objects.hashCode(this.e);
    }

    public final ProxySelector i() {
        return this.h;
    }

    public final SocketFactory j() {
        return this.b;
    }

    public final SSLSocketFactory k() {
        return this.c;
    }

    public final m73 l() {
        return this.i;
    }

    public String toString() {
        String o2;
        StringBuilder sb = new StringBuilder();
        sb.append("Address{");
        sb.append(this.i.i());
        sb.append(':');
        sb.append(this.i.o());
        sb.append(", ");
        Proxy proxy = this.g;
        if (proxy != null) {
            o2 = cr3.o("proxy=", proxy);
        } else {
            o2 = cr3.o("proxySelector=", this.h);
        }
        sb.append(o2);
        sb.append('}');
        return sb.toString();
    }
}
