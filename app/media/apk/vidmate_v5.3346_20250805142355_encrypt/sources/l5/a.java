package l5;

import g5.b0;
import g5.p;
import g5.q;
import g5.u;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;
import k5.g;
import k5.h;
import q5.j;
import q5.p;
import q5.r;
import q5.v;
import q5.w;
import q5.x;
import r0.i;
/* compiled from: Http1Codec.java */
/* loaded from: classes.dex */
public final class a implements k5.c {

    /* renamed from: a  reason: collision with root package name */
    public final u f2255a;

    /* renamed from: b  reason: collision with root package name */
    public final j5.f f2256b;

    /* renamed from: c  reason: collision with root package name */
    public final q5.f f2257c;

    /* renamed from: d  reason: collision with root package name */
    public final q5.e f2258d;
    public int e = 0;

    /* renamed from: f  reason: collision with root package name */
    public long f2259f = 262144;

    /* compiled from: Http1Codec.java */
    /* renamed from: l5.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public abstract class AbstractC0037a implements w {

        /* renamed from: a  reason: collision with root package name */
        public final j f2260a;

        /* renamed from: b  reason: collision with root package name */
        public boolean f2261b;

        /* renamed from: c  reason: collision with root package name */
        public long f2262c = 0;

        public AbstractC0037a() {
            this.f2260a = new j(a.this.f2257c.c());
        }

        public final void a(IOException iOException, boolean z5) {
            int i6 = a.this.e;
            if (i6 == 6) {
                return;
            }
            if (i6 == 5) {
                j jVar = this.f2260a;
                x xVar = jVar.e;
                jVar.e = x.f4177d;
                xVar.a();
                xVar.b();
                a aVar = a.this;
                aVar.e = 6;
                j5.f fVar = aVar.f2256b;
                if (fVar != null) {
                    fVar.i(!z5, aVar, iOException);
                    return;
                }
                return;
            }
            StringBuilder c6 = c.b.c("state: ");
            c6.append(a.this.e);
            throw new IllegalStateException(c6.toString());
        }

        @Override // q5.w
        public final x c() {
            return this.f2260a;
        }

        @Override // q5.w
        public long p(q5.d dVar, long j6) {
            try {
                long p2 = a.this.f2257c.p(dVar, j6);
                if (p2 > 0) {
                    this.f2262c += p2;
                }
                return p2;
            } catch (IOException e) {
                a(e, false);
                throw e;
            }
        }
    }

    /* compiled from: Http1Codec.java */
    /* loaded from: classes.dex */
    public final class b implements v {

        /* renamed from: a  reason: collision with root package name */
        public final j f2264a;

        /* renamed from: b  reason: collision with root package name */
        public boolean f2265b;

        public b() {
            this.f2264a = new j(a.this.f2258d.c());
        }

        @Override // q5.v
        public final x c() {
            return this.f2264a;
        }

        @Override // q5.v, java.io.Closeable, java.lang.AutoCloseable
        public final synchronized void close() {
            if (this.f2265b) {
                return;
            }
            this.f2265b = true;
            a.this.f2258d.z("0\r\n\r\n");
            a aVar = a.this;
            j jVar = this.f2264a;
            aVar.getClass();
            x xVar = jVar.e;
            jVar.e = x.f4177d;
            xVar.a();
            xVar.b();
            a.this.e = 3;
        }

        @Override // q5.v
        public final void d(q5.d dVar, long j6) {
            if (!this.f2265b) {
                if (j6 == 0) {
                    return;
                }
                a.this.f2258d.j(j6);
                a.this.f2258d.z("\r\n");
                a.this.f2258d.d(dVar, j6);
                a.this.f2258d.z("\r\n");
                return;
            }
            throw new IllegalStateException("closed");
        }

        @Override // q5.v, java.io.Flushable
        public final synchronized void flush() {
            if (this.f2265b) {
                return;
            }
            a.this.f2258d.flush();
        }
    }

    /* compiled from: Http1Codec.java */
    /* loaded from: classes.dex */
    public class c extends AbstractC0037a {
        public final q e;

        /* renamed from: f  reason: collision with root package name */
        public long f2267f;

        /* renamed from: g  reason: collision with root package name */
        public boolean f2268g;

        public c(q qVar) {
            super();
            this.f2267f = -1L;
            this.f2268g = true;
            this.e = qVar;
        }

        @Override // q5.w, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            boolean z5;
            if (this.f2261b) {
                return;
            }
            if (this.f2268g) {
                try {
                    z5 = h5.c.r(this, 100, TimeUnit.MILLISECONDS);
                } catch (IOException unused) {
                    z5 = false;
                }
                if (!z5) {
                    a(null, false);
                }
            }
            this.f2261b = true;
        }

        @Override // l5.a.AbstractC0037a, q5.w
        public final long p(q5.d dVar, long j6) {
            if (j6 >= 0) {
                if (!this.f2261b) {
                    if (!this.f2268g) {
                        return -1L;
                    }
                    long j7 = this.f2267f;
                    if (j7 == 0 || j7 == -1) {
                        if (j7 != -1) {
                            a.this.f2257c.l();
                        }
                        try {
                            this.f2267f = a.this.f2257c.C();
                            String trim = a.this.f2257c.l().trim();
                            if (this.f2267f >= 0 && (trim.isEmpty() || trim.startsWith(";"))) {
                                if (this.f2267f == 0) {
                                    this.f2268g = false;
                                    a aVar = a.this;
                                    k5.e.d(aVar.f2255a.f1701i, this.e, aVar.h());
                                    a(null, true);
                                }
                                if (!this.f2268g) {
                                    return -1L;
                                }
                            } else {
                                throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.f2267f + trim + "\"");
                            }
                        } catch (NumberFormatException e) {
                            throw new ProtocolException(e.getMessage());
                        }
                    }
                    long p2 = super.p(dVar, Math.min(j6, this.f2267f));
                    if (p2 != -1) {
                        this.f2267f -= p2;
                        return p2;
                    }
                    ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                    a(protocolException, false);
                    throw protocolException;
                }
                throw new IllegalStateException("closed");
            }
            throw new IllegalArgumentException(k3.e.d("byteCount < 0: ", j6));
        }
    }

    /* compiled from: Http1Codec.java */
    /* loaded from: classes.dex */
    public final class d implements v {

        /* renamed from: a  reason: collision with root package name */
        public final j f2270a;

        /* renamed from: b  reason: collision with root package name */
        public boolean f2271b;

        /* renamed from: c  reason: collision with root package name */
        public long f2272c;

        public d(long j6) {
            this.f2270a = new j(a.this.f2258d.c());
            this.f2272c = j6;
        }

        @Override // q5.v
        public final x c() {
            return this.f2270a;
        }

        @Override // q5.v, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            if (this.f2271b) {
                return;
            }
            this.f2271b = true;
            if (this.f2272c <= 0) {
                a aVar = a.this;
                j jVar = this.f2270a;
                aVar.getClass();
                x xVar = jVar.e;
                jVar.e = x.f4177d;
                xVar.a();
                xVar.b();
                a.this.e = 3;
                return;
            }
            throw new ProtocolException("unexpected end of stream");
        }

        @Override // q5.v
        public final void d(q5.d dVar, long j6) {
            if (!this.f2271b) {
                long j7 = dVar.f4140b;
                byte[] bArr = h5.c.f1847a;
                if ((j6 | 0) >= 0 && 0 <= j7 && j7 - 0 >= j6) {
                    if (j6 <= this.f2272c) {
                        a.this.f2258d.d(dVar, j6);
                        this.f2272c -= j6;
                        return;
                    }
                    StringBuilder c6 = c.b.c("expected ");
                    c6.append(this.f2272c);
                    c6.append(" bytes but received ");
                    c6.append(j6);
                    throw new ProtocolException(c6.toString());
                }
                throw new ArrayIndexOutOfBoundsException();
            }
            throw new IllegalStateException("closed");
        }

        @Override // q5.v, java.io.Flushable
        public final void flush() {
            if (this.f2271b) {
                return;
            }
            a.this.f2258d.flush();
        }
    }

    /* compiled from: Http1Codec.java */
    /* loaded from: classes.dex */
    public class e extends AbstractC0037a {
        public long e;

        public e(a aVar, long j6) {
            super();
            this.e = j6;
            if (j6 == 0) {
                a(null, true);
            }
        }

        @Override // q5.w, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            boolean z5;
            if (this.f2261b) {
                return;
            }
            if (this.e != 0) {
                try {
                    z5 = h5.c.r(this, 100, TimeUnit.MILLISECONDS);
                } catch (IOException unused) {
                    z5 = false;
                }
                if (!z5) {
                    a(null, false);
                }
            }
            this.f2261b = true;
        }

        @Override // l5.a.AbstractC0037a, q5.w
        public final long p(q5.d dVar, long j6) {
            if (j6 >= 0) {
                if (!this.f2261b) {
                    long j7 = this.e;
                    if (j7 == 0) {
                        return -1L;
                    }
                    long p2 = super.p(dVar, Math.min(j7, j6));
                    if (p2 != -1) {
                        long j8 = this.e - p2;
                        this.e = j8;
                        if (j8 == 0) {
                            a(null, true);
                        }
                        return p2;
                    }
                    ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                    a(protocolException, false);
                    throw protocolException;
                }
                throw new IllegalStateException("closed");
            }
            throw new IllegalArgumentException(k3.e.d("byteCount < 0: ", j6));
        }
    }

    /* compiled from: Http1Codec.java */
    /* loaded from: classes.dex */
    public class f extends AbstractC0037a {
        public boolean e;

        public f(a aVar) {
            super();
        }

        @Override // q5.w, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            if (this.f2261b) {
                return;
            }
            if (!this.e) {
                a(null, false);
            }
            this.f2261b = true;
        }

        @Override // l5.a.AbstractC0037a, q5.w
        public final long p(q5.d dVar, long j6) {
            if (j6 >= 0) {
                if (!this.f2261b) {
                    if (this.e) {
                        return -1L;
                    }
                    long p2 = super.p(dVar, j6);
                    if (p2 == -1) {
                        this.e = true;
                        a(null, true);
                        return -1L;
                    }
                    return p2;
                }
                throw new IllegalStateException("closed");
            }
            throw new IllegalArgumentException(k3.e.d("byteCount < 0: ", j6));
        }
    }

    public a(u uVar, j5.f fVar, q5.f fVar2, q5.e eVar) {
        this.f2255a = uVar;
        this.f2256b = fVar;
        this.f2257c = fVar2;
        this.f2258d = eVar;
    }

    @Override // k5.c
    public final v a(g5.x xVar, long j6) {
        if ("chunked".equalsIgnoreCase(xVar.a("Transfer-Encoding"))) {
            if (this.e == 1) {
                this.e = 2;
                return new b();
            }
            StringBuilder c6 = c.b.c("state: ");
            c6.append(this.e);
            throw new IllegalStateException(c6.toString());
        } else if (j6 != -1) {
            if (this.e == 1) {
                this.e = 2;
                return new d(j6);
            }
            StringBuilder c7 = c.b.c("state: ");
            c7.append(this.e);
            throw new IllegalStateException(c7.toString());
        } else {
            throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
        }
    }

    @Override // k5.c
    public final g b(b0 b0Var) {
        this.f2256b.f2131f.getClass();
        String m6 = b0Var.m("Content-Type");
        if (!k5.e.b(b0Var)) {
            e g6 = g(0L);
            Logger logger = p.f4160a;
            return new g(m6, 0L, new r(g6));
        } else if ("chunked".equalsIgnoreCase(b0Var.m("Transfer-Encoding"))) {
            q qVar = b0Var.f1545a.f1758a;
            if (this.e == 4) {
                this.e = 5;
                c cVar = new c(qVar);
                Logger logger2 = p.f4160a;
                return new g(m6, -1L, new r(cVar));
            }
            StringBuilder c6 = c.b.c("state: ");
            c6.append(this.e);
            throw new IllegalStateException(c6.toString());
        } else {
            long a6 = k5.e.a(b0Var);
            if (a6 != -1) {
                e g7 = g(a6);
                Logger logger3 = p.f4160a;
                return new g(m6, a6, new r(g7));
            } else if (this.e == 4) {
                j5.f fVar = this.f2256b;
                if (fVar != null) {
                    this.e = 5;
                    fVar.f();
                    f fVar2 = new f(this);
                    Logger logger4 = p.f4160a;
                    return new g(m6, -1L, new r(fVar2));
                }
                throw new IllegalStateException("streamAllocation == null");
            } else {
                StringBuilder c7 = c.b.c("state: ");
                c7.append(this.e);
                throw new IllegalStateException(c7.toString());
            }
        }
    }

    @Override // k5.c
    public final void c() {
        this.f2258d.flush();
    }

    @Override // k5.c
    public final void cancel() {
        j5.c b6 = this.f2256b.b();
        if (b6 != null) {
            h5.c.e(b6.f2106d);
        }
    }

    @Override // k5.c
    public final void d() {
        this.f2258d.flush();
    }

    @Override // k5.c
    public final void e(g5.x xVar) {
        boolean z5;
        Proxy.Type type = this.f2256b.b().f2105c.f1590b.type();
        StringBuilder sb = new StringBuilder();
        sb.append(xVar.f1759b);
        sb.append(' ');
        if (!xVar.f1758a.f1662a.equals("https") && type == Proxy.Type.HTTP) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (z5) {
            sb.append(xVar.f1758a);
        } else {
            sb.append(h.a(xVar.f1758a));
        }
        sb.append(" HTTP/1.1");
        i(xVar.f1760c, sb.toString());
    }

    @Override // k5.c
    public final b0.a f(boolean z5) {
        int i6 = this.e;
        if (i6 != 1 && i6 != 3) {
            StringBuilder c6 = c.b.c("state: ");
            c6.append(this.e);
            throw new IllegalStateException(c6.toString());
        }
        try {
            String s6 = this.f2257c.s(this.f2259f);
            this.f2259f -= s6.length();
            i a6 = i.a(s6);
            b0.a aVar = new b0.a();
            aVar.f1558b = (g5.v) a6.f4236c;
            aVar.f1559c = a6.f4235b;
            aVar.f1560d = (String) a6.f4237d;
            aVar.f1561f = h().e();
            if (z5 && a6.f4235b == 100) {
                return null;
            }
            if (a6.f4235b == 100) {
                this.e = 3;
                return aVar;
            }
            this.e = 4;
            return aVar;
        } catch (EOFException e6) {
            StringBuilder c7 = c.b.c("unexpected end of stream on ");
            c7.append(this.f2256b);
            IOException iOException = new IOException(c7.toString());
            iOException.initCause(e6);
            throw iOException;
        }
    }

    public final e g(long j6) {
        if (this.e == 4) {
            this.e = 5;
            return new e(this, j6);
        }
        StringBuilder c6 = c.b.c("state: ");
        c6.append(this.e);
        throw new IllegalStateException(c6.toString());
    }

    public final g5.p h() {
        p.a aVar = new p.a();
        while (true) {
            String s6 = this.f2257c.s(this.f2259f);
            this.f2259f -= s6.length();
            if (s6.length() != 0) {
                h5.a.f1845a.getClass();
                int indexOf = s6.indexOf(":", 1);
                if (indexOf != -1) {
                    aVar.a(s6.substring(0, indexOf), s6.substring(indexOf + 1));
                } else if (s6.startsWith(":")) {
                    aVar.a("", s6.substring(1));
                } else {
                    aVar.a("", s6);
                }
            } else {
                return new g5.p(aVar);
            }
        }
    }

    public final void i(g5.p pVar, String str) {
        if (this.e == 0) {
            this.f2258d.z(str).z("\r\n");
            int length = pVar.f1659a.length / 2;
            for (int i6 = 0; i6 < length; i6++) {
                this.f2258d.z(pVar.d(i6)).z(": ").z(pVar.f(i6)).z("\r\n");
            }
            this.f2258d.z("\r\n");
            this.e = 1;
            return;
        }
        StringBuilder c6 = c.b.c("state: ");
        c6.append(this.e);
        throw new IllegalStateException(c6.toString());
    }
}
