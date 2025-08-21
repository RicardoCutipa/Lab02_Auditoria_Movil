package com.snaptube.premium.log.network;

import android.os.SystemClock;
import androidx.core.app.NotificationCompat;
import com.vungle.ads.internal.ui.AdActivity;
import com.wandoujia.base.config.GlobalConfig;
import java.io.IOException;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import o.a52;
import o.cr3;
import o.di6;
import o.gk6;
import o.ig0;
import o.n21;
import o.nf1;
import o.z35;
import okhttp3.Handshake;
import okhttp3.Protocol;
import okhttp3.TlsVersion;
/* loaded from: classes4.dex */
public class b extends a52 {
    public static final a i = new a(null);
    public C0416b e;
    public String f;
    public List g;
    public final Map c = new LinkedHashMap();
    public final Map d = new LinkedHashMap();
    public ConcurrentHashMap h = new ConcurrentHashMap();

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* renamed from: com.snaptube.premium.log.network.b$b  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public static final class C0416b {
        public final String a;
        public final String b;
        public final String c;
        public final boolean d;

        public C0416b() {
            this(null, null, null, false, 15, null);
        }

        public final boolean a() {
            return this.d;
        }

        public final String b() {
            return this.a;
        }

        public final String c() {
            return this.c;
        }

        public final String d() {
            return this.b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof C0416b) {
                C0416b c0416b = (C0416b) obj;
                return cr3.a(this.a, c0416b.a) && cr3.a(this.b, c0416b.b) && cr3.a(this.c, c0416b.c) && this.d == c0416b.d;
            }
            return false;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public int hashCode() {
            int hashCode = ((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31;
            boolean z = this.d;
            int i = z;
            if (z != 0) {
                i = 1;
            }
            return hashCode + i;
        }

        public String toString() {
            String str = this.a;
            String str2 = this.b;
            String str3 = this.c;
            boolean z = this.d;
            return "ConnectionInfo(protocol=" + str + ", tlsVersion=" + str2 + ", serverIp=" + str3 + ", ipV6=" + z + ")";
        }

        public C0416b(String str, String str2, String str3, boolean z) {
            cr3.f(str, "protocol");
            cr3.f(str2, "tlsVersion");
            cr3.f(str3, "serverIp");
            this.a = str;
            this.b = str2;
            this.c = str3;
            this.d = z;
        }

        public /* synthetic */ C0416b(String str, String str2, String str3, boolean z, int i, nf1 nf1Var) {
            this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? false : z);
        }
    }

    public final Map D() {
        return this.c;
    }

    public final C0416b E() {
        return this.e;
    }

    public final ConcurrentHashMap F() {
        return this.h;
    }

    public final List G() {
        return this.g;
    }

    public final String H() {
        if (!z35.B(GlobalConfig.getAppContext())) {
            return "NO_NETWORK";
        }
        String p = z35.p(GlobalConfig.getAppContext());
        cr3.e(p, "{\n      NetworkUtil.getN…ig.getAppContext())\n    }");
        return p;
    }

    public final String I() {
        return this.f;
    }

    public final Map J() {
        return this.d;
    }

    public final String K(Throwable th) {
        cr3.f(th, "<this>");
        String simpleName = th.getClass().getSimpleName();
        String message = th.getMessage();
        return simpleName + ": " + message;
    }

    @Override // o.a52
    public void d(ig0 ig0Var) {
        cr3.f(ig0Var, NotificationCompat.CATEGORY_CALL);
    }

    @Override // o.a52
    public void f(ig0 ig0Var) {
        int i2;
        cr3.f(ig0Var, NotificationCompat.CATEGORY_CALL);
        this.c.put("Call", Long.valueOf(SystemClock.elapsedRealtime()));
        Map map = this.d;
        Integer num = (Integer) map.get("Call");
        if (num != null) {
            i2 = num.intValue();
        } else {
            i2 = -1;
        }
        map.put("Call", Integer.valueOf(i2 + 1));
    }

    @Override // o.a52
    public void h(ig0 ig0Var, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol) {
        cr3.f(ig0Var, NotificationCompat.CATEGORY_CALL);
        cr3.f(inetSocketAddress, "inetSocketAddress");
        cr3.f(proxy, "proxy");
        InetAddress address = inetSocketAddress.getAddress();
        if (address != null) {
            this.h.put(address, "ok");
        }
    }

    @Override // o.a52
    public void i(ig0 ig0Var, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol, IOException iOException) {
        String K;
        cr3.f(ig0Var, NotificationCompat.CATEGORY_CALL);
        cr3.f(inetSocketAddress, "inetSocketAddress");
        cr3.f(proxy, "proxy");
        cr3.f(iOException, "ioe");
        InetAddress address = inetSocketAddress.getAddress();
        if (address != null) {
            ConcurrentHashMap concurrentHashMap = this.h;
            Throwable cause = iOException.getCause();
            if (cause == null || (K = K(cause)) == null) {
                K = K(iOException);
            }
            concurrentHashMap.put(address, K);
        }
    }

    @Override // o.a52
    public void j(ig0 ig0Var, InetSocketAddress inetSocketAddress, Proxy proxy) {
        int i2;
        cr3.f(ig0Var, NotificationCompat.CATEGORY_CALL);
        cr3.f(inetSocketAddress, "inetSocketAddress");
        cr3.f(proxy, "proxy");
        this.c.put("Connect", Long.valueOf(SystemClock.elapsedRealtime()));
        Map map = this.d;
        Integer num = (Integer) map.get("Connect");
        if (num != null) {
            i2 = num.intValue();
        } else {
            i2 = -1;
        }
        map.put("Connect", Integer.valueOf(i2 + 1));
    }

    @Override // o.a52
    public void k(ig0 ig0Var, n21 n21Var) {
        int i2;
        TlsVersion tlsVersion;
        String javaName;
        cr3.f(ig0Var, NotificationCompat.CATEGORY_CALL);
        cr3.f(n21Var, "connection");
        this.c.put("ConnectionAcquired", Long.valueOf(SystemClock.elapsedRealtime()));
        Map map = this.d;
        Integer num = (Integer) map.get("ConnectionAcquired");
        if (num != null) {
            i2 = num.intValue();
        } else {
            i2 = -1;
        }
        map.put("ConnectionAcquired", Integer.valueOf(i2 + 1));
        Protocol protocol = n21Var.protocol();
        Handshake handshake = n21Var.handshake();
        String str = null;
        if (handshake != null) {
            tlsVersion = handshake.e();
        } else {
            tlsVersion = null;
        }
        InetAddress inetAddress = n21Var.socket().getInetAddress();
        if (inetAddress != null) {
            str = inetAddress.getHostAddress();
        }
        String str2 = "";
        if (str == null) {
            str = "";
        }
        boolean z = inetAddress instanceof Inet6Address;
        String str3 = (protocol == null || (str3 = protocol.toString()) == null) ? "" : "";
        if (tlsVersion != null && (javaName = tlsVersion.javaName()) != null) {
            str2 = javaName;
        }
        this.e = new C0416b(str3, str2, str, z);
    }

    @Override // o.a52
    public void l(ig0 ig0Var, n21 n21Var) {
        cr3.f(ig0Var, NotificationCompat.CATEGORY_CALL);
        cr3.f(n21Var, "connection");
    }

    @Override // o.a52
    public void m(ig0 ig0Var, String str, List list) {
        cr3.f(ig0Var, NotificationCompat.CATEGORY_CALL);
        cr3.f(str, "domainName");
        cr3.f(list, "inetAddressList");
        this.g = list;
    }

    @Override // o.a52
    public void n(ig0 ig0Var, String str) {
        int i2;
        cr3.f(ig0Var, NotificationCompat.CATEGORY_CALL);
        cr3.f(str, "domainName");
        this.c.put("DNS", Long.valueOf(SystemClock.elapsedRealtime()));
        Map map = this.d;
        Integer num = (Integer) map.get("DNS");
        if (num != null) {
            i2 = num.intValue();
        } else {
            i2 = -1;
        }
        map.put("DNS", Integer.valueOf(i2 + 1));
    }

    @Override // o.a52
    public void q(ig0 ig0Var, long j) {
        cr3.f(ig0Var, NotificationCompat.CATEGORY_CALL);
    }

    @Override // o.a52
    public void r(ig0 ig0Var) {
        int i2;
        cr3.f(ig0Var, NotificationCompat.CATEGORY_CALL);
        this.c.put("RequestBody", Long.valueOf(SystemClock.elapsedRealtime()));
        Map map = this.d;
        Integer num = (Integer) map.get("RequestBody");
        if (num != null) {
            i2 = num.intValue();
        } else {
            i2 = -1;
        }
        map.put("RequestBody", Integer.valueOf(i2 + 1));
    }

    @Override // o.a52
    public void s(ig0 ig0Var, IOException iOException) {
        cr3.f(ig0Var, NotificationCompat.CATEGORY_CALL);
        cr3.f(iOException, "ioe");
    }

    @Override // o.a52
    public void t(ig0 ig0Var, di6 di6Var) {
        cr3.f(ig0Var, NotificationCompat.CATEGORY_CALL);
        cr3.f(di6Var, AdActivity.REQUEST_KEY_EXTRA);
    }

    @Override // o.a52
    public void u(ig0 ig0Var) {
        int i2;
        cr3.f(ig0Var, NotificationCompat.CATEGORY_CALL);
        this.c.put("RequestHeaders", Long.valueOf(SystemClock.elapsedRealtime()));
        Map map = this.d;
        Integer num = (Integer) map.get("RequestHeaders");
        if (num != null) {
            i2 = num.intValue();
        } else {
            i2 = -1;
        }
        map.put("RequestHeaders", Integer.valueOf(i2 + 1));
    }

    @Override // o.a52
    public void v(ig0 ig0Var, long j) {
        cr3.f(ig0Var, NotificationCompat.CATEGORY_CALL);
    }

    @Override // o.a52
    public void w(ig0 ig0Var) {
        int i2;
        cr3.f(ig0Var, NotificationCompat.CATEGORY_CALL);
        this.c.put("ResponseBody", Long.valueOf(SystemClock.elapsedRealtime()));
        Map map = this.d;
        Integer num = (Integer) map.get("ResponseBody");
        if (num != null) {
            i2 = num.intValue();
        } else {
            i2 = -1;
        }
        map.put("ResponseBody", Integer.valueOf(i2 + 1));
    }

    @Override // o.a52
    public void x(ig0 ig0Var, IOException iOException) {
        cr3.f(ig0Var, NotificationCompat.CATEGORY_CALL);
        cr3.f(iOException, "ioe");
    }

    @Override // o.a52
    public void y(ig0 ig0Var, gk6 gk6Var) {
        cr3.f(ig0Var, NotificationCompat.CATEGORY_CALL);
        cr3.f(gk6Var, "response");
        this.f = String.valueOf(gk6Var.f());
    }

    @Override // o.a52
    public void z(ig0 ig0Var) {
        int i2;
        cr3.f(ig0Var, NotificationCompat.CATEGORY_CALL);
        this.c.put("ResponseHeaders", Long.valueOf(SystemClock.elapsedRealtime()));
        Map map = this.d;
        Integer num = (Integer) map.get("ResponseHeaders");
        if (num != null) {
            i2 = num.intValue();
        } else {
            i2 = -1;
        }
        map.put("ResponseHeaders", Integer.valueOf(i2 + 1));
    }
}
