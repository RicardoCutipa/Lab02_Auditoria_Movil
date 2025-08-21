package j5;

import g5.e0;
import g5.g;
import g5.m;
import g5.u;
import g5.w;
import j5.e;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.net.Socket;
import java.net.SocketTimeoutException;
/* compiled from: StreamAllocation.java */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: a  reason: collision with root package name */
    public final g5.a f2127a;

    /* renamed from: b  reason: collision with root package name */
    public e.a f2128b;

    /* renamed from: c  reason: collision with root package name */
    public e0 f2129c;

    /* renamed from: d  reason: collision with root package name */
    public final g f2130d;
    public final g5.d e;

    /* renamed from: f  reason: collision with root package name */
    public final m f2131f;

    /* renamed from: g  reason: collision with root package name */
    public final Object f2132g;

    /* renamed from: h  reason: collision with root package name */
    public final e f2133h;

    /* renamed from: i  reason: collision with root package name */
    public int f2134i;

    /* renamed from: j  reason: collision with root package name */
    public c f2135j;

    /* renamed from: k  reason: collision with root package name */
    public boolean f2136k;

    /* renamed from: l  reason: collision with root package name */
    public boolean f2137l;

    /* renamed from: m  reason: collision with root package name */
    public boolean f2138m;

    /* renamed from: n  reason: collision with root package name */
    public k5.c f2139n;

    /* compiled from: StreamAllocation.java */
    /* loaded from: classes.dex */
    public static final class a extends WeakReference<f> {

        /* renamed from: a  reason: collision with root package name */
        public final Object f2140a;

        public a(f fVar, Object obj) {
            super(fVar);
            this.f2140a = obj;
        }
    }

    public f(g gVar, g5.a aVar, g5.d dVar, m mVar, Object obj) {
        this.f2130d = gVar;
        this.f2127a = aVar;
        this.e = dVar;
        this.f2131f = mVar;
        h5.a.f1845a.getClass();
        this.f2133h = new e(aVar, gVar.e, dVar, mVar);
        this.f2132g = obj;
    }

    public final void a(c cVar, boolean z5) {
        if (this.f2135j == null) {
            this.f2135j = cVar;
            this.f2136k = z5;
            cVar.f2115n.add(new a(this, this.f2132g));
            return;
        }
        throw new IllegalStateException();
    }

    public final synchronized c b() {
        return this.f2135j;
    }

    public final Socket c(boolean z5, boolean z6, boolean z7) {
        Socket socket;
        if (z7) {
            this.f2139n = null;
        }
        boolean z8 = true;
        if (z6) {
            this.f2137l = true;
        }
        c cVar = this.f2135j;
        if (cVar == null) {
            return null;
        }
        if (z5) {
            cVar.f2112k = true;
        }
        if (this.f2139n != null) {
            return null;
        }
        if (!this.f2137l && !cVar.f2112k) {
            return null;
        }
        int size = cVar.f2115n.size();
        for (int i6 = 0; i6 < size; i6++) {
            if (((Reference) cVar.f2115n.get(i6)).get() == this) {
                cVar.f2115n.remove(i6);
                if (this.f2135j.f2115n.isEmpty()) {
                    this.f2135j.f2116o = System.nanoTime();
                    u.a aVar = h5.a.f1845a;
                    g gVar = this.f2130d;
                    c cVar2 = this.f2135j;
                    aVar.getClass();
                    gVar.getClass();
                    if (!cVar2.f2112k && gVar.f1619a != 0) {
                        gVar.notifyAll();
                        z8 = false;
                    } else {
                        gVar.f1622d.remove(cVar2);
                    }
                    if (z8) {
                        socket = this.f2135j.e;
                        this.f2135j = null;
                        return socket;
                    }
                }
                socket = null;
                this.f2135j = null;
                return socket;
            }
        }
        throw new IllegalStateException();
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x006c, code lost:
        if (r0 == false) goto L42;
     */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0243 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final j5.c d(int r17, int r18, int r19, int r20, boolean r21) {
        /*
            Method dump skipped, instructions count: 829
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j5.f.d(int, int, int, int, boolean):j5.c");
    }

    public final c e(int i6, int i7, int i8, int i9, boolean z5, boolean z6) {
        boolean z7;
        while (true) {
            c d2 = d(i6, i7, i8, i9, z5);
            synchronized (this.f2130d) {
                if (d2.f2113l == 0) {
                    return d2;
                }
                boolean z8 = false;
                if (!d2.e.isClosed() && !d2.e.isInputShutdown() && !d2.e.isOutputShutdown()) {
                    m5.g gVar = d2.f2109h;
                    if (gVar != null) {
                        synchronized (gVar) {
                            z7 = gVar.f2564g;
                        }
                        z8 = !z7;
                    } else {
                        if (z6) {
                            try {
                                int soTimeout = d2.e.getSoTimeout();
                                try {
                                    d2.e.setSoTimeout(1);
                                    if (d2.f2110i.n()) {
                                        d2.e.setSoTimeout(soTimeout);
                                    } else {
                                        d2.e.setSoTimeout(soTimeout);
                                    }
                                } catch (Throwable th) {
                                    d2.e.setSoTimeout(soTimeout);
                                    throw th;
                                    break;
                                }
                            } catch (SocketTimeoutException unused) {
                            } catch (IOException unused2) {
                            }
                        }
                        z8 = true;
                    }
                }
                if (!z8) {
                    f();
                } else {
                    return d2;
                }
            }
        }
    }

    public final void f() {
        c cVar;
        Socket c6;
        synchronized (this.f2130d) {
            cVar = this.f2135j;
            c6 = c(true, false, false);
            if (this.f2135j != null) {
                cVar = null;
            }
        }
        h5.c.e(c6);
        if (cVar != null) {
            this.f2131f.getClass();
        }
    }

    public final void g() {
        c cVar;
        Socket c6;
        synchronized (this.f2130d) {
            cVar = this.f2135j;
            c6 = c(false, true, false);
            if (this.f2135j != null) {
                cVar = null;
            }
        }
        h5.c.e(c6);
        if (cVar != null) {
            u.a aVar = h5.a.f1845a;
            g5.d dVar = this.e;
            aVar.getClass();
            if (((w) dVar).f1753c.l()) {
                new InterruptedIOException("timeout");
            }
            this.f2131f.getClass();
            this.f2131f.getClass();
        }
    }

    public final void h(IOException iOException) {
        c cVar;
        boolean z5;
        boolean z6;
        Socket c6;
        synchronized (this.f2130d) {
            try {
                cVar = null;
                if (iOException instanceof m5.u) {
                    int i6 = ((m5.u) iOException).f2653a;
                    if (i6 == 5) {
                        int i7 = this.f2134i + 1;
                        this.f2134i = i7;
                        if (i7 > 1) {
                            this.f2129c = null;
                            z6 = true;
                        }
                        z6 = false;
                    } else {
                        if (i6 != 6) {
                            this.f2129c = null;
                            z6 = true;
                        }
                        z6 = false;
                    }
                } else {
                    c cVar2 = this.f2135j;
                    if (cVar2 != null) {
                        if (cVar2.f2109h != null) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (!z5 || (iOException instanceof m5.a)) {
                            if (cVar2.f2113l == 0) {
                                e0 e0Var = this.f2129c;
                                if (e0Var != null && iOException != null) {
                                    this.f2133h.a(e0Var, iOException);
                                }
                                this.f2129c = null;
                            }
                            z6 = true;
                        }
                    }
                    z6 = false;
                }
                c cVar3 = this.f2135j;
                c6 = c(z6, false, true);
                if (this.f2135j == null && this.f2136k) {
                    cVar = cVar3;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        h5.c.e(c6);
        if (cVar != null) {
            this.f2131f.getClass();
        }
    }

    public final void i(boolean z5, k5.c cVar, IOException iOException) {
        c cVar2;
        Socket c6;
        boolean z6;
        this.f2131f.getClass();
        synchronized (this.f2130d) {
            if (cVar != null) {
                if (cVar == this.f2139n) {
                    if (!z5) {
                        this.f2135j.f2113l++;
                    }
                    cVar2 = this.f2135j;
                    c6 = c(z5, false, true);
                    if (this.f2135j != null) {
                        cVar2 = null;
                    }
                    z6 = this.f2137l;
                }
            }
            throw new IllegalStateException("expected " + this.f2139n + " but was " + cVar);
        }
        h5.c.e(c6);
        if (cVar2 != null) {
            this.f2131f.getClass();
        }
        if (iOException != null) {
            u.a aVar = h5.a.f1845a;
            g5.d dVar = this.e;
            aVar.getClass();
            if (((w) dVar).f1753c.l()) {
                new InterruptedIOException("timeout").initCause(iOException);
            }
            this.f2131f.getClass();
        } else if (z6) {
            u.a aVar2 = h5.a.f1845a;
            g5.d dVar2 = this.e;
            aVar2.getClass();
            if (((w) dVar2).f1753c.l()) {
                new InterruptedIOException("timeout");
            }
            this.f2131f.getClass();
        }
    }

    public final String toString() {
        c b6 = b();
        if (b6 != null) {
            return b6.toString();
        }
        return this.f2127a.toString();
    }
}
