package g5;

import g5.b;
import g5.m;
import java.lang.ref.Reference;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.Socket;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
/* compiled from: OkHttpClient.java */
/* loaded from: classes.dex */
public final class u implements Cloneable {
    public static final List<v> A = h5.c.n(v.e, v.f1745c);
    public static final List<h> B = h5.c.n(h.e, h.f1625f);

    /* renamed from: a  reason: collision with root package name */
    public final k f1694a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    public final Proxy f1695b;

    /* renamed from: c  reason: collision with root package name */
    public final List<v> f1696c;

    /* renamed from: d  reason: collision with root package name */
    public final List<h> f1697d;
    public final List<r> e;

    /* renamed from: f  reason: collision with root package name */
    public final List<r> f1698f;

    /* renamed from: g  reason: collision with root package name */
    public final m.b f1699g;

    /* renamed from: h  reason: collision with root package name */
    public final ProxySelector f1700h;

    /* renamed from: i  reason: collision with root package name */
    public final j f1701i;

    /* renamed from: j  reason: collision with root package name */
    public final SocketFactory f1702j;

    /* renamed from: k  reason: collision with root package name */
    public final SSLSocketFactory f1703k;

    /* renamed from: l  reason: collision with root package name */
    public final a2.a f1704l;

    /* renamed from: m  reason: collision with root package name */
    public final HostnameVerifier f1705m;

    /* renamed from: n  reason: collision with root package name */
    public final e f1706n;

    /* renamed from: o  reason: collision with root package name */
    public final g5.b f1707o;

    /* renamed from: p  reason: collision with root package name */
    public final g5.b f1708p;

    /* renamed from: q  reason: collision with root package name */
    public final g f1709q;

    /* renamed from: r  reason: collision with root package name */
    public final l f1710r;

    /* renamed from: s  reason: collision with root package name */
    public final boolean f1711s;

    /* renamed from: t  reason: collision with root package name */
    public final boolean f1712t;

    /* renamed from: u  reason: collision with root package name */
    public final boolean f1713u;

    /* renamed from: v  reason: collision with root package name */
    public final int f1714v;

    /* renamed from: w  reason: collision with root package name */
    public final int f1715w;

    /* renamed from: x  reason: collision with root package name */
    public final int f1716x;

    /* renamed from: y  reason: collision with root package name */
    public final int f1717y;

    /* renamed from: z  reason: collision with root package name */
    public final int f1718z;

    /* compiled from: OkHttpClient.java */
    /* loaded from: classes.dex */
    public class a extends h5.a {
        public final Socket a(g gVar, g5.a aVar, j5.f fVar) {
            boolean z5;
            Iterator it = gVar.f1622d.iterator();
            while (it.hasNext()) {
                j5.c cVar = (j5.c) it.next();
                if (cVar.g(aVar, null)) {
                    if (cVar.f2109h != null) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (z5 && cVar != fVar.b()) {
                        if (fVar.f2139n == null && fVar.f2135j.f2115n.size() == 1) {
                            Socket c6 = fVar.c(true, false, false);
                            fVar.f2135j = cVar;
                            cVar.f2115n.add((Reference) fVar.f2135j.f2115n.get(0));
                            return c6;
                        }
                        throw new IllegalStateException();
                    }
                }
            }
            return null;
        }

        public final j5.c b(g gVar, g5.a aVar, j5.f fVar, e0 e0Var) {
            Iterator it = gVar.f1622d.iterator();
            while (it.hasNext()) {
                j5.c cVar = (j5.c) it.next();
                if (cVar.g(aVar, e0Var)) {
                    fVar.a(cVar, true);
                    return cVar;
                }
            }
            return null;
        }
    }

    static {
        h5.a.f1845a = new a();
    }

    public u() {
        this(new b());
    }

    public u(b bVar) {
        boolean z5;
        this.f1694a = bVar.f1719a;
        this.f1695b = bVar.f1720b;
        this.f1696c = bVar.f1721c;
        List<h> list = bVar.f1722d;
        this.f1697d = list;
        this.e = h5.c.m(bVar.e);
        this.f1698f = h5.c.m(bVar.f1723f);
        this.f1699g = bVar.f1724g;
        this.f1700h = bVar.f1725h;
        this.f1701i = bVar.f1726i;
        bVar.getClass();
        this.f1702j = bVar.f1727j;
        loop0: while (true) {
            for (h hVar : list) {
                z5 = z5 || hVar.f1626a;
            }
        }
        SSLSocketFactory sSLSocketFactory = bVar.f1728k;
        if (sSLSocketFactory == null && z5) {
            try {
                TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
                trustManagerFactory.init((KeyStore) null);
                TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
                if (trustManagers.length == 1) {
                    TrustManager trustManager = trustManagers[0];
                    if (trustManager instanceof X509TrustManager) {
                        X509TrustManager x509TrustManager = (X509TrustManager) trustManager;
                        try {
                            n5.e eVar = n5.e.f3243a;
                            SSLContext h6 = eVar.h();
                            h6.init(null, new TrustManager[]{x509TrustManager}, null);
                            this.f1703k = h6.getSocketFactory();
                            this.f1704l = eVar.c(x509TrustManager);
                        } catch (GeneralSecurityException e) {
                            throw h5.c.a("No System TLS", e);
                        }
                    }
                }
                throw new IllegalStateException("Unexpected default trust managers:" + Arrays.toString(trustManagers));
            } catch (GeneralSecurityException e6) {
                throw h5.c.a("No System TLS", e6);
            }
        }
        this.f1703k = sSLSocketFactory;
        this.f1704l = bVar.f1729l;
        SSLSocketFactory sSLSocketFactory2 = this.f1703k;
        if (sSLSocketFactory2 != null) {
            n5.e.f3243a.e(sSLSocketFactory2);
        }
        this.f1705m = bVar.f1730m;
        e eVar2 = bVar.f1731n;
        a2.a aVar = this.f1704l;
        this.f1706n = h5.c.j(eVar2.f1588b, aVar) ? eVar2 : new e(eVar2.f1587a, aVar);
        this.f1707o = bVar.f1732o;
        this.f1708p = bVar.f1733p;
        this.f1709q = bVar.f1734q;
        this.f1710r = bVar.f1735r;
        this.f1711s = bVar.f1736s;
        this.f1712t = bVar.f1737t;
        this.f1713u = bVar.f1738u;
        this.f1714v = bVar.f1739v;
        this.f1715w = bVar.f1740w;
        this.f1716x = bVar.f1741x;
        this.f1717y = bVar.f1742y;
        this.f1718z = bVar.f1743z;
        if (!this.e.contains(null)) {
            if (this.f1698f.contains(null)) {
                StringBuilder c6 = c.b.c("Null network interceptor: ");
                c6.append(this.f1698f);
                throw new IllegalStateException(c6.toString());
            }
            return;
        }
        StringBuilder c7 = c.b.c("Null interceptor: ");
        c7.append(this.e);
        throw new IllegalStateException(c7.toString());
    }

    /* compiled from: OkHttpClient.java */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public k f1719a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        public Proxy f1720b;

        /* renamed from: c  reason: collision with root package name */
        public List<v> f1721c;

        /* renamed from: d  reason: collision with root package name */
        public List<h> f1722d;
        public final ArrayList e;

        /* renamed from: f  reason: collision with root package name */
        public final ArrayList f1723f;

        /* renamed from: g  reason: collision with root package name */
        public m.b f1724g;

        /* renamed from: h  reason: collision with root package name */
        public ProxySelector f1725h;

        /* renamed from: i  reason: collision with root package name */
        public j f1726i;

        /* renamed from: j  reason: collision with root package name */
        public SocketFactory f1727j;
        @Nullable

        /* renamed from: k  reason: collision with root package name */
        public SSLSocketFactory f1728k;
        @Nullable

        /* renamed from: l  reason: collision with root package name */
        public a2.a f1729l;

        /* renamed from: m  reason: collision with root package name */
        public HostnameVerifier f1730m;

        /* renamed from: n  reason: collision with root package name */
        public e f1731n;

        /* renamed from: o  reason: collision with root package name */
        public g5.b f1732o;

        /* renamed from: p  reason: collision with root package name */
        public g5.b f1733p;

        /* renamed from: q  reason: collision with root package name */
        public g f1734q;

        /* renamed from: r  reason: collision with root package name */
        public l f1735r;

        /* renamed from: s  reason: collision with root package name */
        public boolean f1736s;

        /* renamed from: t  reason: collision with root package name */
        public boolean f1737t;

        /* renamed from: u  reason: collision with root package name */
        public boolean f1738u;

        /* renamed from: v  reason: collision with root package name */
        public int f1739v;

        /* renamed from: w  reason: collision with root package name */
        public int f1740w;

        /* renamed from: x  reason: collision with root package name */
        public int f1741x;

        /* renamed from: y  reason: collision with root package name */
        public int f1742y;

        /* renamed from: z  reason: collision with root package name */
        public int f1743z;

        public b() {
            this.e = new ArrayList();
            this.f1723f = new ArrayList();
            this.f1719a = new k();
            this.f1721c = u.A;
            this.f1722d = u.B;
            this.f1724g = new n();
            ProxySelector proxySelector = ProxySelector.getDefault();
            this.f1725h = proxySelector;
            if (proxySelector == null) {
                this.f1725h = new o5.a();
            }
            this.f1726i = j.f1646a;
            this.f1727j = SocketFactory.getDefault();
            this.f1730m = p5.c.f4093a;
            this.f1731n = e.f1586c;
            b.a aVar = g5.b.f1544a;
            this.f1732o = aVar;
            this.f1733p = aVar;
            this.f1734q = new g();
            this.f1735r = l.f1652a;
            this.f1736s = true;
            this.f1737t = true;
            this.f1738u = true;
            this.f1739v = 0;
            this.f1740w = 10000;
            this.f1741x = 10000;
            this.f1742y = 10000;
            this.f1743z = 0;
        }

        public b(u uVar) {
            ArrayList arrayList = new ArrayList();
            this.e = arrayList;
            ArrayList arrayList2 = new ArrayList();
            this.f1723f = arrayList2;
            this.f1719a = uVar.f1694a;
            this.f1720b = uVar.f1695b;
            this.f1721c = uVar.f1696c;
            this.f1722d = uVar.f1697d;
            arrayList.addAll(uVar.e);
            arrayList2.addAll(uVar.f1698f);
            this.f1724g = uVar.f1699g;
            this.f1725h = uVar.f1700h;
            this.f1726i = uVar.f1701i;
            uVar.getClass();
            this.f1727j = uVar.f1702j;
            this.f1728k = uVar.f1703k;
            this.f1729l = uVar.f1704l;
            this.f1730m = uVar.f1705m;
            this.f1731n = uVar.f1706n;
            this.f1732o = uVar.f1707o;
            this.f1733p = uVar.f1708p;
            this.f1734q = uVar.f1709q;
            this.f1735r = uVar.f1710r;
            this.f1736s = uVar.f1711s;
            this.f1737t = uVar.f1712t;
            this.f1738u = uVar.f1713u;
            this.f1739v = uVar.f1714v;
            this.f1740w = uVar.f1715w;
            this.f1741x = uVar.f1716x;
            this.f1742y = uVar.f1717y;
            this.f1743z = uVar.f1718z;
        }
    }
}
