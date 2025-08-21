package m5;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;
import javax.annotation.Nullable;
import q5.v;
import q5.w;
import q5.x;
/* compiled from: Http2Stream.java */
/* loaded from: classes.dex */
public final class p {

    /* renamed from: a  reason: collision with root package name */
    public long f2617a = 0;

    /* renamed from: b  reason: collision with root package name */
    public long f2618b;

    /* renamed from: c  reason: collision with root package name */
    public final int f2619c;

    /* renamed from: d  reason: collision with root package name */
    public final g f2620d;
    public final ArrayDeque e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f2621f;

    /* renamed from: g  reason: collision with root package name */
    public final b f2622g;

    /* renamed from: h  reason: collision with root package name */
    public final a f2623h;

    /* renamed from: i  reason: collision with root package name */
    public final c f2624i;

    /* renamed from: j  reason: collision with root package name */
    public final c f2625j;

    /* renamed from: k  reason: collision with root package name */
    public int f2626k;

    /* compiled from: Http2Stream.java */
    /* loaded from: classes.dex */
    public final class a implements v {

        /* renamed from: a  reason: collision with root package name */
        public final q5.d f2627a = new q5.d();

        /* renamed from: b  reason: collision with root package name */
        public boolean f2628b;

        /* renamed from: c  reason: collision with root package name */
        public boolean f2629c;

        public a() {
        }

        public final void a(boolean z5) {
            p pVar;
            long min;
            p pVar2;
            boolean z6;
            synchronized (p.this) {
                p.this.f2625j.i();
                while (true) {
                    pVar = p.this;
                    if (pVar.f2618b > 0 || this.f2629c || this.f2628b || pVar.f2626k != 0) {
                        break;
                    }
                    pVar.g();
                }
                pVar.f2625j.o();
                p.this.b();
                min = Math.min(p.this.f2618b, this.f2627a.f4140b);
                pVar2 = p.this;
                pVar2.f2618b -= min;
            }
            pVar2.f2625j.i();
            try {
                p pVar3 = p.this;
                g gVar = pVar3.f2620d;
                int i6 = pVar3.f2619c;
                if (z5 && min == this.f2627a.f4140b) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                gVar.J(i6, z6, this.f2627a, min);
            } finally {
                p.this.f2625j.o();
            }
        }

        @Override // q5.v
        public final x c() {
            return p.this.f2625j;
        }

        @Override // q5.v, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            synchronized (p.this) {
                if (this.f2628b) {
                    return;
                }
                p pVar = p.this;
                if (!pVar.f2623h.f2629c) {
                    if (this.f2627a.f4140b > 0) {
                        while (this.f2627a.f4140b > 0) {
                            a(true);
                        }
                    } else {
                        pVar.f2620d.J(pVar.f2619c, true, null, 0L);
                    }
                }
                synchronized (p.this) {
                    this.f2628b = true;
                }
                p.this.f2620d.flush();
                p.this.a();
            }
        }

        @Override // q5.v
        public final void d(q5.d dVar, long j6) {
            this.f2627a.d(dVar, j6);
            while (this.f2627a.f4140b >= 16384) {
                a(false);
            }
        }

        @Override // q5.v, java.io.Flushable
        public final void flush() {
            synchronized (p.this) {
                p.this.b();
            }
            while (this.f2627a.f4140b > 0) {
                a(false);
                p.this.f2620d.flush();
            }
        }
    }

    /* compiled from: Http2Stream.java */
    /* loaded from: classes.dex */
    public final class b implements w {

        /* renamed from: a  reason: collision with root package name */
        public final q5.d f2631a = new q5.d();

        /* renamed from: b  reason: collision with root package name */
        public final q5.d f2632b = new q5.d();

        /* renamed from: c  reason: collision with root package name */
        public final long f2633c;

        /* renamed from: d  reason: collision with root package name */
        public boolean f2634d;
        public boolean e;

        public b(long j6) {
            this.f2633c = j6;
        }

        @Override // q5.w
        public final x c() {
            return p.this.f2624i;
        }

        @Override // q5.w, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            long j6;
            synchronized (p.this) {
                this.f2634d = true;
                q5.d dVar = this.f2632b;
                j6 = dVar.f4140b;
                dVar.m();
                if (!p.this.e.isEmpty()) {
                    p.this.getClass();
                }
                p.this.notifyAll();
            }
            if (j6 > 0) {
                p.this.f2620d.I(j6);
            }
            p.this.a();
        }

        /* JADX WARN: Code restructure failed: missing block: B:30:0x0077, code lost:
            r12 = -1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x0078, code lost:
            r11.f2635f.f2624i.o();
         */
        @Override // q5.w
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final long p(q5.d r12, long r13) {
            /*
                r11 = this;
                r0 = 0
                int r2 = (r13 > r0 ? 1 : (r13 == r0 ? 0 : -1))
                if (r2 < 0) goto La9
            L6:
                m5.p r2 = m5.p.this
                monitor-enter(r2)
                m5.p r3 = m5.p.this     // Catch: java.lang.Throwable -> La6
                m5.p$c r3 = r3.f2624i     // Catch: java.lang.Throwable -> La6
                r3.i()     // Catch: java.lang.Throwable -> La6
                m5.p r3 = m5.p.this     // Catch: java.lang.Throwable -> L9d
                int r4 = r3.f2626k     // Catch: java.lang.Throwable -> L9d
                if (r4 == 0) goto L17
                goto L18
            L17:
                r4 = 0
            L18:
                boolean r5 = r11.f2634d     // Catch: java.lang.Throwable -> L9d
                if (r5 != 0) goto L95
                java.util.ArrayDeque r3 = r3.e     // Catch: java.lang.Throwable -> L9d
                boolean r3 = r3.isEmpty()     // Catch: java.lang.Throwable -> L9d
                if (r3 != 0) goto L29
                m5.p r3 = m5.p.this     // Catch: java.lang.Throwable -> L9d
                r3.getClass()     // Catch: java.lang.Throwable -> L9d
            L29:
                q5.d r3 = r11.f2632b     // Catch: java.lang.Throwable -> L9d
                long r5 = r3.f4140b     // Catch: java.lang.Throwable -> L9d
                r7 = -1
                int r9 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
                if (r9 <= 0) goto L63
                long r13 = java.lang.Math.min(r13, r5)     // Catch: java.lang.Throwable -> L9d
                long r12 = r3.p(r12, r13)     // Catch: java.lang.Throwable -> L9d
                m5.p r14 = m5.p.this     // Catch: java.lang.Throwable -> L9d
                long r5 = r14.f2617a     // Catch: java.lang.Throwable -> L9d
                long r5 = r5 + r12
                r14.f2617a = r5     // Catch: java.lang.Throwable -> L9d
                if (r4 != 0) goto L78
                m5.g r14 = r14.f2620d     // Catch: java.lang.Throwable -> L9d
                m5.t r14 = r14.f2571n     // Catch: java.lang.Throwable -> L9d
                int r14 = r14.a()     // Catch: java.lang.Throwable -> L9d
                int r14 = r14 / 2
                long r9 = (long) r14     // Catch: java.lang.Throwable -> L9d
                int r14 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
                if (r14 < 0) goto L78
                m5.p r14 = m5.p.this     // Catch: java.lang.Throwable -> L9d
                m5.g r3 = r14.f2620d     // Catch: java.lang.Throwable -> L9d
                int r5 = r14.f2619c     // Catch: java.lang.Throwable -> L9d
                long r9 = r14.f2617a     // Catch: java.lang.Throwable -> L9d
                r3.L(r5, r9)     // Catch: java.lang.Throwable -> L9d
                m5.p r14 = m5.p.this     // Catch: java.lang.Throwable -> L9d
                r14.f2617a = r0     // Catch: java.lang.Throwable -> L9d
                goto L78
            L63:
                boolean r3 = r11.e     // Catch: java.lang.Throwable -> L9d
                if (r3 != 0) goto L77
                if (r4 != 0) goto L77
                m5.p r3 = m5.p.this     // Catch: java.lang.Throwable -> L9d
                r3.g()     // Catch: java.lang.Throwable -> L9d
                m5.p r3 = m5.p.this     // Catch: java.lang.Throwable -> La6
                m5.p$c r3 = r3.f2624i     // Catch: java.lang.Throwable -> La6
                r3.o()     // Catch: java.lang.Throwable -> La6
                monitor-exit(r2)     // Catch: java.lang.Throwable -> La6
                goto L6
            L77:
                r12 = r7
            L78:
                m5.p r14 = m5.p.this     // Catch: java.lang.Throwable -> La6
                m5.p$c r14 = r14.f2624i     // Catch: java.lang.Throwable -> La6
                r14.o()     // Catch: java.lang.Throwable -> La6
                monitor-exit(r2)     // Catch: java.lang.Throwable -> La6
                int r14 = (r12 > r7 ? 1 : (r12 == r7 ? 0 : -1))
                if (r14 == 0) goto L8c
                m5.p r14 = m5.p.this
                m5.g r14 = r14.f2620d
                r14.I(r12)
                return r12
            L8c:
                if (r4 != 0) goto L8f
                return r7
            L8f:
                m5.u r12 = new m5.u
                r12.<init>(r4)
                throw r12
            L95:
                java.io.IOException r12 = new java.io.IOException     // Catch: java.lang.Throwable -> L9d
                java.lang.String r13 = "stream closed"
                r12.<init>(r13)     // Catch: java.lang.Throwable -> L9d
                throw r12     // Catch: java.lang.Throwable -> L9d
            L9d:
                r12 = move-exception
                m5.p r13 = m5.p.this     // Catch: java.lang.Throwable -> La6
                m5.p$c r13 = r13.f2624i     // Catch: java.lang.Throwable -> La6
                r13.o()     // Catch: java.lang.Throwable -> La6
                throw r12     // Catch: java.lang.Throwable -> La6
            La6:
                r12 = move-exception
                monitor-exit(r2)     // Catch: java.lang.Throwable -> La6
                throw r12
            La9:
                java.lang.IllegalArgumentException r12 = new java.lang.IllegalArgumentException
                java.lang.String r0 = "byteCount < 0: "
                java.lang.String r13 = k3.e.d(r0, r13)
                r12.<init>(r13)
                throw r12
            */
            throw new UnsupportedOperationException("Method not decompiled: m5.p.b.p(q5.d, long):long");
        }
    }

    /* compiled from: Http2Stream.java */
    /* loaded from: classes.dex */
    public class c extends q5.c {
        public c() {
        }

        @Override // q5.c
        public final IOException m(IOException iOException) {
            SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
            if (iOException != null) {
                socketTimeoutException.initCause(iOException);
            }
            return socketTimeoutException;
        }

        @Override // q5.c
        public final void n() {
            p pVar = p.this;
            if (pVar.d(6)) {
                pVar.f2620d.K(pVar.f2619c, 6);
            }
        }

        public final void o() {
            if (!l()) {
                return;
            }
            throw m(null);
        }
    }

    public p(int i6, g gVar, boolean z5, boolean z6, @Nullable g5.p pVar) {
        ArrayDeque arrayDeque = new ArrayDeque();
        this.e = arrayDeque;
        this.f2624i = new c();
        this.f2625j = new c();
        this.f2626k = 0;
        if (gVar != null) {
            this.f2619c = i6;
            this.f2620d = gVar;
            this.f2618b = gVar.f2572o.a();
            b bVar = new b(gVar.f2571n.a());
            this.f2622g = bVar;
            a aVar = new a();
            this.f2623h = aVar;
            bVar.e = z6;
            aVar.f2629c = z5;
            if (pVar != null) {
                arrayDeque.add(pVar);
            }
            if (e() && pVar != null) {
                throw new IllegalStateException("locally-initiated streams shouldn't have headers yet");
            }
            if (!e() && pVar == null) {
                throw new IllegalStateException("remotely-initiated streams should have headers");
            }
            return;
        }
        throw new NullPointerException("connection == null");
    }

    public final void a() {
        boolean z5;
        boolean f6;
        synchronized (this) {
            b bVar = this.f2622g;
            if (!bVar.e && bVar.f2634d) {
                a aVar = this.f2623h;
                if (aVar.f2629c || aVar.f2628b) {
                    z5 = true;
                    f6 = f();
                }
            }
            z5 = false;
            f6 = f();
        }
        if (z5) {
            c(6);
        } else if (!f6) {
            this.f2620d.G(this.f2619c);
        }
    }

    public final void b() {
        a aVar = this.f2623h;
        if (!aVar.f2628b) {
            if (!aVar.f2629c) {
                if (this.f2626k == 0) {
                    return;
                }
                throw new u(this.f2626k);
            }
            throw new IOException("stream finished");
        }
        throw new IOException("stream closed");
    }

    public final void c(int i6) {
        if (!d(i6)) {
            return;
        }
        g gVar = this.f2620d;
        gVar.f2575r.I(this.f2619c, i6);
    }

    public final boolean d(int i6) {
        synchronized (this) {
            if (this.f2626k != 0) {
                return false;
            }
            if (this.f2622g.e && this.f2623h.f2629c) {
                return false;
            }
            this.f2626k = i6;
            notifyAll();
            this.f2620d.G(this.f2619c);
            return true;
        }
    }

    public final boolean e() {
        boolean z5;
        if ((this.f2619c & 1) == 1) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (this.f2620d.f2559a == z5) {
            return true;
        }
        return false;
    }

    public final synchronized boolean f() {
        if (this.f2626k != 0) {
            return false;
        }
        b bVar = this.f2622g;
        if (bVar.e || bVar.f2634d) {
            a aVar = this.f2623h;
            if (aVar.f2629c || aVar.f2628b) {
                if (this.f2621f) {
                    return false;
                }
            }
        }
        return true;
    }

    public final void g() {
        try {
            wait();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException();
        }
    }
}
