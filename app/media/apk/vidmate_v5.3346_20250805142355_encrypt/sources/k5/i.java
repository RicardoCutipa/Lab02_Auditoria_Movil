package k5;

import g5.a0;
import g5.b0;
import g5.e0;
import g5.m;
import g5.q;
import g5.r;
import g5.u;
import g5.x;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.Proxy;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
/* compiled from: RetryAndFollowUpInterceptor.java */
/* loaded from: classes.dex */
public final class i implements r {

    /* renamed from: a  reason: collision with root package name */
    public final u f2198a;

    /* renamed from: b  reason: collision with root package name */
    public volatile j5.f f2199b;

    /* renamed from: c  reason: collision with root package name */
    public Object f2200c;

    /* renamed from: d  reason: collision with root package name */
    public volatile boolean f2201d;

    public i(u uVar) {
        this.f2198a = uVar;
    }

    public static int e(b0 b0Var, int i6) {
        String m6 = b0Var.m("Retry-After");
        if (m6 == null) {
            return i6;
        }
        if (m6.matches("\\d+")) {
            return Integer.valueOf(m6).intValue();
        }
        return Integer.MAX_VALUE;
    }

    public static boolean f(b0 b0Var, q qVar) {
        q qVar2 = b0Var.f1545a.f1758a;
        if (qVar2.f1665d.equals(qVar.f1665d) && qVar2.e == qVar.e && qVar2.f1662a.equals(qVar.f1662a)) {
            return true;
        }
        return false;
    }

    @Override // g5.r
    public final b0 a(f fVar) {
        boolean z5;
        b0 b6;
        c cVar;
        x xVar = fVar.f2188f;
        g5.d dVar = fVar.f2189g;
        m mVar = fVar.f2190h;
        j5.f fVar2 = new j5.f(this.f2198a.f1709q, b(xVar.f1758a), dVar, mVar, this.f2200c);
        this.f2199b = fVar2;
        b0 b0Var = null;
        int i6 = 0;
        while (!this.f2201d) {
            try {
                try {
                    try {
                        b6 = fVar.b(xVar, fVar2, null, null);
                        if (b0Var != null) {
                            b0.a aVar = new b0.a(b6);
                            b0.a aVar2 = new b0.a(b0Var);
                            aVar2.f1562g = null;
                            b0 a6 = aVar2.a();
                            if (a6.f1550g == null) {
                                aVar.f1565j = a6;
                                b6 = aVar.a();
                            } else {
                                throw new IllegalArgumentException("priorResponse.body != null");
                            }
                        }
                    } catch (IOException e) {
                        if (!(e instanceof m5.a)) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (!d(e, fVar2, z5, xVar)) {
                            throw e;
                        }
                    }
                } catch (j5.d e6) {
                    if (!d(e6.f2118b, fVar2, false, xVar)) {
                        throw e6.f2117a;
                    }
                }
                try {
                    x c6 = c(b6, fVar2.f2129c);
                    if (c6 == null) {
                        fVar2.g();
                        return b6;
                    }
                    h5.c.d(b6.f1550g);
                    int i7 = i6 + 1;
                    if (i7 <= 20) {
                        if (!f(b6, c6.f1758a)) {
                            fVar2.g();
                            fVar2 = new j5.f(this.f2198a.f1709q, b(c6.f1758a), dVar, mVar, this.f2200c);
                            this.f2199b = fVar2;
                        } else {
                            synchronized (fVar2.f2130d) {
                                cVar = fVar2.f2139n;
                            }
                            if (cVar != null) {
                                throw new IllegalStateException("Closing the body of " + b6 + " didn't close its backing stream. Bad interceptor?");
                            }
                        }
                        b0Var = b6;
                        xVar = c6;
                        i6 = i7;
                    } else {
                        fVar2.g();
                        throw new ProtocolException("Too many follow-up requests: " + i7);
                    }
                } catch (IOException e7) {
                    fVar2.g();
                    throw e7;
                }
            } catch (Throwable th) {
                fVar2.h(null);
                fVar2.g();
                throw th;
            }
        }
        fVar2.g();
        throw new IOException("Canceled");
    }

    public final g5.a b(q qVar) {
        SSLSocketFactory sSLSocketFactory;
        HostnameVerifier hostnameVerifier;
        g5.e eVar;
        if (qVar.f1662a.equals("https")) {
            u uVar = this.f2198a;
            SSLSocketFactory sSLSocketFactory2 = uVar.f1703k;
            HostnameVerifier hostnameVerifier2 = uVar.f1705m;
            eVar = uVar.f1706n;
            sSLSocketFactory = sSLSocketFactory2;
            hostnameVerifier = hostnameVerifier2;
        } else {
            sSLSocketFactory = null;
            hostnameVerifier = null;
            eVar = null;
        }
        String str = qVar.f1665d;
        int i6 = qVar.e;
        u uVar2 = this.f2198a;
        return new g5.a(str, i6, uVar2.f1710r, uVar2.f1702j, sSLSocketFactory, hostnameVerifier, eVar, uVar2.f1707o, uVar2.f1695b, uVar2.f1696c, uVar2.f1697d, uVar2.f1700h);
    }

    public final x c(b0 b0Var, e0 e0Var) {
        String m6;
        q.a aVar;
        q qVar;
        Proxy proxy;
        if (b0Var != null) {
            int i6 = b0Var.f1547c;
            String str = b0Var.f1545a.f1759b;
            a0 a0Var = null;
            if (i6 != 307 && i6 != 308) {
                if (i6 != 401) {
                    if (i6 != 503) {
                        if (i6 != 407) {
                            if (i6 != 408) {
                                switch (i6) {
                                    case 300:
                                    case 301:
                                    case 302:
                                    case 303:
                                        break;
                                    default:
                                        return null;
                                }
                            } else if (!this.f2198a.f1713u) {
                                return null;
                            } else {
                                b0 b0Var2 = b0Var.f1553j;
                                if ((b0Var2 != null && b0Var2.f1547c == 408) || e(b0Var, 0) > 0) {
                                    return null;
                                }
                                return b0Var.f1545a;
                            }
                        } else {
                            if (e0Var != null) {
                                proxy = e0Var.f1590b;
                            } else {
                                proxy = this.f2198a.f1695b;
                            }
                            if (proxy.type() == Proxy.Type.HTTP) {
                                this.f2198a.f1707o.getClass();
                                return null;
                            }
                            throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                        }
                    } else {
                        b0 b0Var3 = b0Var.f1553j;
                        if ((b0Var3 != null && b0Var3.f1547c == 503) || e(b0Var, Integer.MAX_VALUE) != 0) {
                            return null;
                        }
                        return b0Var.f1545a;
                    }
                } else {
                    this.f2198a.f1708p.getClass();
                    return null;
                }
            } else if (!str.equals("GET") && !str.equals("HEAD")) {
                return null;
            }
            if (!this.f2198a.f1712t || (m6 = b0Var.m("Location")) == null) {
                return null;
            }
            q qVar2 = b0Var.f1545a.f1758a;
            qVar2.getClass();
            try {
                aVar = new q.a();
                aVar.b(qVar2, m6);
            } catch (IllegalArgumentException unused) {
                aVar = null;
            }
            if (aVar != null) {
                qVar = aVar.a();
            } else {
                qVar = null;
            }
            if (qVar == null) {
                return null;
            }
            if (!qVar.f1662a.equals(b0Var.f1545a.f1758a.f1662a) && !this.f2198a.f1711s) {
                return null;
            }
            x xVar = b0Var.f1545a;
            xVar.getClass();
            x.a aVar2 = new x.a(xVar);
            if (u1.a.v(str)) {
                boolean equals = str.equals("PROPFIND");
                if (!str.equals("PROPFIND")) {
                    aVar2.b("GET", null);
                } else {
                    if (equals) {
                        a0Var = b0Var.f1545a.f1761d;
                    }
                    aVar2.b(str, a0Var);
                }
                if (!equals) {
                    aVar2.c("Transfer-Encoding");
                    aVar2.c("Content-Length");
                    aVar2.c("Content-Type");
                }
            }
            if (!f(b0Var, qVar)) {
                aVar2.c("Authorization");
            }
            aVar2.f1763a = qVar;
            return aVar2.a();
        }
        throw new IllegalStateException();
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0048, code lost:
        if (r3 == false) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:49:0x006f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0070 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean d(java.io.IOException r3, j5.f r4, boolean r5, g5.x r6) {
        /*
            r2 = this;
            r4.h(r3)
            g5.u r6 = r2.f2198a
            boolean r6 = r6.f1713u
            r0 = 0
            if (r6 != 0) goto Lb
            return r0
        Lb:
            boolean r6 = r3 instanceof java.net.ProtocolException
            r1 = 1
            if (r6 == 0) goto L11
            goto L2d
        L11:
            boolean r6 = r3 instanceof java.io.InterruptedIOException
            if (r6 == 0) goto L1c
            boolean r3 = r3 instanceof java.net.SocketTimeoutException
            if (r3 == 0) goto L2d
            if (r5 != 0) goto L2d
            goto L2f
        L1c:
            boolean r5 = r3 instanceof javax.net.ssl.SSLHandshakeException
            if (r5 == 0) goto L29
            java.lang.Throwable r5 = r3.getCause()
            boolean r5 = r5 instanceof java.security.cert.CertificateException
            if (r5 == 0) goto L29
            goto L2d
        L29:
            boolean r3 = r3 instanceof javax.net.ssl.SSLPeerUnverifiedException
            if (r3 == 0) goto L2f
        L2d:
            r3 = 0
            goto L30
        L2f:
            r3 = 1
        L30:
            if (r3 != 0) goto L33
            return r0
        L33:
            g5.e0 r3 = r4.f2129c
            if (r3 != 0) goto L6c
            j5.e$a r3 = r4.f2128b
            if (r3 == 0) goto L4a
            int r5 = r3.f2126b
            java.util.List<g5.e0> r3 = r3.f2125a
            int r3 = r3.size()
            if (r5 >= r3) goto L47
            r3 = 1
            goto L48
        L47:
            r3 = 0
        L48:
            if (r3 != 0) goto L6c
        L4a:
            j5.e r3 = r4.f2133h
            int r4 = r3.e
            java.util.List<java.net.Proxy> r5 = r3.f2122d
            int r5 = r5.size()
            if (r4 >= r5) goto L58
            r4 = 1
            goto L59
        L58:
            r4 = 0
        L59:
            if (r4 != 0) goto L66
            java.util.ArrayList r3 = r3.f2124g
            boolean r3 = r3.isEmpty()
            if (r3 != 0) goto L64
            goto L66
        L64:
            r3 = 0
            goto L67
        L66:
            r3 = 1
        L67:
            if (r3 == 0) goto L6a
            goto L6c
        L6a:
            r3 = 0
            goto L6d
        L6c:
            r3 = 1
        L6d:
            if (r3 != 0) goto L70
            return r0
        L70:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: k5.i.d(java.io.IOException, j5.f, boolean, g5.x):boolean");
    }
}
