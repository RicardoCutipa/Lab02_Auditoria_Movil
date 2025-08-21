package o;

import androidx.core.app.NotificationCompat;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.URI;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
/* loaded from: classes5.dex */
public final class fm6 {
    public static final a i = new a(null);
    public final rd a;
    public final em6 b;
    public final ig0 c;
    public final a52 d;
    public List e;
    public int f;
    public List g;
    public final List h;

    /* loaded from: classes5.dex */
    public static final class a {
        public a() {
        }

        public final String a(InetSocketAddress inetSocketAddress) {
            cr3.f(inetSocketAddress, "<this>");
            InetAddress address = inetSocketAddress.getAddress();
            if (address == null) {
                String hostName = inetSocketAddress.getHostName();
                cr3.e(hostName, "hostName");
                return hostName;
            }
            String hostAddress = address.getHostAddress();
            cr3.e(hostAddress, "address.hostAddress");
            return hostAddress;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes5.dex */
    public static final class b {
        public final List a;
        public int b;

        public b(List list) {
            cr3.f(list, "routes");
            this.a = list;
        }

        public final List a() {
            return this.a;
        }

        public final boolean b() {
            if (this.b < this.a.size()) {
                return true;
            }
            return false;
        }

        public final cm6 c() {
            if (b()) {
                List list = this.a;
                int i = this.b;
                this.b = i + 1;
                return (cm6) list.get(i);
            }
            throw new NoSuchElementException();
        }
    }

    public fm6(rd rdVar, em6 em6Var, ig0 ig0Var, a52 a52Var) {
        cr3.f(rdVar, "address");
        cr3.f(em6Var, "routeDatabase");
        cr3.f(ig0Var, NotificationCompat.CATEGORY_CALL);
        cr3.f(a52Var, "eventListener");
        this.a = rdVar;
        this.b = em6Var;
        this.c = ig0Var;
        this.d = a52Var;
        this.e = vu0.j();
        this.g = vu0.j();
        this.h = new ArrayList();
        f(rdVar.l(), rdVar.g());
    }

    public static final List g(Proxy proxy, m73 m73Var, fm6 fm6Var) {
        if (proxy != null) {
            return uu0.d(proxy);
        }
        URI x = m73Var.x();
        if (x.getHost() == null) {
            return si8.w(Proxy.NO_PROXY);
        }
        List<Proxy> select = fm6Var.a.i().select(x);
        if (select != null && !select.isEmpty()) {
            cr3.e(select, "proxiesOrNull");
            return si8.V(select);
        }
        return si8.w(Proxy.NO_PROXY);
    }

    public final boolean a() {
        if (b() || (!this.h.isEmpty())) {
            return true;
        }
        return false;
    }

    public final boolean b() {
        if (this.f < this.e.size()) {
            return true;
        }
        return false;
    }

    public final b c() {
        if (a()) {
            ArrayList arrayList = new ArrayList();
            while (b()) {
                Proxy d = d();
                for (InetSocketAddress inetSocketAddress : this.g) {
                    cm6 cm6Var = new cm6(this.a, d, inetSocketAddress);
                    if (this.b.c(cm6Var)) {
                        this.h.add(cm6Var);
                    } else {
                        arrayList.add(cm6Var);
                    }
                }
                if (!arrayList.isEmpty()) {
                    break;
                }
            }
            if (arrayList.isEmpty()) {
                av0.x(arrayList, this.h);
                this.h.clear();
            }
            return new b(arrayList);
        }
        throw new NoSuchElementException();
    }

    public final Proxy d() {
        if (b()) {
            List list = this.e;
            int i2 = this.f;
            this.f = i2 + 1;
            Proxy proxy = (Proxy) list.get(i2);
            e(proxy);
            return proxy;
        }
        throw new SocketException("No route to " + this.a.l().i() + "; exhausted proxy configurations: " + this.e);
    }

    public final void e(Proxy proxy) {
        String i2;
        int o2;
        ArrayList arrayList = new ArrayList();
        this.g = arrayList;
        if (proxy.type() != Proxy.Type.DIRECT && proxy.type() != Proxy.Type.SOCKS) {
            SocketAddress address = proxy.address();
            if (address instanceof InetSocketAddress) {
                a aVar = i;
                cr3.e(address, "proxyAddress");
                InetSocketAddress inetSocketAddress = (InetSocketAddress) address;
                i2 = aVar.a(inetSocketAddress);
                o2 = inetSocketAddress.getPort();
            } else {
                throw new IllegalArgumentException(cr3.o("Proxy.address() is not an InetSocketAddress: ", address.getClass()).toString());
            }
        } else {
            i2 = this.a.l().i();
            o2 = this.a.l().o();
        }
        if (1 <= o2 && o2 < 65536) {
            if (proxy.type() == Proxy.Type.SOCKS) {
                arrayList.add(InetSocketAddress.createUnresolved(i2, o2));
                return;
            }
            this.d.n(this.c, i2);
            List<InetAddress> lookup = this.a.c().lookup(i2);
            if (!lookup.isEmpty()) {
                this.d.m(this.c, i2, lookup);
                for (InetAddress inetAddress : lookup) {
                    arrayList.add(new InetSocketAddress(inetAddress, o2));
                }
                return;
            }
            throw new UnknownHostException(this.a.c() + " returned no addresses for " + i2);
        }
        throw new SocketException("No route to " + i2 + ':' + o2 + "; port is out of range");
    }

    public final void f(m73 m73Var, Proxy proxy) {
        this.d.p(this.c, m73Var);
        List g = g(proxy, m73Var, this);
        this.e = g;
        this.f = 0;
        this.d.o(this.c, m73Var, g);
    }
}
