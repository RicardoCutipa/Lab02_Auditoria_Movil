package m5;

import java.io.Closeable;
import java.io.IOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import m5.o;
import m5.s;
/* compiled from: Http2Connection.java */
/* loaded from: classes.dex */
public final class g implements Closeable {

    /* renamed from: u  reason: collision with root package name */
    public static final ThreadPoolExecutor f2558u;

    /* renamed from: a  reason: collision with root package name */
    public final boolean f2559a;

    /* renamed from: b  reason: collision with root package name */
    public final c f2560b;

    /* renamed from: d  reason: collision with root package name */
    public final String f2562d;
    public int e;

    /* renamed from: f  reason: collision with root package name */
    public int f2563f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f2564g;

    /* renamed from: h  reason: collision with root package name */
    public final ScheduledThreadPoolExecutor f2565h;

    /* renamed from: i  reason: collision with root package name */
    public final ThreadPoolExecutor f2566i;

    /* renamed from: j  reason: collision with root package name */
    public final s.a f2567j;

    /* renamed from: k  reason: collision with root package name */
    public boolean f2568k;

    /* renamed from: m  reason: collision with root package name */
    public long f2570m;

    /* renamed from: o  reason: collision with root package name */
    public final t f2572o;

    /* renamed from: p  reason: collision with root package name */
    public boolean f2573p;

    /* renamed from: q  reason: collision with root package name */
    public final Socket f2574q;

    /* renamed from: r  reason: collision with root package name */
    public final q f2575r;

    /* renamed from: s  reason: collision with root package name */
    public final e f2576s;

    /* renamed from: t  reason: collision with root package name */
    public final LinkedHashSet f2577t;

    /* renamed from: c  reason: collision with root package name */
    public final LinkedHashMap f2561c = new LinkedHashMap();

    /* renamed from: l  reason: collision with root package name */
    public long f2569l = 0;

    /* renamed from: n  reason: collision with root package name */
    public t f2571n = new t();

    /* compiled from: Http2Connection.java */
    /* loaded from: classes.dex */
    public class a extends h5.b {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ int f2578b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ long f2579c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Object[] objArr, int i6, long j6) {
            super("OkHttp Window Update %s stream %d", objArr);
            this.f2578b = i6;
            this.f2579c = j6;
        }

        @Override // h5.b
        public final void a() {
            try {
                g.this.f2575r.J(this.f2578b, this.f2579c);
            } catch (IOException unused) {
                g.this.m();
            }
        }
    }

    /* compiled from: Http2Connection.java */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public Socket f2581a;

        /* renamed from: b  reason: collision with root package name */
        public String f2582b;

        /* renamed from: c  reason: collision with root package name */
        public q5.f f2583c;

        /* renamed from: d  reason: collision with root package name */
        public q5.e f2584d;
        public c e = c.f2586a;

        /* renamed from: f  reason: collision with root package name */
        public int f2585f;
    }

    /* compiled from: Http2Connection.java */
    /* loaded from: classes.dex */
    public static abstract class c {

        /* renamed from: a  reason: collision with root package name */
        public static final a f2586a = new a();

        /* compiled from: Http2Connection.java */
        /* loaded from: classes.dex */
        public class a extends c {
            @Override // m5.g.c
            public final void b(p pVar) {
                pVar.c(5);
            }
        }

        public void a(g gVar) {
        }

        public abstract void b(p pVar);
    }

    /* compiled from: Http2Connection.java */
    /* loaded from: classes.dex */
    public final class d extends h5.b {

        /* renamed from: b  reason: collision with root package name */
        public final boolean f2587b;

        /* renamed from: c  reason: collision with root package name */
        public final int f2588c;

        /* renamed from: d  reason: collision with root package name */
        public final int f2589d;

        public d(boolean z5, int i6, int i7) {
            super("OkHttp %s ping %08x%08x", g.this.f2562d, Integer.valueOf(i6), Integer.valueOf(i7));
            this.f2587b = z5;
            this.f2588c = i6;
            this.f2589d = i7;
        }

        @Override // h5.b
        public final void a() {
            boolean z5;
            g gVar = g.this;
            boolean z6 = this.f2587b;
            int i6 = this.f2588c;
            int i7 = this.f2589d;
            if (!z6) {
                synchronized (gVar) {
                    z5 = gVar.f2568k;
                    gVar.f2568k = true;
                }
                if (z5) {
                    gVar.m();
                    return;
                }
            } else {
                gVar.getClass();
            }
            try {
                gVar.f2575r.H(i6, i7, z6);
            } catch (IOException unused) {
                gVar.m();
            }
        }
    }

    /* compiled from: Http2Connection.java */
    /* loaded from: classes.dex */
    public class e extends h5.b implements o.b {

        /* renamed from: b  reason: collision with root package name */
        public final o f2590b;

        public e(o oVar) {
            super("OkHttp %s", g.this.f2562d);
            this.f2590b = oVar;
        }

        @Override // h5.b
        public final void a() {
            try {
                try {
                    this.f2590b.u(this);
                    do {
                    } while (this.f2590b.m(false, this));
                    g.this.a(1, 6);
                } catch (IOException unused) {
                }
            } catch (IOException unused2) {
                g.this.a(2, 2);
            } catch (Throwable th) {
                try {
                    g.this.a(3, 3);
                } catch (IOException unused3) {
                }
                h5.c.d(this.f2590b);
                throw th;
            }
            h5.c.d(this.f2590b);
        }
    }

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        SynchronousQueue synchronousQueue = new SynchronousQueue();
        byte[] bArr = h5.c.f1847a;
        f2558u = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, timeUnit, synchronousQueue, new h5.d("OkHttp Http2Connection", true));
    }

    public g(b bVar) {
        t tVar = new t();
        this.f2572o = tVar;
        this.f2573p = false;
        this.f2577t = new LinkedHashSet();
        this.f2567j = s.f2650a;
        this.f2559a = true;
        this.f2560b = bVar.e;
        this.f2563f = 3;
        this.f2571n.b(7, 16777216);
        String str = bVar.f2582b;
        this.f2562d = str;
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new h5.d(h5.c.k("OkHttp %s Writer", str), false));
        this.f2565h = scheduledThreadPoolExecutor;
        if (bVar.f2585f != 0) {
            d dVar = new d(false, 0, 0);
            long j6 = bVar.f2585f;
            scheduledThreadPoolExecutor.scheduleAtFixedRate(dVar, j6, j6, TimeUnit.MILLISECONDS);
        }
        this.f2566i = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new h5.d(h5.c.k("OkHttp %s Push Observer", str), true));
        tVar.b(7, 65535);
        tVar.b(5, 16384);
        this.f2570m = tVar.a();
        this.f2574q = bVar.f2581a;
        this.f2575r = new q(bVar.f2584d, true);
        this.f2576s = new e(new o(bVar.f2583c, true));
    }

    public final synchronized void F(h5.b bVar) {
        synchronized (this) {
        }
        if (!this.f2564g) {
            this.f2566i.execute(bVar);
        }
    }

    public final synchronized p G(int i6) {
        p pVar;
        pVar = (p) this.f2561c.remove(Integer.valueOf(i6));
        notifyAll();
        return pVar;
    }

    public final void H(int i6) {
        synchronized (this.f2575r) {
            synchronized (this) {
                if (this.f2564g) {
                    return;
                }
                this.f2564g = true;
                this.f2575r.F(this.e, i6, h5.c.f1847a);
            }
        }
    }

    public final synchronized void I(long j6) {
        long j7 = this.f2569l + j6;
        this.f2569l = j7;
        if (j7 >= this.f2571n.a() / 2) {
            L(0, this.f2569l);
            this.f2569l = 0L;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x002f, code lost:
        throw new java.io.IOException("stream closed");
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0030, code lost:
        r3 = java.lang.Math.min((int) java.lang.Math.min(r12, r3), r8.f2575r.f2641d);
        r6 = r3;
        r8.f2570m -= r6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void J(int r9, boolean r10, q5.d r11, long r12) {
        /*
            r8 = this;
            r0 = 0
            r1 = 0
            int r3 = (r12 > r1 ? 1 : (r12 == r1 ? 0 : -1))
            if (r3 != 0) goto Ld
            m5.q r12 = r8.f2575r
            r12.m(r10, r9, r11, r0)
            return
        Ld:
            int r3 = (r12 > r1 ? 1 : (r12 == r1 ? 0 : -1))
            if (r3 <= 0) goto L65
            monitor-enter(r8)
        L12:
            long r3 = r8.f2570m     // Catch: java.lang.Throwable -> L54 java.lang.InterruptedException -> L56
            int r5 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r5 > 0) goto L30
            java.util.LinkedHashMap r3 = r8.f2561c     // Catch: java.lang.Throwable -> L54 java.lang.InterruptedException -> L56
            java.lang.Integer r4 = java.lang.Integer.valueOf(r9)     // Catch: java.lang.Throwable -> L54 java.lang.InterruptedException -> L56
            boolean r3 = r3.containsKey(r4)     // Catch: java.lang.Throwable -> L54 java.lang.InterruptedException -> L56
            if (r3 == 0) goto L28
            r8.wait()     // Catch: java.lang.Throwable -> L54 java.lang.InterruptedException -> L56
            goto L12
        L28:
            java.io.IOException r9 = new java.io.IOException     // Catch: java.lang.Throwable -> L54 java.lang.InterruptedException -> L56
            java.lang.String r10 = "stream closed"
            r9.<init>(r10)     // Catch: java.lang.Throwable -> L54 java.lang.InterruptedException -> L56
            throw r9     // Catch: java.lang.Throwable -> L54 java.lang.InterruptedException -> L56
        L30:
            long r3 = java.lang.Math.min(r12, r3)     // Catch: java.lang.Throwable -> L54
            int r4 = (int) r3     // Catch: java.lang.Throwable -> L54
            m5.q r3 = r8.f2575r     // Catch: java.lang.Throwable -> L54
            int r3 = r3.f2641d     // Catch: java.lang.Throwable -> L54
            int r3 = java.lang.Math.min(r4, r3)     // Catch: java.lang.Throwable -> L54
            long r4 = r8.f2570m     // Catch: java.lang.Throwable -> L54
            long r6 = (long) r3     // Catch: java.lang.Throwable -> L54
            long r4 = r4 - r6
            r8.f2570m = r4     // Catch: java.lang.Throwable -> L54
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L54
            long r12 = r12 - r6
            m5.q r4 = r8.f2575r
            if (r10 == 0) goto L4f
            int r5 = (r12 > r1 ? 1 : (r12 == r1 ? 0 : -1))
            if (r5 != 0) goto L4f
            r5 = 1
            goto L50
        L4f:
            r5 = 0
        L50:
            r4.m(r5, r9, r11, r3)
            goto Ld
        L54:
            r9 = move-exception
            goto L63
        L56:
            java.lang.Thread r9 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> L54
            r9.interrupt()     // Catch: java.lang.Throwable -> L54
            java.io.InterruptedIOException r9 = new java.io.InterruptedIOException     // Catch: java.lang.Throwable -> L54
            r9.<init>()     // Catch: java.lang.Throwable -> L54
            throw r9     // Catch: java.lang.Throwable -> L54
        L63:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L54
            throw r9
        L65:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: m5.g.J(int, boolean, q5.d, long):void");
    }

    public final void K(int i6, int i7) {
        try {
            this.f2565h.execute(new f(this, new Object[]{this.f2562d, Integer.valueOf(i6)}, i6, i7));
        } catch (RejectedExecutionException unused) {
        }
    }

    public final void L(int i6, long j6) {
        try {
            this.f2565h.execute(new a(new Object[]{this.f2562d, Integer.valueOf(i6)}, i6, j6));
        } catch (RejectedExecutionException unused) {
        }
    }

    public final void a(int i6, int i7) {
        p[] pVarArr = null;
        try {
            H(i6);
            e = null;
        } catch (IOException e6) {
            e = e6;
        }
        synchronized (this) {
            if (!this.f2561c.isEmpty()) {
                pVarArr = (p[]) this.f2561c.values().toArray(new p[this.f2561c.size()]);
                this.f2561c.clear();
            }
        }
        if (pVarArr != null) {
            for (p pVar : pVarArr) {
                try {
                    pVar.c(i7);
                } catch (IOException e7) {
                    if (e != null) {
                        e = e7;
                    }
                }
            }
        }
        try {
            this.f2575r.close();
        } catch (IOException e8) {
            if (e == null) {
                e = e8;
            }
        }
        try {
            this.f2574q.close();
        } catch (IOException e9) {
            e = e9;
        }
        this.f2565h.shutdown();
        this.f2566i.shutdown();
        if (e == null) {
            return;
        }
        throw e;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        a(1, 6);
    }

    public final void flush() {
        q qVar = this.f2575r;
        synchronized (qVar) {
            if (!qVar.e) {
                qVar.f2638a.flush();
            } else {
                throw new IOException("closed");
            }
        }
    }

    public final void m() {
        try {
            a(2, 2);
        } catch (IOException unused) {
        }
    }

    public final synchronized p u(int i6) {
        return (p) this.f2561c.get(Integer.valueOf(i6));
    }
}
