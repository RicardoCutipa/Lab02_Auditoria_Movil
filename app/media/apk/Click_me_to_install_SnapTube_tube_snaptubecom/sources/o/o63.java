package o;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;
import net.pubnative.mediation.insights.model.PubnativeInsightCrashModel;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.StreamResetException;
/* loaded from: classes5.dex */
public final class o63 {

    /* renamed from: o  reason: collision with root package name */
    public static final a f615o = new a(null);
    public final int a;
    public final l63 b;
    public long c;
    public long d;
    public long e;
    public long f;
    public final ArrayDeque g;
    public boolean h;
    public final c i;
    public final b j;
    public final d k;
    public final d l;
    public ErrorCode m;
    public IOException n;

    /* loaded from: classes5.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes5.dex */
    public final class b implements zc7 {
        public boolean a;
        public final qd0 b;
        public b23 c;
        public boolean d;
        public final /* synthetic */ o63 e;

        public b(o63 o63Var, boolean z) {
            cr3.f(o63Var, "this$0");
            this.e = o63Var;
            this.a = z;
            this.b = new qd0();
        }

        public final void a(boolean z) {
            long min;
            boolean z2;
            o63 o63Var = this.e;
            synchronized (o63Var) {
                try {
                    o63Var.s().t();
                    while (o63Var.r() >= o63Var.q() && !c() && !b() && o63Var.h() == null) {
                        o63Var.F();
                    }
                    o63Var.s().A();
                    o63Var.c();
                    min = Math.min(o63Var.q() - o63Var.r(), this.b.x());
                    o63Var.D(o63Var.r() + min);
                    if (z && min == this.b.x()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    dd8 dd8Var = dd8.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.e.s().t();
            try {
                this.e.g().S0(this.e.j(), z2, this.b, min);
            } finally {
                this.e.s().A();
            }
        }

        public final boolean b() {
            return this.d;
        }

        public final boolean c() {
            return this.a;
        }

        @Override // o.zc7, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            boolean z;
            boolean z2;
            o63 o63Var = this.e;
            if (si8.h && Thread.holdsLock(o63Var)) {
                throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST NOT hold lock on " + o63Var);
            }
            o63 o63Var2 = this.e;
            synchronized (o63Var2) {
                if (b()) {
                    return;
                }
                if (o63Var2.h() == null) {
                    z = true;
                } else {
                    z = false;
                }
                dd8 dd8Var = dd8.a;
                if (!this.e.o().a) {
                    if (this.b.x() > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (this.c != null) {
                        while (this.b.x() > 0) {
                            a(false);
                        }
                        l63 g = this.e.g();
                        int j = this.e.j();
                        b23 b23Var = this.c;
                        cr3.c(b23Var);
                        g.T0(j, z, si8.P(b23Var));
                    } else if (z2) {
                        while (this.b.x() > 0) {
                            a(true);
                        }
                    } else if (z) {
                        this.e.g().S0(this.e.j(), true, null, 0L);
                    }
                }
                synchronized (this.e) {
                    d(true);
                    dd8 dd8Var2 = dd8.a;
                }
                this.e.g().flush();
                this.e.b();
            }
        }

        public final void d(boolean z) {
            this.d = z;
        }

        @Override // o.zc7, java.io.Flushable
        public void flush() {
            o63 o63Var = this.e;
            if (si8.h && Thread.holdsLock(o63Var)) {
                throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST NOT hold lock on " + o63Var);
            }
            o63 o63Var2 = this.e;
            synchronized (o63Var2) {
                o63Var2.c();
                dd8 dd8Var = dd8.a;
            }
            while (this.b.x() > 0) {
                a(false);
                this.e.g().flush();
            }
        }

        @Override // o.zc7
        public void s(qd0 qd0Var, long j) {
            cr3.f(qd0Var, "source");
            o63 o63Var = this.e;
            if (si8.h && Thread.holdsLock(o63Var)) {
                throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST NOT hold lock on " + o63Var);
            }
            this.b.s(qd0Var, j);
            while (this.b.x() >= PlaybackStateCompat.ACTION_PREPARE) {
                a(false);
            }
        }

        @Override // o.zc7
        public l38 timeout() {
            return this.e.s();
        }
    }

    /* loaded from: classes5.dex */
    public final class c implements bi7 {
        public final long a;
        public boolean b;
        public final qd0 c;
        public final qd0 d;
        public b23 e;
        public boolean f;
        public final /* synthetic */ o63 g;

        public c(o63 o63Var, long j, boolean z) {
            cr3.f(o63Var, "this$0");
            this.g = o63Var;
            this.a = j;
            this.b = z;
            this.c = new qd0();
            this.d = new qd0();
        }

        public final boolean a() {
            return this.f;
        }

        public final boolean b() {
            return this.b;
        }

        public final qd0 c() {
            return this.d;
        }

        @Override // o.bi7, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            long x;
            o63 o63Var = this.g;
            synchronized (o63Var) {
                g(true);
                x = c().x();
                c().a();
                o63Var.notifyAll();
                dd8 dd8Var = dd8.a;
            }
            if (x > 0) {
                m(x);
            }
            this.g.b();
        }

        public final qd0 d() {
            return this.c;
        }

        public final void f(ud0 ud0Var, long j) {
            boolean b;
            boolean z;
            boolean z2;
            long j2;
            cr3.f(ud0Var, "source");
            o63 o63Var = this.g;
            if (si8.h && Thread.holdsLock(o63Var)) {
                throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST NOT hold lock on " + o63Var);
            }
            while (j > 0) {
                synchronized (this.g) {
                    b = b();
                    z = false;
                    if (c().x() + j > this.a) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    dd8 dd8Var = dd8.a;
                }
                if (z2) {
                    ud0Var.skip(j);
                    this.g.f(ErrorCode.FLOW_CONTROL_ERROR);
                    return;
                } else if (b) {
                    ud0Var.skip(j);
                    return;
                } else {
                    long read = ud0Var.read(this.c, j);
                    if (read != -1) {
                        j -= read;
                        o63 o63Var2 = this.g;
                        synchronized (o63Var2) {
                            try {
                                if (a()) {
                                    j2 = d().x();
                                    d().a();
                                } else {
                                    if (c().x() == 0) {
                                        z = true;
                                    }
                                    c().O(d());
                                    if (z) {
                                        o63Var2.notifyAll();
                                    }
                                    j2 = 0;
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        if (j2 > 0) {
                            m(j2);
                        }
                    } else {
                        throw new EOFException();
                    }
                }
            }
        }

        public final void g(boolean z) {
            this.f = z;
        }

        public final void k(boolean z) {
            this.b = z;
        }

        public final void l(b23 b23Var) {
            this.e = b23Var;
        }

        public final void m(long j) {
            o63 o63Var = this.g;
            if (si8.h && Thread.holdsLock(o63Var)) {
                throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST NOT hold lock on " + o63Var);
            }
            this.g.g().R0(j);
        }

        /* JADX WARN: Code restructure failed: missing block: B:44:0x00cc, code lost:
            throw new java.io.IOException("stream closed");
         */
        @Override // o.bi7
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public long read(o.qd0 r18, long r19) {
            /*
                r17 = this;
                r1 = r17
                r0 = r18
                r2 = r19
                java.lang.String r4 = "sink"
                o.cr3.f(r0, r4)
                r4 = 0
                int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r6 < 0) goto Ld7
            L11:
                o.o63 r6 = r1.g
                monitor-enter(r6)
                o.o63$d r7 = r6.m()     // Catch: java.lang.Throwable -> Lc3
                r7.t()     // Catch: java.lang.Throwable -> Lc3
                okhttp3.internal.http2.ErrorCode r7 = r6.h()     // Catch: java.lang.Throwable -> L34
                if (r7 == 0) goto L37
                java.io.IOException r7 = r6.i()     // Catch: java.lang.Throwable -> L34
                if (r7 != 0) goto L38
                okhttp3.internal.http2.StreamResetException r7 = new okhttp3.internal.http2.StreamResetException     // Catch: java.lang.Throwable -> L34
                okhttp3.internal.http2.ErrorCode r8 = r6.h()     // Catch: java.lang.Throwable -> L34
                o.cr3.c(r8)     // Catch: java.lang.Throwable -> L34
                r7.<init>(r8)     // Catch: java.lang.Throwable -> L34
                goto L38
            L34:
                r0 = move-exception
                goto Lcd
            L37:
                r7 = 0
            L38:
                boolean r8 = r17.a()     // Catch: java.lang.Throwable -> L34
                if (r8 != 0) goto Lc5
                o.qd0 r8 = r17.c()     // Catch: java.lang.Throwable -> L34
                long r8 = r8.x()     // Catch: java.lang.Throwable -> L34
                r10 = -1
                r12 = 0
                int r13 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
                if (r13 <= 0) goto L9a
                o.qd0 r8 = r17.c()     // Catch: java.lang.Throwable -> L34
                o.qd0 r9 = r17.c()     // Catch: java.lang.Throwable -> L34
                long r13 = r9.x()     // Catch: java.lang.Throwable -> L34
                long r13 = java.lang.Math.min(r2, r13)     // Catch: java.lang.Throwable -> L34
                long r8 = r8.read(r0, r13)     // Catch: java.lang.Throwable -> L34
                long r13 = r6.l()     // Catch: java.lang.Throwable -> L34
                long r13 = r13 + r8
                r6.C(r13)     // Catch: java.lang.Throwable -> L34
                long r13 = r6.l()     // Catch: java.lang.Throwable -> L34
                long r15 = r6.k()     // Catch: java.lang.Throwable -> L34
                long r13 = r13 - r15
                if (r7 != 0) goto La7
                o.l63 r15 = r6.g()     // Catch: java.lang.Throwable -> L34
                o.p57 r15 = r15.o0()     // Catch: java.lang.Throwable -> L34
                int r15 = r15.c()     // Catch: java.lang.Throwable -> L34
                int r15 = r15 / 2
                long r4 = (long) r15     // Catch: java.lang.Throwable -> L34
                int r15 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
                if (r15 < 0) goto La7
                o.l63 r4 = r6.g()     // Catch: java.lang.Throwable -> L34
                int r5 = r6.j()     // Catch: java.lang.Throwable -> L34
                r4.X0(r5, r13)     // Catch: java.lang.Throwable -> L34
                long r4 = r6.l()     // Catch: java.lang.Throwable -> L34
                r6.B(r4)     // Catch: java.lang.Throwable -> L34
                goto La7
            L9a:
                boolean r4 = r17.b()     // Catch: java.lang.Throwable -> L34
                if (r4 != 0) goto La6
                if (r7 != 0) goto La6
                r6.F()     // Catch: java.lang.Throwable -> L34
                r12 = 1
            La6:
                r8 = r10
            La7:
                o.o63$d r4 = r6.m()     // Catch: java.lang.Throwable -> Lc3
                r4.A()     // Catch: java.lang.Throwable -> Lc3
                o.dd8 r4 = o.dd8.a     // Catch: java.lang.Throwable -> Lc3
                monitor-exit(r6)
                if (r12 == 0) goto Lb7
                r4 = 0
                goto L11
            Lb7:
                int r0 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
                if (r0 == 0) goto Lbf
                r1.m(r8)
                return r8
            Lbf:
                if (r7 != 0) goto Lc2
                return r10
            Lc2:
                throw r7
            Lc3:
                r0 = move-exception
                goto Ld5
            Lc5:
                java.io.IOException r0 = new java.io.IOException     // Catch: java.lang.Throwable -> L34
                java.lang.String r2 = "stream closed"
                r0.<init>(r2)     // Catch: java.lang.Throwable -> L34
                throw r0     // Catch: java.lang.Throwable -> L34
            Lcd:
                o.o63$d r2 = r6.m()     // Catch: java.lang.Throwable -> Lc3
                r2.A()     // Catch: java.lang.Throwable -> Lc3
                throw r0     // Catch: java.lang.Throwable -> Lc3
            Ld5:
                monitor-exit(r6)
                throw r0
            Ld7:
                java.lang.String r0 = "byteCount < 0: "
                java.lang.Long r2 = java.lang.Long.valueOf(r19)
                java.lang.String r0 = o.cr3.o(r0, r2)
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.lang.String r0 = r0.toString()
                r2.<init>(r0)
                throw r2
            */
            throw new UnsupportedOperationException("Method not decompiled: o.o63.c.read(o.qd0, long):long");
        }

        @Override // o.bi7
        public l38 timeout() {
            return this.g.m();
        }
    }

    /* loaded from: classes5.dex */
    public final class d extends av {
        public final /* synthetic */ o63 m;

        public d(o63 o63Var) {
            cr3.f(o63Var, "this$0");
            this.m = o63Var;
        }

        public final void A() {
            if (!u()) {
                return;
            }
            throw v(null);
        }

        @Override // o.av
        public IOException v(IOException iOException) {
            SocketTimeoutException socketTimeoutException = new SocketTimeoutException(PubnativeInsightCrashModel.ERROR_TIMEOUT);
            if (iOException != null) {
                socketTimeoutException.initCause(iOException);
            }
            return socketTimeoutException;
        }

        @Override // o.av
        public void z() {
            this.m.f(ErrorCode.CANCEL);
            this.m.g().K0();
        }
    }

    public o63(int i, l63 l63Var, boolean z, boolean z2, b23 b23Var) {
        cr3.f(l63Var, "connection");
        this.a = i;
        this.b = l63Var;
        this.f = l63Var.q0().c();
        ArrayDeque arrayDeque = new ArrayDeque();
        this.g = arrayDeque;
        this.i = new c(this, l63Var.o0().c(), z2);
        this.j = new b(this, z);
        this.k = new d(this);
        this.l = new d(this);
        if (b23Var != null) {
            if (!t()) {
                arrayDeque.add(b23Var);
                return;
            }
            throw new IllegalStateException("locally-initiated streams shouldn't have headers yet".toString());
        } else if (t()) {
        } else {
            throw new IllegalStateException("remotely-initiated streams should have headers".toString());
        }
    }

    public final void A(IOException iOException) {
        this.n = iOException;
    }

    public final void B(long j) {
        this.d = j;
    }

    public final void C(long j) {
        this.c = j;
    }

    public final void D(long j) {
        this.e = j;
    }

    public final synchronized b23 E() {
        Object removeFirst;
        this.k.t();
        while (this.g.isEmpty() && this.m == null) {
            F();
        }
        this.k.A();
        if (!this.g.isEmpty()) {
            removeFirst = this.g.removeFirst();
            cr3.e(removeFirst, "headersQueue.removeFirst()");
        } else {
            IOException iOException = this.n;
            if (iOException == null) {
                ErrorCode errorCode = this.m;
                cr3.c(errorCode);
                throw new StreamResetException(errorCode);
            }
            throw iOException;
        }
        return (b23) removeFirst;
    }

    public final void F() {
        try {
            wait();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException();
        }
    }

    public final l38 G() {
        return this.l;
    }

    public final void a(long j) {
        this.f += j;
        if (j > 0) {
            notifyAll();
        }
    }

    public final void b() {
        boolean z;
        boolean u;
        if (si8.h && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST NOT hold lock on " + this);
        }
        synchronized (this) {
            try {
                if (p().b() || !p().a() || (!o().c() && !o().b())) {
                    z = false;
                    u = u();
                    dd8 dd8Var = dd8.a;
                }
                z = true;
                u = u();
                dd8 dd8Var2 = dd8.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            d(ErrorCode.CANCEL, null);
        } else if (!u) {
            this.b.J0(this.a);
        }
    }

    public final void c() {
        if (!this.j.b()) {
            if (!this.j.c()) {
                if (this.m != null) {
                    IOException iOException = this.n;
                    if (iOException == null) {
                        ErrorCode errorCode = this.m;
                        cr3.c(errorCode);
                        throw new StreamResetException(errorCode);
                    }
                    throw iOException;
                }
                return;
            }
            throw new IOException("stream finished");
        }
        throw new IOException("stream closed");
    }

    public final void d(ErrorCode errorCode, IOException iOException) {
        cr3.f(errorCode, "rstStatusCode");
        if (!e(errorCode, iOException)) {
            return;
        }
        this.b.V0(this.a, errorCode);
    }

    public final boolean e(ErrorCode errorCode, IOException iOException) {
        if (si8.h && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST NOT hold lock on " + this);
        }
        synchronized (this) {
            if (h() != null) {
                return false;
            }
            if (p().b() && o().c()) {
                return false;
            }
            z(errorCode);
            A(iOException);
            notifyAll();
            dd8 dd8Var = dd8.a;
            this.b.J0(this.a);
            return true;
        }
    }

    public final void f(ErrorCode errorCode) {
        cr3.f(errorCode, "errorCode");
        if (!e(errorCode, null)) {
            return;
        }
        this.b.W0(this.a, errorCode);
    }

    public final l63 g() {
        return this.b;
    }

    public final synchronized ErrorCode h() {
        return this.m;
    }

    public final IOException i() {
        return this.n;
    }

    public final int j() {
        return this.a;
    }

    public final long k() {
        return this.d;
    }

    public final long l() {
        return this.c;
    }

    public final d m() {
        return this.k;
    }

    public final zc7 n() {
        synchronized (this) {
            try {
                if (!this.h && !t()) {
                    throw new IllegalStateException("reply before requesting the sink".toString());
                }
                dd8 dd8Var = dd8.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.j;
    }

    public final b o() {
        return this.j;
    }

    public final c p() {
        return this.i;
    }

    public final long q() {
        return this.f;
    }

    public final long r() {
        return this.e;
    }

    public final d s() {
        return this.l;
    }

    public final boolean t() {
        boolean z;
        if ((this.a & 1) == 1) {
            z = true;
        } else {
            z = false;
        }
        if (this.b.d0() == z) {
            return true;
        }
        return false;
    }

    public final synchronized boolean u() {
        try {
            if (this.m != null) {
                return false;
            }
            if (!this.i.b()) {
                if (this.i.a()) {
                }
                return true;
            }
            if (this.j.c() || this.j.b()) {
                if (this.h) {
                    return false;
                }
            }
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final l38 v() {
        return this.k;
    }

    public final void w(ud0 ud0Var, int i) {
        cr3.f(ud0Var, "source");
        if (si8.h && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST NOT hold lock on " + this);
        }
        this.i.f(ud0Var, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0053 A[Catch: all -> 0x0048, TryCatch #0 {all -> 0x0048, blocks: (B:10:0x0038, B:14:0x0040, B:19:0x0053, B:20:0x005a, B:17:0x004a), top: B:27:0x0038 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void x(o.b23 r3, boolean r4) {
        /*
            r2 = this;
            java.lang.String r0 = "headers"
            o.cr3.f(r3, r0)
            boolean r0 = o.si8.h
            if (r0 == 0) goto L37
            boolean r0 = java.lang.Thread.holdsLock(r2)
            if (r0 != 0) goto L10
            goto L37
        L10:
            java.lang.AssertionError r3 = new java.lang.AssertionError
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r0 = "Thread "
            r4.append(r0)
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            java.lang.String r0 = r0.getName()
            r4.append(r0)
            java.lang.String r0 = " MUST NOT hold lock on "
            r4.append(r0)
            r4.append(r2)
            java.lang.String r4 = r4.toString()
            r3.<init>(r4)
            throw r3
        L37:
            monitor-enter(r2)
            boolean r0 = r2.h     // Catch: java.lang.Throwable -> L48
            r1 = 1
            if (r0 == 0) goto L4a
            if (r4 != 0) goto L40
            goto L4a
        L40:
            o.o63$c r0 = r2.p()     // Catch: java.lang.Throwable -> L48
            r0.l(r3)     // Catch: java.lang.Throwable -> L48
            goto L51
        L48:
            r3 = move-exception
            goto L6e
        L4a:
            r2.h = r1     // Catch: java.lang.Throwable -> L48
            java.util.ArrayDeque r0 = r2.g     // Catch: java.lang.Throwable -> L48
            r0.add(r3)     // Catch: java.lang.Throwable -> L48
        L51:
            if (r4 == 0) goto L5a
            o.o63$c r3 = r2.p()     // Catch: java.lang.Throwable -> L48
            r3.k(r1)     // Catch: java.lang.Throwable -> L48
        L5a:
            boolean r3 = r2.u()     // Catch: java.lang.Throwable -> L48
            r2.notifyAll()     // Catch: java.lang.Throwable -> L48
            o.dd8 r4 = o.dd8.a     // Catch: java.lang.Throwable -> L48
            monitor-exit(r2)
            if (r3 != 0) goto L6d
            o.l63 r3 = r2.b
            int r4 = r2.a
            r3.J0(r4)
        L6d:
            return
        L6e:
            monitor-exit(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: o.o63.x(o.b23, boolean):void");
    }

    public final synchronized void y(ErrorCode errorCode) {
        cr3.f(errorCode, "errorCode");
        if (this.m == null) {
            this.m = errorCode;
            notifyAll();
        }
    }

    public final void z(ErrorCode errorCode) {
        this.m = errorCode;
    }
}
