package j5;

import com.google.firebase.crashlytics.internal.common.AbstractSpiCall;
import g5.b0;
import g5.e0;
import g5.h;
import g5.m;
import g5.o;
import g5.u;
import g5.v;
import g5.x;
import java.io.IOException;
import java.net.ConnectException;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.Socket;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.Nullable;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import l5.a;
import m5.g;
import m5.p;
import m5.t;
import q5.q;
import q5.r;
/* compiled from: RealConnection.java */
/* loaded from: classes.dex */
public final class c extends g.c {

    /* renamed from: b  reason: collision with root package name */
    public final g5.g f2104b;

    /* renamed from: c  reason: collision with root package name */
    public final e0 f2105c;

    /* renamed from: d  reason: collision with root package name */
    public Socket f2106d;
    public Socket e;

    /* renamed from: f  reason: collision with root package name */
    public o f2107f;

    /* renamed from: g  reason: collision with root package name */
    public v f2108g;

    /* renamed from: h  reason: collision with root package name */
    public g f2109h;

    /* renamed from: i  reason: collision with root package name */
    public r f2110i;

    /* renamed from: j  reason: collision with root package name */
    public q f2111j;

    /* renamed from: k  reason: collision with root package name */
    public boolean f2112k;

    /* renamed from: l  reason: collision with root package name */
    public int f2113l;

    /* renamed from: m  reason: collision with root package name */
    public int f2114m = 1;

    /* renamed from: n  reason: collision with root package name */
    public final ArrayList f2115n = new ArrayList();

    /* renamed from: o  reason: collision with root package name */
    public long f2116o = Long.MAX_VALUE;

    public c(g5.g gVar, e0 e0Var) {
        this.f2104b = gVar;
        this.f2105c = e0Var;
    }

    @Override // m5.g.c
    public final void a(g gVar) {
        int i6;
        synchronized (this.f2104b) {
            try {
                synchronized (gVar) {
                    t tVar = gVar.f2572o;
                    i6 = Integer.MAX_VALUE;
                    if ((tVar.f2651a & 16) != 0) {
                        i6 = tVar.f2652b[4];
                    }
                }
                this.f2114m = i6;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // m5.g.c
    public final void b(p pVar) {
        pVar.c(5);
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00d3 A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c(int r10, int r11, int r12, int r13, boolean r14, g5.m r15) {
        /*
            Method dump skipped, instructions count: 343
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j5.c.c(int, int, int, int, boolean, g5.m):void");
    }

    public final void d(int i6, int i7, m mVar) {
        Socket createSocket;
        e0 e0Var = this.f2105c;
        Proxy proxy = e0Var.f1590b;
        g5.a aVar = e0Var.f1589a;
        if (proxy.type() != Proxy.Type.DIRECT && proxy.type() != Proxy.Type.HTTP) {
            createSocket = new Socket(proxy);
        } else {
            createSocket = aVar.f1536c.createSocket();
        }
        this.f2106d = createSocket;
        InetSocketAddress inetSocketAddress = this.f2105c.f1591c;
        mVar.getClass();
        this.f2106d.setSoTimeout(i7);
        try {
            n5.e.f3243a.g(this.f2106d, this.f2105c.f1591c, i6);
            try {
                this.f2110i = new r(q5.p.b(this.f2106d));
                this.f2111j = new q(q5.p.a(this.f2106d));
            } catch (NullPointerException e) {
                if (!"throw with null exception".equals(e.getMessage())) {
                    return;
                }
                throw new IOException(e);
            }
        } catch (ConnectException e6) {
            StringBuilder c6 = c.b.c("Failed to connect to ");
            c6.append(this.f2105c.f1591c);
            ConnectException connectException = new ConnectException(c6.toString());
            connectException.initCause(e6);
            throw connectException;
        }
    }

    public final void e(int i6, int i7, int i8, m mVar) {
        x.a aVar = new x.a();
        g5.q qVar = this.f2105c.f1589a.f1534a;
        if (qVar != null) {
            aVar.f1763a = qVar;
            aVar.b("CONNECT", null);
            aVar.f1765c.c("Host", h5.c.l(this.f2105c.f1589a.f1534a, true));
            aVar.f1765c.c("Proxy-Connection", "Keep-Alive");
            aVar.f1765c.c(AbstractSpiCall.HEADER_USER_AGENT, "okhttp/3.12.1");
            x a6 = aVar.a();
            b0.a aVar2 = new b0.a();
            aVar2.f1557a = a6;
            aVar2.f1558b = v.f1745c;
            aVar2.f1559c = 407;
            aVar2.f1560d = "Preemptive Authenticate";
            aVar2.f1562g = h5.c.f1849c;
            aVar2.f1566k = -1L;
            aVar2.f1567l = -1L;
            aVar2.f1561f.c("Proxy-Authenticate", "OkHttp-Preemptive");
            aVar2.a();
            this.f2105c.f1589a.f1537d.getClass();
            g5.q qVar2 = a6.f1758a;
            d(i6, i7, mVar);
            String str = "CONNECT " + h5.c.l(qVar2, true) + " HTTP/1.1";
            r rVar = this.f2110i;
            l5.a aVar3 = new l5.a(null, null, rVar, this.f2111j);
            q5.x c6 = rVar.c();
            long j6 = i7;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            c6.g(j6, timeUnit);
            this.f2111j.c().g(i8, timeUnit);
            aVar3.i(a6.f1760c, str);
            aVar3.c();
            b0.a f6 = aVar3.f(false);
            f6.f1557a = a6;
            b0 a7 = f6.a();
            long a8 = k5.e.a(a7);
            if (a8 == -1) {
                a8 = 0;
            }
            a.e g6 = aVar3.g(a8);
            h5.c.r(g6, Integer.MAX_VALUE, timeUnit);
            g6.close();
            int i9 = a7.f1547c;
            if (i9 != 200) {
                if (i9 == 407) {
                    this.f2105c.f1589a.f1537d.getClass();
                    throw new IOException("Failed to authenticate with proxy");
                }
                StringBuilder c7 = c.b.c("Unexpected response code for CONNECT: ");
                c7.append(a7.f1547c);
                throw new IOException(c7.toString());
            } else if (this.f2110i.f4164a.n() && this.f2111j.f4161a.n()) {
                return;
            } else {
                throw new IOException("TLS tunnel buffered too many bytes!");
            }
        }
        throw new NullPointerException("url == null");
    }

    public final void f(b bVar, int i6, m mVar) {
        SSLSocket sSLSocket;
        v vVar = v.f1745c;
        g5.a aVar = this.f2105c.f1589a;
        if (aVar.f1541i == null) {
            List<v> list = aVar.e;
            v vVar2 = v.f1747f;
            if (list.contains(vVar2)) {
                this.e = this.f2106d;
                this.f2108g = vVar2;
                i(i6);
                return;
            }
            this.e = this.f2106d;
            this.f2108g = vVar;
            return;
        }
        mVar.getClass();
        g5.a aVar2 = this.f2105c.f1589a;
        SSLSocketFactory sSLSocketFactory = aVar2.f1541i;
        String str = null;
        try {
            try {
                Socket socket = this.f2106d;
                g5.q qVar = aVar2.f1534a;
                sSLSocket = (SSLSocket) sSLSocketFactory.createSocket(socket, qVar.f1665d, qVar.e, true);
            } catch (Throwable th) {
                th = th;
                sSLSocket = null;
            }
        } catch (AssertionError e) {
            e = e;
        }
        try {
            h a6 = bVar.a(sSLSocket);
            if (a6.f1627b) {
                n5.e.f3243a.f(sSLSocket, aVar2.f1534a.f1665d, aVar2.e);
            }
            sSLSocket.startHandshake();
            SSLSession session = sSLSocket.getSession();
            o a7 = o.a(session);
            if (aVar2.f1542j.verify(aVar2.f1534a.f1665d, session)) {
                aVar2.f1543k.a(aVar2.f1534a.f1665d, a7.f1657c);
                if (a6.f1627b) {
                    str = n5.e.f3243a.i(sSLSocket);
                }
                this.e = sSLSocket;
                this.f2110i = new r(q5.p.b(sSLSocket));
                this.f2111j = new q(q5.p.a(this.e));
                this.f2107f = a7;
                if (str != null) {
                    vVar = v.f(str);
                }
                this.f2108g = vVar;
                n5.e.f3243a.a(sSLSocket);
                if (this.f2108g == v.e) {
                    i(i6);
                    return;
                }
                return;
            }
            X509Certificate x509Certificate = (X509Certificate) a7.f1657c.get(0);
            throw new SSLPeerUnverifiedException("Hostname " + aVar2.f1534a.f1665d + " not verified:\n    certificate: " + g5.e.b(x509Certificate) + "\n    DN: " + x509Certificate.getSubjectDN().getName() + "\n    subjectAltNames: " + p5.c.a(x509Certificate));
        } catch (AssertionError e6) {
            e = e6;
            if (h5.c.p(e)) {
                throw new IOException(e);
            }
            throw e;
        } catch (Throwable th2) {
            th = th2;
            if (sSLSocket != null) {
                n5.e.f3243a.a(sSLSocket);
            }
            h5.c.e(sSLSocket);
            throw th;
        }
    }

    public final boolean g(g5.a aVar, @Nullable e0 e0Var) {
        if (this.f2115n.size() < this.f2114m && !this.f2112k) {
            u.a aVar2 = h5.a.f1845a;
            g5.a aVar3 = this.f2105c.f1589a;
            aVar2.getClass();
            if (!aVar3.a(aVar)) {
                return false;
            }
            if (aVar.f1534a.f1665d.equals(this.f2105c.f1589a.f1534a.f1665d)) {
                return true;
            }
            if (this.f2109h == null || e0Var == null || e0Var.f1590b.type() != Proxy.Type.DIRECT || this.f2105c.f1590b.type() != Proxy.Type.DIRECT || !this.f2105c.f1591c.equals(e0Var.f1591c) || e0Var.f1589a.f1542j != p5.c.f4093a || !j(aVar.f1534a)) {
                return false;
            }
            try {
                aVar.f1543k.a(aVar.f1534a.f1665d, this.f2107f.f1657c);
                return true;
            } catch (SSLPeerUnverifiedException unused) {
            }
        }
        return false;
    }

    public final k5.c h(u uVar, k5.f fVar, f fVar2) {
        if (this.f2109h != null) {
            return new m5.e(uVar, fVar, fVar2, this.f2109h);
        }
        this.e.setSoTimeout(fVar.f2192j);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        this.f2110i.c().g(fVar.f2192j, timeUnit);
        this.f2111j.c().g(fVar.f2193k, timeUnit);
        return new l5.a(uVar, fVar2, this.f2110i, this.f2111j);
    }

    public final void i(int i6) {
        boolean z5;
        int i7;
        this.e.setSoTimeout(0);
        g.b bVar = new g.b();
        Socket socket = this.e;
        String str = this.f2105c.f1589a.f1534a.f1665d;
        r rVar = this.f2110i;
        q qVar = this.f2111j;
        bVar.f2581a = socket;
        bVar.f2582b = str;
        bVar.f2583c = rVar;
        bVar.f2584d = qVar;
        bVar.e = this;
        bVar.f2585f = i6;
        g gVar = new g(bVar);
        this.f2109h = gVar;
        m5.q qVar2 = gVar.f2575r;
        synchronized (qVar2) {
            if (!qVar2.e) {
                if (qVar2.f2639b) {
                    Logger logger = m5.q.f2637g;
                    if (logger.isLoggable(Level.FINE)) {
                        logger.fine(h5.c.k(">> CONNECTION %s", m5.d.f2542a.k()));
                    }
                    qVar2.f2638a.write((byte[]) m5.d.f2542a.f4142a.clone());
                    qVar2.f2638a.flush();
                }
            } else {
                throw new IOException("closed");
            }
        }
        m5.q qVar3 = gVar.f2575r;
        t tVar = gVar.f2571n;
        synchronized (qVar3) {
            if (!qVar3.e) {
                qVar3.u(0, Integer.bitCount(tVar.f2651a) * 6, (byte) 4, (byte) 0);
                for (int i8 = 0; i8 < 10; i8++) {
                    if (((1 << i8) & tVar.f2651a) != 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (z5) {
                        if (i8 == 4) {
                            i7 = 3;
                        } else if (i8 == 7) {
                            i7 = 4;
                        } else {
                            i7 = i8;
                        }
                        qVar3.f2638a.writeShort(i7);
                        qVar3.f2638a.writeInt(tVar.f2652b[i8]);
                    }
                }
                qVar3.f2638a.flush();
            } else {
                throw new IOException("closed");
            }
        }
        int a6 = gVar.f2571n.a();
        if (a6 != 65535) {
            gVar.f2575r.J(0, a6 - 65535);
        }
        new Thread(gVar.f2576s).start();
    }

    public final boolean j(g5.q qVar) {
        int i6 = qVar.e;
        g5.q qVar2 = this.f2105c.f1589a.f1534a;
        if (i6 != qVar2.e) {
            return false;
        }
        if (qVar.f1665d.equals(qVar2.f1665d)) {
            return true;
        }
        o oVar = this.f2107f;
        if (oVar == null || !p5.c.c(qVar.f1665d, (X509Certificate) oVar.f1657c.get(0))) {
            return false;
        }
        return true;
    }

    public final String toString() {
        Object obj;
        StringBuilder c6 = c.b.c("Connection{");
        c6.append(this.f2105c.f1589a.f1534a.f1665d);
        c6.append(":");
        c6.append(this.f2105c.f1589a.f1534a.e);
        c6.append(", proxy=");
        c6.append(this.f2105c.f1590b);
        c6.append(" hostAddress=");
        c6.append(this.f2105c.f1591c);
        c6.append(" cipherSuite=");
        o oVar = this.f2107f;
        if (oVar != null) {
            obj = oVar.f1656b;
        } else {
            obj = "none";
        }
        c6.append(obj);
        c6.append(" protocol=");
        c6.append(this.f2108g);
        c6.append('}');
        return c6.toString();
    }
}
