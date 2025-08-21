package o;

import java.net.Authenticator;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.PasswordAuthentication;
import java.net.Proxy;
import java.net.SocketAddress;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
/* loaded from: classes5.dex */
public final class xs3 implements fx {
    public final qo1 d;

    /* loaded from: classes5.dex */
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Proxy.Type.values().length];
            iArr[Proxy.Type.DIRECT.ordinal()] = 1;
            a = iArr;
        }
    }

    public xs3() {
        this(null, 1, null);
    }

    @Override // o.fx
    public di6 a(cm6 cm6Var, gk6 gk6Var) {
        boolean z;
        Proxy b;
        rd a2;
        qo1 c;
        PasswordAuthentication requestPasswordAuthentication;
        String str;
        cr3.f(gk6Var, "response");
        List<xj0> d = gk6Var.d();
        di6 Z = gk6Var.Z();
        m73 k = Z.k();
        if (gk6Var.f() == 407) {
            z = true;
        } else {
            z = false;
        }
        if (cm6Var == null) {
            b = null;
        } else {
            b = cm6Var.b();
        }
        if (b == null) {
            b = Proxy.NO_PROXY;
        }
        for (xj0 xj0Var : d) {
            if (wq7.x("Basic", xj0Var.c(), true)) {
                if (cm6Var == null || (a2 = cm6Var.a()) == null) {
                    c = null;
                } else {
                    c = a2.c();
                }
                if (c == null) {
                    c = this.d;
                }
                if (z) {
                    SocketAddress address = b.address();
                    if (address != null) {
                        InetSocketAddress inetSocketAddress = (InetSocketAddress) address;
                        String hostName = inetSocketAddress.getHostName();
                        cr3.e(b, "proxy");
                        requestPasswordAuthentication = Authenticator.requestPasswordAuthentication(hostName, b(b, k, c), inetSocketAddress.getPort(), k.w(), xj0Var.b(), xj0Var.c(), k.y(), Authenticator.RequestorType.PROXY);
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type java.net.InetSocketAddress");
                    }
                } else {
                    String i = k.i();
                    cr3.e(b, "proxy");
                    requestPasswordAuthentication = Authenticator.requestPasswordAuthentication(i, b(b, k, c), k.o(), k.w(), xj0Var.b(), xj0Var.c(), k.y(), Authenticator.RequestorType.SERVER);
                }
                if (requestPasswordAuthentication != null) {
                    if (z) {
                        str = "Proxy-Authorization";
                    } else {
                        str = "Authorization";
                    }
                    String userName = requestPasswordAuthentication.getUserName();
                    cr3.e(userName, "auth.userName");
                    char[] password = requestPasswordAuthentication.getPassword();
                    cr3.e(password, "auth.password");
                    return Z.i().h(str, y71.a(userName, new String(password), xj0Var.a())).b();
                }
            }
        }
        return null;
    }

    public final InetAddress b(Proxy proxy, m73 m73Var, qo1 qo1Var) {
        int i;
        Proxy.Type type = proxy.type();
        if (type == null) {
            i = -1;
        } else {
            i = a.a[type.ordinal()];
        }
        if (i == 1) {
            return (InetAddress) CollectionsKt___CollectionsKt.X(qo1Var.lookup(m73Var.i()));
        }
        SocketAddress address = proxy.address();
        if (address != null) {
            InetAddress address2 = ((InetSocketAddress) address).getAddress();
            cr3.e(address2, "address() as InetSocketAddress).address");
            return address2;
        }
        throw new NullPointerException("null cannot be cast to non-null type java.net.InetSocketAddress");
    }

    public xs3(qo1 qo1Var) {
        cr3.f(qo1Var, "defaultDns");
        this.d = qo1Var;
    }

    public /* synthetic */ xs3(qo1 qo1Var, int i, nf1 nf1Var) {
        this((i & 1) != 0 ? qo1.b : qo1Var);
    }
}
