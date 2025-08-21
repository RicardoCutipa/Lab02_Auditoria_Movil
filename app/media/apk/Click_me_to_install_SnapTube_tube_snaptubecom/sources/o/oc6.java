package o;

import androidx.core.app.NotificationCompat;
import com.snaptube.plugin.HostConfigType;
import com.vungle.ads.internal.ui.AdActivity;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.net.Socket;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import net.pubnative.mediation.insights.model.PubnativeInsightCrashModel;
import okhttp3.CertificatePinner;
import okhttp3.internal.connection.RealConnection;
/* loaded from: classes5.dex */
public final class oc6 implements ig0 {
    public final ee5 a;
    public final di6 b;
    public final boolean c;
    public final pc6 d;
    public final a52 e;
    public final c f;
    public final AtomicBoolean g;
    public Object h;
    public i62 i;
    public RealConnection j;
    public boolean k;
    public g62 l;
    public boolean m;
    public boolean n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f618o;
    public volatile boolean p;
    public volatile g62 q;
    public volatile RealConnection r;

    /* loaded from: classes5.dex */
    public final class a implements Runnable {
        public final kg0 a;
        public volatile AtomicInteger b;
        public final /* synthetic */ oc6 c;

        public a(oc6 oc6Var, kg0 kg0Var) {
            cr3.f(oc6Var, "this$0");
            cr3.f(kg0Var, "responseCallback");
            this.c = oc6Var;
            this.a = kg0Var;
            this.b = new AtomicInteger(0);
        }

        public final void a(ExecutorService executorService) {
            cr3.f(executorService, "executorService");
            ln1 o2 = this.c.k().o();
            if (si8.h && Thread.holdsLock(o2)) {
                throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST NOT hold lock on " + o2);
            }
            try {
                try {
                    executorService.execute(this);
                } catch (RejectedExecutionException e) {
                    InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
                    interruptedIOException.initCause(e);
                    this.c.t(interruptedIOException);
                    this.a.onFailure(this.c, interruptedIOException);
                    this.c.k().o().f(this);
                }
            } catch (Throwable th) {
                this.c.k().o().f(this);
                throw th;
            }
        }

        public final oc6 b() {
            return this.c;
        }

        public final AtomicInteger c() {
            return this.b;
        }

        public final String d() {
            return this.c.p().k().i();
        }

        public final void e(a aVar) {
            cr3.f(aVar, "other");
            this.b = aVar.b;
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable th;
            boolean z;
            IOException e;
            ee5 k;
            cr3.o("OkHttp ", this.c.u());
            oc6 oc6Var = this.c;
            Thread.currentThread().getName();
            oc6Var.f.t();
            try {
                try {
                    z = true;
                    try {
                        this.a.onResponse(oc6Var, oc6Var.q());
                        k = oc6Var.k();
                    } catch (IOException e2) {
                        e = e2;
                        if (z) {
                            cr5.a.g().k(cr3.o("Callback failure for ", oc6Var.B()), 4, e);
                        } else {
                            this.a.onFailure(oc6Var, e);
                        }
                        k = oc6Var.k();
                        k.o().f(this);
                    } catch (Throwable th2) {
                        th = th2;
                        oc6Var.cancel();
                        if (!z) {
                            IOException iOException = new IOException(cr3.o("canceled due to ", th));
                            f62.a(iOException, th);
                            this.a.onFailure(oc6Var, iOException);
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    oc6Var.k().o().f(this);
                    throw th3;
                }
            } catch (IOException e3) {
                e = e3;
                z = false;
            } catch (Throwable th4) {
                th = th4;
                z = false;
            }
            k.o().f(this);
        }
    }

    /* loaded from: classes5.dex */
    public static final class b extends WeakReference {
        public final Object a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(oc6 oc6Var, Object obj) {
            super(oc6Var);
            cr3.f(oc6Var, "referent");
            this.a = obj;
        }

        public final Object a() {
            return this.a;
        }
    }

    /* loaded from: classes5.dex */
    public static final class c extends av {
        public c() {
        }

        @Override // o.av
        public void z() {
            oc6.this.cancel();
        }
    }

    public oc6(ee5 ee5Var, di6 di6Var, boolean z) {
        cr3.f(ee5Var, HostConfigType.CLIENT);
        cr3.f(di6Var, "originalRequest");
        this.a = ee5Var;
        this.b = di6Var;
        this.c = z;
        this.d = ee5Var.l().a();
        this.e = ee5Var.q().a(this);
        c cVar = new c();
        cVar.g(k().h(), TimeUnit.MILLISECONDS);
        this.f = cVar;
        this.g = new AtomicBoolean();
        this.f618o = true;
    }

    public final IOException A(IOException iOException) {
        if (this.k) {
            return iOException;
        }
        if (!this.f.u()) {
            return iOException;
        }
        InterruptedIOException interruptedIOException = new InterruptedIOException(PubnativeInsightCrashModel.ERROR_TIMEOUT);
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    public final String B() {
        String str;
        String str2;
        StringBuilder sb = new StringBuilder();
        if (isCanceled()) {
            str = "canceled ";
        } else {
            str = "";
        }
        sb.append(str);
        if (this.c) {
            str2 = "web socket";
        } else {
            str2 = NotificationCompat.CATEGORY_CALL;
        }
        sb.append(str2);
        sb.append(" to ");
        sb.append(u());
        return sb.toString();
    }

    public final void c(RealConnection realConnection) {
        cr3.f(realConnection, "connection");
        if (si8.h && !Thread.holdsLock(realConnection)) {
            throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST hold lock on " + realConnection);
        } else if (this.j == null) {
            this.j = realConnection;
            realConnection.n().add(new b(this, this.h));
        } else {
            throw new IllegalStateException("Check failed.".toString());
        }
    }

    @Override // o.ig0
    public void cancel() {
        if (this.p) {
            return;
        }
        this.p = true;
        g62 g62Var = this.q;
        if (g62Var != null) {
            g62Var.b();
        }
        RealConnection realConnection = this.r;
        if (realConnection != null) {
            realConnection.d();
        }
        this.e.g(this);
    }

    @Override // o.ig0
    public void d(kg0 kg0Var) {
        cr3.f(kg0Var, "responseCallback");
        if (this.g.compareAndSet(false, true)) {
            f();
            this.a.o().a(new a(this, kg0Var));
            return;
        }
        throw new IllegalStateException("Already Executed".toString());
    }

    public final IOException e(IOException iOException) {
        Socket v;
        boolean z = si8.h;
        if (z && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST NOT hold lock on " + this);
        }
        RealConnection realConnection = this.j;
        if (realConnection != null) {
            if (z && Thread.holdsLock(realConnection)) {
                throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST NOT hold lock on " + realConnection);
            }
            synchronized (realConnection) {
                v = v();
            }
            if (this.j == null) {
                if (v != null) {
                    si8.n(v);
                }
                this.e.l(this, realConnection);
            } else if (v != null) {
                throw new IllegalStateException("Check failed.".toString());
            }
        }
        IOException A = A(iOException);
        if (iOException != null) {
            a52 a52Var = this.e;
            cr3.c(A);
            a52Var.e(this, A);
        } else {
            this.e.d(this);
        }
        return A;
    }

    @Override // o.ig0
    public gk6 execute() {
        if (this.g.compareAndSet(false, true)) {
            this.f.t();
            f();
            try {
                this.a.o().b(this);
                return q();
            } finally {
                this.a.o().g(this);
            }
        }
        throw new IllegalStateException("Already Executed".toString());
    }

    public final void f() {
        this.h = cr5.a.g().i("response.body().close()");
        this.e.f(this);
    }

    /* renamed from: g */
    public oc6 clone() {
        return new oc6(this.a, this.b, this.c);
    }

    public final rd h(m73 m73Var) {
        SSLSocketFactory sSLSocketFactory;
        HostnameVerifier hostnameVerifier;
        CertificatePinner certificatePinner;
        if (m73Var.j()) {
            sSLSocketFactory = this.a.I();
            hostnameVerifier = this.a.u();
            certificatePinner = this.a.j();
        } else {
            sSLSocketFactory = null;
            hostnameVerifier = null;
            certificatePinner = null;
        }
        return new rd(m73Var.i(), m73Var.o(), this.a.p(), this.a.H(), sSLSocketFactory, hostnameVerifier, certificatePinner, this.a.D(), this.a.C(), this.a.B(), this.a.m(), this.a.E());
    }

    public final void i(di6 di6Var, boolean z) {
        cr3.f(di6Var, AdActivity.REQUEST_KEY_EXTRA);
        if (this.l == null) {
            synchronized (this) {
                if (!this.n) {
                    if (!this.m) {
                        dd8 dd8Var = dd8.a;
                    } else {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                } else {
                    throw new IllegalStateException("cannot make a new request because the previous response is still open: please call response.close()".toString());
                }
            }
            if (z) {
                this.i = new i62(this.d, h(di6Var.k()), this, this.e);
                return;
            }
            return;
        }
        throw new IllegalStateException("Check failed.".toString());
    }

    @Override // o.ig0
    public boolean isCanceled() {
        return this.p;
    }

    public final void j(boolean z) {
        g62 g62Var;
        synchronized (this) {
            if (this.f618o) {
                dd8 dd8Var = dd8.a;
            } else {
                throw new IllegalStateException("released".toString());
            }
        }
        if (z && (g62Var = this.q) != null) {
            g62Var.d();
        }
        this.l = null;
    }

    public final ee5 k() {
        return this.a;
    }

    public final RealConnection l() {
        return this.j;
    }

    public final a52 m() {
        return this.e;
    }

    public final boolean n() {
        return this.c;
    }

    public final g62 o() {
        return this.l;
    }

    public final di6 p() {
        return this.b;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final o.gk6 q() {
        /*
            r10 = this;
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            o.ee5 r0 = r10.a
            java.util.List r0 = r0.v()
            o.av0.x(r2, r0)
            o.bl6 r0 = new o.bl6
            o.ee5 r1 = r10.a
            r0.<init>(r1)
            r2.add(r0)
            o.sc0 r0 = new o.sc0
            o.ee5 r1 = r10.a
            o.q51 r1 = r1.n()
            r0.<init>(r1)
            r2.add(r0)
            o.mf0 r0 = new o.mf0
            o.ee5 r1 = r10.a
            o.ef0 r1 = r1.g()
            r0.<init>(r1)
            r2.add(r0)
            o.k21 r0 = o.k21.a
            r2.add(r0)
            boolean r0 = r10.c
            if (r0 != 0) goto L46
            o.ee5 r0 = r10.a
            java.util.List r0 = r0.x()
            o.av0.x(r2, r0)
        L46:
            o.jg0 r0 = new o.jg0
            boolean r1 = r10.c
            r0.<init>(r1)
            r2.add(r0)
            o.rc6 r9 = new o.rc6
            o.di6 r5 = r10.b
            o.ee5 r0 = r10.a
            int r6 = r0.k()
            o.ee5 r0 = r10.a
            int r7 = r0.F()
            o.ee5 r0 = r10.a
            int r8 = r0.K()
            r3 = 0
            r4 = 0
            r0 = r9
            r1 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r0 = 0
            r1 = 0
            o.di6 r2 = r10.b     // Catch: java.lang.Throwable -> L8a java.io.IOException -> L8c
            o.gk6 r2 = r9.a(r2)     // Catch: java.lang.Throwable -> L8a java.io.IOException -> L8c
            boolean r3 = r10.isCanceled()     // Catch: java.lang.Throwable -> L8a java.io.IOException -> L8c
            if (r3 != 0) goto L7f
            r10.t(r0)
            return r2
        L7f:
            o.si8.m(r2)     // Catch: java.lang.Throwable -> L8a java.io.IOException -> L8c
            java.io.IOException r2 = new java.io.IOException     // Catch: java.lang.Throwable -> L8a java.io.IOException -> L8c
            java.lang.String r3 = "Canceled"
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L8a java.io.IOException -> L8c
            throw r2     // Catch: java.lang.Throwable -> L8a java.io.IOException -> L8c
        L8a:
            r2 = move-exception
            goto La1
        L8c:
            r1 = move-exception
            r2 = 1
            java.io.IOException r1 = r10.t(r1)     // Catch: java.lang.Throwable -> L9c
            if (r1 != 0) goto La0
            java.lang.NullPointerException r1 = new java.lang.NullPointerException     // Catch: java.lang.Throwable -> L9c
            java.lang.String r3 = "null cannot be cast to non-null type kotlin.Throwable"
            r1.<init>(r3)     // Catch: java.lang.Throwable -> L9c
            throw r1     // Catch: java.lang.Throwable -> L9c
        L9c:
            r1 = move-exception
            r2 = r1
            r1 = 1
            goto La1
        La0:
            throw r1     // Catch: java.lang.Throwable -> L9c
        La1:
            if (r1 != 0) goto La6
            r10.t(r0)
        La6:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: o.oc6.q():o.gk6");
    }

    public final g62 r(rc6 rc6Var) {
        cr3.f(rc6Var, "chain");
        synchronized (this) {
            if (this.f618o) {
                if (!this.n) {
                    if (!this.m) {
                        dd8 dd8Var = dd8.a;
                    } else {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                } else {
                    throw new IllegalStateException("Check failed.".toString());
                }
            } else {
                throw new IllegalStateException("released".toString());
            }
        }
        i62 i62Var = this.i;
        cr3.c(i62Var);
        g62 g62Var = new g62(this, this.e, i62Var, i62Var.a(this.a, rc6Var));
        this.l = g62Var;
        this.q = g62Var;
        synchronized (this) {
            this.m = true;
            this.n = true;
        }
        if (!this.p) {
            return g62Var;
        }
        throw new IOException("Canceled");
    }

    @Override // o.ig0
    public di6 request() {
        return this.b;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0021 A[Catch: all -> 0x0017, TryCatch #0 {all -> 0x0017, blocks: (B:8:0x0012, B:17:0x0021, B:19:0x0025, B:20:0x0027, B:22:0x002c, B:27:0x0035, B:29:0x0039, B:34:0x0042, B:14:0x001b), top: B:47:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0025 A[Catch: all -> 0x0017, TryCatch #0 {all -> 0x0017, blocks: (B:8:0x0012, B:17:0x0021, B:19:0x0025, B:20:0x0027, B:22:0x002c, B:27:0x0035, B:29:0x0039, B:34:0x0042, B:14:0x001b), top: B:47:0x0012 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.io.IOException s(o.g62 r2, boolean r3, boolean r4, java.io.IOException r5) {
        /*
            r1 = this;
            java.lang.String r0 = "exchange"
            o.cr3.f(r2, r0)
            o.g62 r0 = r1.q
            boolean r2 = o.cr3.a(r2, r0)
            if (r2 != 0) goto Le
            return r5
        Le:
            monitor-enter(r1)
            r2 = 0
            if (r3 == 0) goto L19
            boolean r0 = r1.m     // Catch: java.lang.Throwable -> L17
            if (r0 != 0) goto L1f
            goto L19
        L17:
            r2 = move-exception
            goto L5a
        L19:
            if (r4 == 0) goto L41
            boolean r0 = r1.n     // Catch: java.lang.Throwable -> L17
            if (r0 == 0) goto L41
        L1f:
            if (r3 == 0) goto L23
            r1.m = r2     // Catch: java.lang.Throwable -> L17
        L23:
            if (r4 == 0) goto L27
            r1.n = r2     // Catch: java.lang.Throwable -> L17
        L27:
            boolean r3 = r1.m     // Catch: java.lang.Throwable -> L17
            r4 = 1
            if (r3 != 0) goto L32
            boolean r0 = r1.n     // Catch: java.lang.Throwable -> L17
            if (r0 != 0) goto L32
            r0 = 1
            goto L33
        L32:
            r0 = 0
        L33:
            if (r3 != 0) goto L3e
            boolean r3 = r1.n     // Catch: java.lang.Throwable -> L17
            if (r3 != 0) goto L3e
            boolean r3 = r1.f618o     // Catch: java.lang.Throwable -> L17
            if (r3 != 0) goto L3e
            r2 = 1
        L3e:
            r3 = r2
            r2 = r0
            goto L42
        L41:
            r3 = 0
        L42:
            o.dd8 r4 = o.dd8.a     // Catch: java.lang.Throwable -> L17
            monitor-exit(r1)
            if (r2 == 0) goto L52
            r2 = 0
            r1.q = r2
            okhttp3.internal.connection.RealConnection r2 = r1.j
            if (r2 != 0) goto L4f
            goto L52
        L4f:
            r2.r()
        L52:
            if (r3 == 0) goto L59
            java.io.IOException r2 = r1.e(r5)
            return r2
        L59:
            return r5
        L5a:
            monitor-exit(r1)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: o.oc6.s(o.g62, boolean, boolean, java.io.IOException):java.io.IOException");
    }

    public final IOException t(IOException iOException) {
        boolean z;
        synchronized (this) {
            try {
                z = false;
                if (this.f618o) {
                    this.f618o = false;
                    if (!this.m && !this.n) {
                        z = true;
                    }
                }
                dd8 dd8Var = dd8.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            return e(iOException);
        }
        return iOException;
    }

    public final String u() {
        return this.b.k().u();
    }

    public final Socket v() {
        RealConnection realConnection = this.j;
        cr3.c(realConnection);
        if (si8.h && !Thread.holdsLock(realConnection)) {
            throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST hold lock on " + realConnection);
        }
        List n = realConnection.n();
        Iterator it2 = n.iterator();
        int i = 0;
        while (true) {
            if (it2.hasNext()) {
                if (cr3.a(((Reference) it2.next()).get(), this)) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        if (i != -1) {
            n.remove(i);
            this.j = null;
            if (n.isEmpty()) {
                realConnection.B(System.nanoTime());
                if (this.d.c(realConnection)) {
                    return realConnection.socket();
                }
            }
            return null;
        }
        throw new IllegalStateException("Check failed.".toString());
    }

    public final boolean w() {
        i62 i62Var = this.i;
        cr3.c(i62Var);
        return i62Var.e();
    }

    public final void x(RealConnection realConnection) {
        this.r = realConnection;
    }

    @Override // o.ig0
    /* renamed from: y */
    public av timeout() {
        return this.f;
    }

    public final void z() {
        if (!this.k) {
            this.k = true;
            this.f.u();
            return;
        }
        throw new IllegalStateException("Check failed.".toString());
    }
}
