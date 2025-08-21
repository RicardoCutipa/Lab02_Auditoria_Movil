package g5;

import g5.q;
import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
/* compiled from: Address.java */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public final q f1534a;

    /* renamed from: b  reason: collision with root package name */
    public final l f1535b;

    /* renamed from: c  reason: collision with root package name */
    public final SocketFactory f1536c;

    /* renamed from: d  reason: collision with root package name */
    public final b f1537d;
    public final List<v> e;

    /* renamed from: f  reason: collision with root package name */
    public final List<h> f1538f;

    /* renamed from: g  reason: collision with root package name */
    public final ProxySelector f1539g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    public final Proxy f1540h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    public final SSLSocketFactory f1541i;
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    public final HostnameVerifier f1542j;
    @Nullable

    /* renamed from: k  reason: collision with root package name */
    public final e f1543k;

    public a(String str, int i6, l lVar, SocketFactory socketFactory, @Nullable SSLSocketFactory sSLSocketFactory, @Nullable HostnameVerifier hostnameVerifier, @Nullable e eVar, b bVar, @Nullable Proxy proxy, List<v> list, List<h> list2, ProxySelector proxySelector) {
        q.a aVar = new q.a();
        String str2 = sSLSocketFactory != null ? "https" : "http";
        if (str2.equalsIgnoreCase("http")) {
            aVar.f1670a = "http";
        } else if (str2.equalsIgnoreCase("https")) {
            aVar.f1670a = "https";
        } else {
            throw new IllegalArgumentException(k3.e.e("unexpected scheme: ", str2));
        }
        if (str != null) {
            String c6 = h5.c.c(q.k(str, 0, str.length(), false));
            if (c6 != null) {
                aVar.f1673d = c6;
                if (i6 > 0 && i6 <= 65535) {
                    aVar.e = i6;
                    this.f1534a = aVar.a();
                    if (lVar != null) {
                        this.f1535b = lVar;
                        if (socketFactory != null) {
                            this.f1536c = socketFactory;
                            if (bVar != null) {
                                this.f1537d = bVar;
                                if (list != null) {
                                    this.e = h5.c.m(list);
                                    if (list2 != null) {
                                        this.f1538f = h5.c.m(list2);
                                        if (proxySelector != null) {
                                            this.f1539g = proxySelector;
                                            this.f1540h = proxy;
                                            this.f1541i = sSLSocketFactory;
                                            this.f1542j = hostnameVerifier;
                                            this.f1543k = eVar;
                                            return;
                                        }
                                        throw new NullPointerException("proxySelector == null");
                                    }
                                    throw new NullPointerException("connectionSpecs == null");
                                }
                                throw new NullPointerException("protocols == null");
                            }
                            throw new NullPointerException("proxyAuthenticator == null");
                        }
                        throw new NullPointerException("socketFactory == null");
                    }
                    throw new NullPointerException("dns == null");
                }
                throw new IllegalArgumentException("unexpected port: " + i6);
            }
            throw new IllegalArgumentException(k3.e.e("unexpected host: ", str));
        }
        throw new NullPointerException("host == null");
    }

    public final boolean a(a aVar) {
        if (this.f1535b.equals(aVar.f1535b) && this.f1537d.equals(aVar.f1537d) && this.e.equals(aVar.e) && this.f1538f.equals(aVar.f1538f) && this.f1539g.equals(aVar.f1539g) && h5.c.j(this.f1540h, aVar.f1540h) && h5.c.j(this.f1541i, aVar.f1541i) && h5.c.j(this.f1542j, aVar.f1542j) && h5.c.j(this.f1543k, aVar.f1543k) && this.f1534a.e == aVar.f1534a.e) {
            return true;
        }
        return false;
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f1534a.equals(aVar.f1534a) && a(aVar)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        int i7;
        int i8;
        int hashCode = this.f1535b.hashCode();
        int hashCode2 = this.f1537d.hashCode();
        int hashCode3 = this.e.hashCode();
        int hashCode4 = this.f1538f.hashCode();
        int hashCode5 = (this.f1539g.hashCode() + ((hashCode4 + ((hashCode3 + ((hashCode2 + ((hashCode + ((this.f1534a.hashCode() + 527) * 31)) * 31)) * 31)) * 31)) * 31)) * 31;
        Proxy proxy = this.f1540h;
        int i9 = 0;
        if (proxy != null) {
            i6 = proxy.hashCode();
        } else {
            i6 = 0;
        }
        int i10 = (hashCode5 + i6) * 31;
        SSLSocketFactory sSLSocketFactory = this.f1541i;
        if (sSLSocketFactory != null) {
            i7 = sSLSocketFactory.hashCode();
        } else {
            i7 = 0;
        }
        int i11 = (i10 + i7) * 31;
        HostnameVerifier hostnameVerifier = this.f1542j;
        if (hostnameVerifier != null) {
            i8 = hostnameVerifier.hashCode();
        } else {
            i8 = 0;
        }
        int i12 = (i11 + i8) * 31;
        e eVar = this.f1543k;
        if (eVar != null) {
            i9 = eVar.hashCode();
        }
        return i12 + i9;
    }

    public final String toString() {
        StringBuilder c6 = c.b.c("Address{");
        c6.append(this.f1534a.f1665d);
        c6.append(":");
        c6.append(this.f1534a.e);
        if (this.f1540h != null) {
            c6.append(", proxy=");
            c6.append(this.f1540h);
        } else {
            c6.append(", proxySelector=");
            c6.append(this.f1539g);
        }
        c6.append("}");
        return c6.toString();
    }
}
