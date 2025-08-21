package o;

import androidx.core.app.NotificationCompat;
import com.vungle.ads.internal.ui.AdActivity;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.List;
import okhttp3.Handshake;
import okhttp3.Protocol;
/* loaded from: classes5.dex */
public abstract class a52 {
    public static final b a = new b(null);
    public static final a52 b = new a();

    /* loaded from: classes5.dex */
    public static final class a extends a52 {
    }

    /* loaded from: classes5.dex */
    public static final class b {
        public b() {
        }

        public /* synthetic */ b(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes5.dex */
    public interface c {
        a52 a(ig0 ig0Var);
    }

    public void A(ig0 ig0Var, gk6 gk6Var) {
        cr3.f(ig0Var, NotificationCompat.CATEGORY_CALL);
        cr3.f(gk6Var, "response");
    }

    public void B(ig0 ig0Var, Handshake handshake) {
        cr3.f(ig0Var, NotificationCompat.CATEGORY_CALL);
    }

    public void C(ig0 ig0Var) {
        cr3.f(ig0Var, NotificationCompat.CATEGORY_CALL);
    }

    public void a(ig0 ig0Var, gk6 gk6Var) {
        cr3.f(ig0Var, NotificationCompat.CATEGORY_CALL);
        cr3.f(gk6Var, "cachedResponse");
    }

    public void b(ig0 ig0Var, gk6 gk6Var) {
        cr3.f(ig0Var, NotificationCompat.CATEGORY_CALL);
        cr3.f(gk6Var, "response");
    }

    public void c(ig0 ig0Var) {
        cr3.f(ig0Var, NotificationCompat.CATEGORY_CALL);
    }

    public void d(ig0 ig0Var) {
        cr3.f(ig0Var, NotificationCompat.CATEGORY_CALL);
    }

    public void e(ig0 ig0Var, IOException iOException) {
        cr3.f(ig0Var, NotificationCompat.CATEGORY_CALL);
        cr3.f(iOException, "ioe");
    }

    public void f(ig0 ig0Var) {
        cr3.f(ig0Var, NotificationCompat.CATEGORY_CALL);
    }

    public void g(ig0 ig0Var) {
        cr3.f(ig0Var, NotificationCompat.CATEGORY_CALL);
    }

    public void h(ig0 ig0Var, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol) {
        cr3.f(ig0Var, NotificationCompat.CATEGORY_CALL);
        cr3.f(inetSocketAddress, "inetSocketAddress");
        cr3.f(proxy, "proxy");
    }

    public void i(ig0 ig0Var, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol, IOException iOException) {
        cr3.f(ig0Var, NotificationCompat.CATEGORY_CALL);
        cr3.f(inetSocketAddress, "inetSocketAddress");
        cr3.f(proxy, "proxy");
        cr3.f(iOException, "ioe");
    }

    public void j(ig0 ig0Var, InetSocketAddress inetSocketAddress, Proxy proxy) {
        cr3.f(ig0Var, NotificationCompat.CATEGORY_CALL);
        cr3.f(inetSocketAddress, "inetSocketAddress");
        cr3.f(proxy, "proxy");
    }

    public void k(ig0 ig0Var, n21 n21Var) {
        cr3.f(ig0Var, NotificationCompat.CATEGORY_CALL);
        cr3.f(n21Var, "connection");
    }

    public void l(ig0 ig0Var, n21 n21Var) {
        cr3.f(ig0Var, NotificationCompat.CATEGORY_CALL);
        cr3.f(n21Var, "connection");
    }

    public void m(ig0 ig0Var, String str, List list) {
        cr3.f(ig0Var, NotificationCompat.CATEGORY_CALL);
        cr3.f(str, "domainName");
        cr3.f(list, "inetAddressList");
    }

    public void n(ig0 ig0Var, String str) {
        cr3.f(ig0Var, NotificationCompat.CATEGORY_CALL);
        cr3.f(str, "domainName");
    }

    public void o(ig0 ig0Var, m73 m73Var, List list) {
        cr3.f(ig0Var, NotificationCompat.CATEGORY_CALL);
        cr3.f(m73Var, "url");
        cr3.f(list, "proxies");
    }

    public void p(ig0 ig0Var, m73 m73Var) {
        cr3.f(ig0Var, NotificationCompat.CATEGORY_CALL);
        cr3.f(m73Var, "url");
    }

    public void q(ig0 ig0Var, long j) {
        cr3.f(ig0Var, NotificationCompat.CATEGORY_CALL);
    }

    public void r(ig0 ig0Var) {
        cr3.f(ig0Var, NotificationCompat.CATEGORY_CALL);
    }

    public void s(ig0 ig0Var, IOException iOException) {
        cr3.f(ig0Var, NotificationCompat.CATEGORY_CALL);
        cr3.f(iOException, "ioe");
    }

    public void t(ig0 ig0Var, di6 di6Var) {
        cr3.f(ig0Var, NotificationCompat.CATEGORY_CALL);
        cr3.f(di6Var, AdActivity.REQUEST_KEY_EXTRA);
    }

    public void u(ig0 ig0Var) {
        cr3.f(ig0Var, NotificationCompat.CATEGORY_CALL);
    }

    public void v(ig0 ig0Var, long j) {
        cr3.f(ig0Var, NotificationCompat.CATEGORY_CALL);
    }

    public void w(ig0 ig0Var) {
        cr3.f(ig0Var, NotificationCompat.CATEGORY_CALL);
    }

    public void x(ig0 ig0Var, IOException iOException) {
        cr3.f(ig0Var, NotificationCompat.CATEGORY_CALL);
        cr3.f(iOException, "ioe");
    }

    public void y(ig0 ig0Var, gk6 gk6Var) {
        cr3.f(ig0Var, NotificationCompat.CATEGORY_CALL);
        cr3.f(gk6Var, "response");
    }

    public void z(ig0 ig0Var) {
        cr3.f(ig0Var, NotificationCompat.CATEGORY_CALL);
    }
}
