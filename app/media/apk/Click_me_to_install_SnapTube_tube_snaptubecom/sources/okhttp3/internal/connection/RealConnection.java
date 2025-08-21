package okhttp3.internal.connection;

import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.google.firebase.perf.FirebasePerformance;
import com.snaptube.plugin.HostConfigType;
import java.io.IOException;
import java.net.ConnectException;
import java.net.Proxy;
import java.net.Socket;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import kotlin.text.StringsKt__IndentKt;
import o.a52;
import o.cd6;
import o.ce5;
import o.cm6;
import o.cr3;
import o.cr5;
import o.di6;
import o.ee5;
import o.g62;
import o.gk6;
import o.h62;
import o.ig0;
import o.j63;
import o.l63;
import o.m63;
import o.m73;
import o.n21;
import o.nf1;
import o.o63;
import o.oc6;
import o.oo0;
import o.p21;
import o.p57;
import o.pc6;
import o.q21;
import o.rc6;
import o.rd;
import o.se5;
import o.si8;
import o.td0;
import o.tj0;
import o.tu2;
import o.ud0;
import o.wq7;
import o.wu0;
import o.yy7;
import okhttp3.CertificatePinner;
import okhttp3.Handshake;
import okhttp3.Protocol;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.StreamResetException;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes5.dex */
public final class RealConnection extends l63.c implements n21 {
    public static final a t = new a(null);
    public final pc6 c;
    public final cm6 d;
    public Socket e;
    public Socket f;
    public Handshake g;
    public Protocol h;
    public l63 i;
    public ud0 j;
    public td0 k;
    public boolean l;
    public boolean m;
    public int n;

    /* renamed from: o  reason: collision with root package name */
    public int f697o;
    public int p;
    public int q;
    public final List r;
    public long s;

    /* loaded from: classes5.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes5.dex */
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Proxy.Type.values().length];
            iArr[Proxy.Type.DIRECT.ordinal()] = 1;
            iArr[Proxy.Type.HTTP.ordinal()] = 2;
            a = iArr;
        }
    }

    /* loaded from: classes5.dex */
    public static final class c extends cd6.d {
        public final /* synthetic */ ud0 d;
        public final /* synthetic */ td0 e;
        public final /* synthetic */ g62 f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(ud0 ud0Var, td0 td0Var, g62 g62Var) {
            super(true, ud0Var, td0Var);
            this.d = ud0Var;
            this.e = td0Var;
            this.f = g62Var;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f.a(-1L, true, true, null);
        }
    }

    public RealConnection(pc6 pc6Var, cm6 cm6Var) {
        cr3.f(pc6Var, "connectionPool");
        cr3.f(cm6Var, "route");
        this.c = pc6Var;
        this.d = cm6Var;
        this.q = 1;
        this.r = new ArrayList();
        this.s = Long.MAX_VALUE;
    }

    public final boolean A(List list) {
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            cm6 cm6Var = (cm6) it2.next();
            Proxy.Type type = cm6Var.b().type();
            Proxy.Type type2 = Proxy.Type.DIRECT;
            if (type == type2 && this.d.b().type() == type2 && cr3.a(this.d.d(), cm6Var.d())) {
                return true;
            }
        }
        return false;
    }

    public final void B(long j) {
        this.s = j;
    }

    public final void C(boolean z) {
        this.l = z;
    }

    public final void D(int i) {
        Socket socket = this.f;
        cr3.c(socket);
        ud0 ud0Var = this.j;
        cr3.c(ud0Var);
        td0 td0Var = this.k;
        cr3.c(td0Var);
        socket.setSoTimeout(0);
        l63 a2 = new l63.a(true, yy7.i).s(socket, this.d.a().l().i(), ud0Var, td0Var).k(this).l(i).a();
        this.i = a2;
        this.q = l63.C.a().d();
        l63.Q0(a2, false, null, 3, null);
    }

    public final boolean E(m73 m73Var) {
        Handshake handshake;
        if (si8.h && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST hold lock on " + this);
        }
        m73 l = this.d.a().l();
        if (m73Var.o() != l.o()) {
            return false;
        }
        if (cr3.a(m73Var.i(), l.i())) {
            return true;
        }
        if (this.m || (handshake = this.g) == null) {
            return false;
        }
        cr3.c(handshake);
        if (!e(m73Var, handshake)) {
            return false;
        }
        return true;
    }

    public final synchronized void F(oc6 oc6Var, IOException iOException) {
        try {
            cr3.f(oc6Var, NotificationCompat.CATEGORY_CALL);
            if (iOException instanceof StreamResetException) {
                if (((StreamResetException) iOException).errorCode == ErrorCode.REFUSED_STREAM) {
                    int i = this.p + 1;
                    this.p = i;
                    if (i > 1) {
                        this.l = true;
                        this.n++;
                    }
                } else if (((StreamResetException) iOException).errorCode != ErrorCode.CANCEL || !oc6Var.isCanceled()) {
                    this.l = true;
                    this.n++;
                }
            } else if (!u() || (iOException instanceof ConnectionShutdownException)) {
                this.l = true;
                if (this.f697o == 0) {
                    if (iOException != null) {
                        g(oc6Var.k(), this.d, iOException);
                    }
                    this.n++;
                }
            }
        } finally {
        }
    }

    @Override // o.l63.c
    public synchronized void a(l63 l63Var, p57 p57Var) {
        cr3.f(l63Var, "connection");
        cr3.f(p57Var, "settings");
        this.q = p57Var.d();
    }

    @Override // o.l63.c
    public void b(o63 o63Var) {
        cr3.f(o63Var, "stream");
        o63Var.d(ErrorCode.REFUSED_STREAM, null);
    }

    public final void d() {
        Socket socket = this.e;
        if (socket != null) {
            si8.n(socket);
        }
    }

    public final boolean e(m73 m73Var, Handshake handshake) {
        List d = handshake.d();
        if ((!d.isEmpty()) && ce5.a.e(m73Var.i(), (X509Certificate) d.get(0))) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x009c A[Catch: IOException -> 0x00b7, TRY_LEAVE, TryCatch #0 {IOException -> 0x00b7, blocks: (B:18:0x0094, B:20:0x009c), top: B:66:0x0094 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x014b A[EDGE_INSN: B:72:0x014b->B:61:0x014b ?: BREAK  ] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void f(int r17, int r18, int r19, int r20, boolean r21, o.ig0 r22, o.a52 r23) {
        /*
            Method dump skipped, instructions count: 357
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.connection.RealConnection.f(int, int, int, int, boolean, o.ig0, o.a52):void");
    }

    public final void g(ee5 ee5Var, cm6 cm6Var, IOException iOException) {
        cr3.f(ee5Var, HostConfigType.CLIENT);
        cr3.f(cm6Var, "failedRoute");
        cr3.f(iOException, "failure");
        if (cm6Var.b().type() != Proxy.Type.DIRECT) {
            rd a2 = cm6Var.a();
            a2.i().connectFailed(a2.l().x(), cm6Var.b().address(), iOException);
        }
        ee5Var.t().b(cm6Var);
    }

    public final void h(int i, int i2, ig0 ig0Var, a52 a52Var) {
        int i3;
        Socket createSocket;
        Proxy b2 = this.d.b();
        rd a2 = this.d.a();
        Proxy.Type type = b2.type();
        if (type == null) {
            i3 = -1;
        } else {
            i3 = b.a[type.ordinal()];
        }
        if (i3 != 1 && i3 != 2) {
            createSocket = new Socket(b2);
        } else {
            createSocket = a2.j().createSocket();
            cr3.c(createSocket);
        }
        this.e = createSocket;
        a52Var.j(ig0Var, this.d.d(), b2);
        createSocket.setSoTimeout(i2);
        try {
            cr5.a.g().f(createSocket, this.d.d(), i);
            try {
                this.j = se5.d(se5.m(createSocket));
                this.k = se5.c(se5.i(createSocket));
            } catch (NullPointerException e) {
                if (!cr3.a(e.getMessage(), "throw with null exception")) {
                    return;
                }
                throw new IOException(e);
            }
        } catch (ConnectException e2) {
            ConnectException connectException = new ConnectException(cr3.o("Failed to connect to ", this.d.d()));
            connectException.initCause(e2);
            throw connectException;
        }
    }

    @Override // o.n21
    public Handshake handshake() {
        return this.g;
    }

    public final void i(q21 q21Var) {
        Protocol protocol;
        final rd a2 = this.d.a();
        SSLSocketFactory k = a2.k();
        SSLSocket sSLSocket = null;
        String str = null;
        try {
            cr3.c(k);
            Socket createSocket = k.createSocket(this.e, a2.l().i(), a2.l().o(), true);
            if (createSocket != null) {
                SSLSocket sSLSocket2 = (SSLSocket) createSocket;
                try {
                    p21 a3 = q21Var.a(sSLSocket2);
                    if (a3.h()) {
                        cr5.a.g().e(sSLSocket2, a2.l().i(), a2.f());
                    }
                    sSLSocket2.startHandshake();
                    SSLSession session = sSLSocket2.getSession();
                    Handshake.Companion companion = Handshake.e;
                    cr3.e(session, "sslSocketSession");
                    final Handshake a4 = companion.a(session);
                    HostnameVerifier e = a2.e();
                    cr3.c(e);
                    if (!e.verify(a2.l().i(), session)) {
                        List d = a4.d();
                        if (!d.isEmpty()) {
                            X509Certificate x509Certificate = (X509Certificate) d.get(0);
                            throw new SSLPeerUnverifiedException(StringsKt__IndentKt.h("\n              |Hostname " + a2.l().i() + " not verified:\n              |    certificate: " + CertificatePinner.c.a(x509Certificate) + "\n              |    DN: " + ((Object) x509Certificate.getSubjectDN().getName()) + "\n              |    subjectAltNames: " + ce5.a.a(x509Certificate) + "\n              ", null, 1, null));
                        }
                        throw new SSLPeerUnverifiedException("Hostname " + a2.l().i() + " not verified (no certificates)");
                    }
                    final CertificatePinner a5 = a2.a();
                    cr3.c(a5);
                    this.g = new Handshake(a4.e(), a4.a(), a4.c(), new tu2() { // from class: okhttp3.internal.connection.RealConnection$connectTls$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // o.tu2
                        @NotNull
                        public final List<Certificate> invoke() {
                            tj0 d2 = CertificatePinner.this.d();
                            cr3.c(d2);
                            return d2.a(a4.d(), a2.l().i());
                        }
                    });
                    a5.b(a2.l().i(), new tu2() { // from class: okhttp3.internal.connection.RealConnection$connectTls$2
                        {
                            super(0);
                        }

                        @Override // o.tu2
                        @NotNull
                        public final List<X509Certificate> invoke() {
                            Handshake handshake;
                            handshake = RealConnection.this.g;
                            cr3.c(handshake);
                            List<Certificate> d2 = handshake.d();
                            ArrayList arrayList = new ArrayList(wu0.t(d2, 10));
                            for (Certificate certificate : d2) {
                                arrayList.add((X509Certificate) certificate);
                            }
                            return arrayList;
                        }
                    });
                    if (a3.h()) {
                        str = cr5.a.g().h(sSLSocket2);
                    }
                    this.f = sSLSocket2;
                    this.j = se5.d(se5.m(sSLSocket2));
                    this.k = se5.c(se5.i(sSLSocket2));
                    if (str != null) {
                        protocol = Protocol.Companion.a(str);
                    } else {
                        protocol = Protocol.HTTP_1_1;
                    }
                    this.h = protocol;
                    cr5.a.g().b(sSLSocket2);
                    return;
                } catch (Throwable th) {
                    th = th;
                    sSLSocket = sSLSocket2;
                    if (sSLSocket != null) {
                        cr5.a.g().b(sSLSocket);
                    }
                    if (sSLSocket != null) {
                        si8.n(sSLSocket);
                    }
                    throw th;
                }
            }
            throw new NullPointerException("null cannot be cast to non-null type javax.net.ssl.SSLSocket");
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final void j(int i, int i2, int i3, ig0 ig0Var, a52 a52Var) {
        di6 l = l();
        m73 k = l.k();
        int i4 = 0;
        while (i4 < 21) {
            i4++;
            h(i, i2, ig0Var, a52Var);
            l = k(i2, i3, l, k);
            if (l != null) {
                Socket socket = this.e;
                if (socket != null) {
                    si8.n(socket);
                }
                this.e = null;
                this.k = null;
                this.j = null;
                a52Var.h(ig0Var, this.d.d(), this.d.b(), null);
            } else {
                return;
            }
        }
    }

    public final di6 k(int i, int i2, di6 di6Var, m73 m73Var) {
        String str = "CONNECT " + si8.T(m73Var, true) + " HTTP/1.1";
        while (true) {
            ud0 ud0Var = this.j;
            cr3.c(ud0Var);
            td0 td0Var = this.k;
            cr3.c(td0Var);
            j63 j63Var = new j63(null, this, ud0Var, td0Var);
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            ud0Var.timeout().g(i, timeUnit);
            td0Var.timeout().g(i2, timeUnit);
            j63Var.x(di6Var.f(), str);
            j63Var.finishRequest();
            gk6.a readResponseHeaders = j63Var.readResponseHeaders(false);
            cr3.c(readResponseHeaders);
            gk6 c2 = readResponseHeaders.t(di6Var).c();
            j63Var.w(c2);
            int f = c2.f();
            if (f != 200) {
                if (f == 407) {
                    di6 a2 = this.d.a().h().a(this.d, c2);
                    if (a2 != null) {
                        if (wq7.x("close", gk6.o(c2, "Connection", null, 2, null), true)) {
                            return a2;
                        }
                        di6Var = a2;
                    } else {
                        throw new IOException("Failed to authenticate with proxy");
                    }
                } else {
                    throw new IOException(cr3.o("Unexpected response code for CONNECT: ", Integer.valueOf(c2.f())));
                }
            } else if (ud0Var.A().exhausted() && td0Var.A().exhausted()) {
                return null;
            } else {
                throw new IOException("TLS tunnel buffered too many bytes!");
            }
        }
    }

    public final di6 l() {
        di6 b2 = new di6.a().t(this.d.a().l()).j(FirebasePerformance.HttpMethod.CONNECT, null).h("Host", si8.T(this.d.a().l(), true)).h("Proxy-Connection", "Keep-Alive").h("User-Agent", "okhttp/4.10.0").b();
        di6 a2 = this.d.a().h().a(this.d, new gk6.a().t(b2).q(Protocol.HTTP_1_1).g(TTAdConstant.DOWNLOAD_APP_INFO_CODE).n("Preemptive Authenticate").b(si8.c).u(-1L).r(-1L).k("Proxy-Authenticate", "OkHttp-Preemptive").c());
        if (a2 != null) {
            return a2;
        }
        return b2;
    }

    public final void m(q21 q21Var, int i, ig0 ig0Var, a52 a52Var) {
        if (this.d.a().k() == null) {
            List f = this.d.a().f();
            Protocol protocol = Protocol.H2_PRIOR_KNOWLEDGE;
            if (f.contains(protocol)) {
                this.f = this.e;
                this.h = protocol;
                D(i);
                return;
            }
            this.f = this.e;
            this.h = Protocol.HTTP_1_1;
            return;
        }
        a52Var.C(ig0Var);
        i(q21Var);
        a52Var.B(ig0Var, this.g);
        if (this.h == Protocol.HTTP_2) {
            D(i);
        }
    }

    public final List n() {
        return this.r;
    }

    public final long o() {
        return this.s;
    }

    public final boolean p() {
        return this.l;
    }

    @Override // o.n21
    public Protocol protocol() {
        Protocol protocol = this.h;
        cr3.c(protocol);
        return protocol;
    }

    public final int q() {
        return this.n;
    }

    public final synchronized void r() {
        this.f697o++;
    }

    public final boolean s(rd rdVar, List list) {
        cr3.f(rdVar, "address");
        if (si8.h && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST hold lock on " + this);
        } else if (this.r.size() >= this.q || this.l || !this.d.a().d(rdVar)) {
            return false;
        } else {
            if (cr3.a(rdVar.l().i(), z().a().l().i())) {
                return true;
            }
            if (this.i == null || list == null || !A(list) || rdVar.e() != ce5.a || !E(rdVar.l())) {
                return false;
            }
            try {
                CertificatePinner a2 = rdVar.a();
                cr3.c(a2);
                String i = rdVar.l().i();
                Handshake handshake = handshake();
                cr3.c(handshake);
                a2.a(i, handshake.d());
                return true;
            } catch (SSLPeerUnverifiedException unused) {
                return false;
            }
        }
    }

    @Override // o.n21
    public Socket socket() {
        Socket socket = this.f;
        cr3.c(socket);
        return socket;
    }

    public final boolean t(boolean z) {
        long o2;
        if (si8.h && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST NOT hold lock on " + this);
        }
        long nanoTime = System.nanoTime();
        Socket socket = this.e;
        cr3.c(socket);
        Socket socket2 = this.f;
        cr3.c(socket2);
        ud0 ud0Var = this.j;
        cr3.c(ud0Var);
        if (!socket.isClosed() && !socket2.isClosed() && !socket2.isInputShutdown() && !socket2.isOutputShutdown()) {
            l63 l63Var = this.i;
            if (l63Var != null) {
                return l63Var.B0(nanoTime);
            }
            synchronized (this) {
                o2 = nanoTime - o();
            }
            if (o2 >= 10000000000L && z) {
                return si8.G(socket2, ud0Var);
            }
            return true;
        }
        return false;
    }

    public String toString() {
        oo0 a2;
        StringBuilder sb = new StringBuilder();
        sb.append("Connection{");
        sb.append(this.d.a().l().i());
        sb.append(':');
        sb.append(this.d.a().l().o());
        sb.append(", proxy=");
        sb.append(this.d.b());
        sb.append(" hostAddress=");
        sb.append(this.d.d());
        sb.append(" cipherSuite=");
        Handshake handshake = this.g;
        Object obj = "none";
        if (handshake != null && (a2 = handshake.a()) != null) {
            obj = a2;
        }
        sb.append(obj);
        sb.append(" protocol=");
        sb.append(this.h);
        sb.append('}');
        return sb.toString();
    }

    public final boolean u() {
        if (this.i != null) {
            return true;
        }
        return false;
    }

    public final h62 v(ee5 ee5Var, rc6 rc6Var) {
        cr3.f(ee5Var, HostConfigType.CLIENT);
        cr3.f(rc6Var, "chain");
        Socket socket = this.f;
        cr3.c(socket);
        ud0 ud0Var = this.j;
        cr3.c(ud0Var);
        td0 td0Var = this.k;
        cr3.c(td0Var);
        l63 l63Var = this.i;
        if (l63Var != null) {
            return new m63(ee5Var, this, rc6Var, l63Var);
        }
        socket.setSoTimeout(rc6Var.j());
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        ud0Var.timeout().g(rc6Var.g(), timeUnit);
        td0Var.timeout().g(rc6Var.i(), timeUnit);
        return new j63(ee5Var, this, ud0Var, td0Var);
    }

    public final cd6.d w(g62 g62Var) {
        cr3.f(g62Var, "exchange");
        Socket socket = this.f;
        cr3.c(socket);
        ud0 ud0Var = this.j;
        cr3.c(ud0Var);
        td0 td0Var = this.k;
        cr3.c(td0Var);
        socket.setSoTimeout(0);
        y();
        return new c(ud0Var, td0Var, g62Var);
    }

    public final synchronized void x() {
        this.m = true;
    }

    public final synchronized void y() {
        this.l = true;
    }

    public cm6 z() {
        return this.d;
    }
}
