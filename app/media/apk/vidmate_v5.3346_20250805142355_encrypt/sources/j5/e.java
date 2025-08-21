package j5;

import g5.e0;
import g5.m;
import g5.q;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.ProxySelector;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import s0.h;
/* compiled from: RouteSelector.java */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    public final g5.a f2119a;

    /* renamed from: b  reason: collision with root package name */
    public final h f2120b;

    /* renamed from: c  reason: collision with root package name */
    public final m f2121c;

    /* renamed from: d  reason: collision with root package name */
    public List<Proxy> f2122d;
    public int e;

    /* renamed from: f  reason: collision with root package name */
    public List<InetSocketAddress> f2123f = Collections.emptyList();

    /* renamed from: g  reason: collision with root package name */
    public final ArrayList f2124g = new ArrayList();

    /* compiled from: RouteSelector.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final List<e0> f2125a;

        /* renamed from: b  reason: collision with root package name */
        public int f2126b = 0;

        public a(ArrayList arrayList) {
            this.f2125a = arrayList;
        }
    }

    public e(g5.a aVar, h hVar, g5.d dVar, m mVar) {
        List<Proxy> n6;
        this.f2122d = Collections.emptyList();
        this.f2119a = aVar;
        this.f2120b = hVar;
        this.f2121c = mVar;
        q qVar = aVar.f1534a;
        Proxy proxy = aVar.f1540h;
        if (proxy != null) {
            this.f2122d = Collections.singletonList(proxy);
        } else {
            List<Proxy> select = aVar.f1539g.select(qVar.o());
            if (select != null && !select.isEmpty()) {
                n6 = h5.c.m(select);
            } else {
                n6 = h5.c.n(Proxy.NO_PROXY);
            }
            this.f2122d = n6;
        }
        this.e = 0;
    }

    public final void a(e0 e0Var, IOException iOException) {
        g5.a aVar;
        ProxySelector proxySelector;
        if (e0Var.f1590b.type() != Proxy.Type.DIRECT && (proxySelector = (aVar = this.f2119a).f1539g) != null) {
            proxySelector.connectFailed(aVar.f1534a.o(), e0Var.f1590b.address(), iOException);
        }
        h hVar = this.f2120b;
        synchronized (hVar) {
            ((Set) hVar.f4346b).add(e0Var);
        }
    }
}
