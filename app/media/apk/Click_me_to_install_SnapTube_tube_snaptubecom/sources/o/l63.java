package o;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import o.n63;
import okhttp3.internal.http2.ErrorCode;
import okio.ByteString;
/* loaded from: classes5.dex */
public final class l63 implements Closeable {
    public static final b C = new b(null);
    public static final p57 D;
    public final d A;
    public final Set B;
    public final boolean a;
    public final c b;
    public final Map c;
    public final String d;
    public int e;
    public int f;
    public boolean g;
    public final yy7 h;
    public final ty7 i;
    public final ty7 j;
    public final ty7 k;
    public final ia6 l;
    public long m;
    public long n;

    /* renamed from: o */
    public long f598o;
    public long p;
    public long q;
    public long r;
    public final p57 s;
    public p57 t;
    public long u;
    public long v;
    public long w;
    public long x;
    public final Socket y;
    public final p63 z;

    /* loaded from: classes5.dex */
    public static final class a {
        public boolean a;
        public final yy7 b;
        public Socket c;
        public String d;
        public ud0 e;
        public td0 f;
        public c g;
        public ia6 h;
        public int i;

        public a(boolean z, yy7 yy7Var) {
            cr3.f(yy7Var, "taskRunner");
            this.a = z;
            this.b = yy7Var;
            this.g = c.b;
            this.h = ia6.b;
        }

        public final l63 a() {
            return new l63(this);
        }

        public final boolean b() {
            return this.a;
        }

        public final String c() {
            String str = this.d;
            if (str != null) {
                return str;
            }
            cr3.w("connectionName");
            return null;
        }

        public final c d() {
            return this.g;
        }

        public final int e() {
            return this.i;
        }

        public final ia6 f() {
            return this.h;
        }

        public final td0 g() {
            td0 td0Var = this.f;
            if (td0Var != null) {
                return td0Var;
            }
            cr3.w("sink");
            return null;
        }

        public final Socket h() {
            Socket socket = this.c;
            if (socket != null) {
                return socket;
            }
            cr3.w("socket");
            return null;
        }

        public final ud0 i() {
            ud0 ud0Var = this.e;
            if (ud0Var != null) {
                return ud0Var;
            }
            cr3.w("source");
            return null;
        }

        public final yy7 j() {
            return this.b;
        }

        public final a k(c cVar) {
            cr3.f(cVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
            n(cVar);
            return this;
        }

        public final a l(int i) {
            o(i);
            return this;
        }

        public final void m(String str) {
            cr3.f(str, "<set-?>");
            this.d = str;
        }

        public final void n(c cVar) {
            cr3.f(cVar, "<set-?>");
            this.g = cVar;
        }

        public final void o(int i) {
            this.i = i;
        }

        public final void p(td0 td0Var) {
            cr3.f(td0Var, "<set-?>");
            this.f = td0Var;
        }

        public final void q(Socket socket) {
            cr3.f(socket, "<set-?>");
            this.c = socket;
        }

        public final void r(ud0 ud0Var) {
            cr3.f(ud0Var, "<set-?>");
            this.e = ud0Var;
        }

        public final a s(Socket socket, String str, ud0 ud0Var, td0 td0Var) {
            String o2;
            cr3.f(socket, "socket");
            cr3.f(str, "peerName");
            cr3.f(ud0Var, "source");
            cr3.f(td0Var, "sink");
            q(socket);
            if (b()) {
                o2 = si8.i + ' ' + str;
            } else {
                o2 = cr3.o("MockWebServer ", str);
            }
            m(o2);
            r(ud0Var);
            p(td0Var);
            return this;
        }
    }

    /* loaded from: classes5.dex */
    public static final class b {
        public b() {
        }

        public final p57 a() {
            return l63.D;
        }

        public /* synthetic */ b(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes5.dex */
    public static abstract class c {
        public static final b a = new b(null);
        public static final c b = new a();

        /* loaded from: classes5.dex */
        public static final class a extends c {
            @Override // o.l63.c
            public void b(o63 o63Var) {
                cr3.f(o63Var, "stream");
                o63Var.d(ErrorCode.REFUSED_STREAM, null);
            }
        }

        /* loaded from: classes5.dex */
        public static final class b {
            public b() {
            }

            public /* synthetic */ b(nf1 nf1Var) {
                this();
            }
        }

        public void a(l63 l63Var, p57 p57Var) {
            cr3.f(l63Var, "connection");
            cr3.f(p57Var, "settings");
        }

        public abstract void b(o63 o63Var);
    }

    /* loaded from: classes5.dex */
    public static final class e extends ix7 {
        public final /* synthetic */ String e;
        public final /* synthetic */ boolean f;
        public final /* synthetic */ l63 g;
        public final /* synthetic */ int h;
        public final /* synthetic */ qd0 i;
        public final /* synthetic */ int j;
        public final /* synthetic */ boolean k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str, boolean z, l63 l63Var, int i, qd0 qd0Var, int i2, boolean z2) {
            super(str, z);
            this.e = str;
            this.f = z;
            this.g = l63Var;
            this.h = i;
            this.i = qd0Var;
            this.j = i2;
            this.k = z2;
        }

        @Override // o.ix7
        public long f() {
            try {
                boolean a = this.g.l.a(this.h, this.i, this.j, this.k);
                if (a) {
                    this.g.A0().r(this.h, ErrorCode.CANCEL);
                }
                if (a || this.k) {
                    synchronized (this.g) {
                        this.g.B.remove(Integer.valueOf(this.h));
                    }
                    return -1L;
                }
                return -1L;
            } catch (IOException unused) {
                return -1L;
            }
        }
    }

    /* loaded from: classes5.dex */
    public static final class f extends ix7 {
        public final /* synthetic */ String e;
        public final /* synthetic */ boolean f;
        public final /* synthetic */ l63 g;
        public final /* synthetic */ int h;
        public final /* synthetic */ List i;
        public final /* synthetic */ boolean j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str, boolean z, l63 l63Var, int i, List list, boolean z2) {
            super(str, z);
            this.e = str;
            this.f = z;
            this.g = l63Var;
            this.h = i;
            this.i = list;
            this.j = z2;
        }

        @Override // o.ix7
        public long f() {
            boolean onHeaders = this.g.l.onHeaders(this.h, this.i, this.j);
            if (onHeaders) {
                try {
                    this.g.A0().r(this.h, ErrorCode.CANCEL);
                } catch (IOException unused) {
                    return -1L;
                }
            }
            if (onHeaders || this.j) {
                synchronized (this.g) {
                    this.g.B.remove(Integer.valueOf(this.h));
                }
                return -1L;
            }
            return -1L;
        }
    }

    /* loaded from: classes5.dex */
    public static final class g extends ix7 {
        public final /* synthetic */ String e;
        public final /* synthetic */ boolean f;
        public final /* synthetic */ l63 g;
        public final /* synthetic */ int h;
        public final /* synthetic */ List i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str, boolean z, l63 l63Var, int i, List list) {
            super(str, z);
            this.e = str;
            this.f = z;
            this.g = l63Var;
            this.h = i;
            this.i = list;
        }

        @Override // o.ix7
        public long f() {
            if (this.g.l.onRequest(this.h, this.i)) {
                try {
                    this.g.A0().r(this.h, ErrorCode.CANCEL);
                    synchronized (this.g) {
                        this.g.B.remove(Integer.valueOf(this.h));
                    }
                    return -1L;
                } catch (IOException unused) {
                    return -1L;
                }
            }
            return -1L;
        }
    }

    /* loaded from: classes5.dex */
    public static final class h extends ix7 {
        public final /* synthetic */ String e;
        public final /* synthetic */ boolean f;
        public final /* synthetic */ l63 g;
        public final /* synthetic */ int h;
        public final /* synthetic */ ErrorCode i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(String str, boolean z, l63 l63Var, int i, ErrorCode errorCode) {
            super(str, z);
            this.e = str;
            this.f = z;
            this.g = l63Var;
            this.h = i;
            this.i = errorCode;
        }

        @Override // o.ix7
        public long f() {
            this.g.l.b(this.h, this.i);
            synchronized (this.g) {
                this.g.B.remove(Integer.valueOf(this.h));
                dd8 dd8Var = dd8.a;
            }
            return -1L;
        }
    }

    /* loaded from: classes5.dex */
    public static final class i extends ix7 {
        public final /* synthetic */ String e;
        public final /* synthetic */ boolean f;
        public final /* synthetic */ l63 g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(String str, boolean z, l63 l63Var) {
            super(str, z);
            this.e = str;
            this.f = z;
            this.g = l63Var;
        }

        @Override // o.ix7
        public long f() {
            this.g.U0(false, 2, 0);
            return -1L;
        }
    }

    /* loaded from: classes5.dex */
    public static final class j extends ix7 {
        public final /* synthetic */ String e;
        public final /* synthetic */ l63 f;
        public final /* synthetic */ long g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(String str, l63 l63Var, long j) {
            super(str, false, 2, null);
            this.e = str;
            this.f = l63Var;
            this.g = j;
        }

        @Override // o.ix7
        public long f() {
            boolean z;
            synchronized (this.f) {
                if (this.f.n >= this.f.m) {
                    this.f.m++;
                    z = false;
                } else {
                    z = true;
                }
            }
            if (z) {
                this.f.Z(null);
                return -1L;
            }
            this.f.U0(false, 1, 0);
            return this.g;
        }
    }

    /* loaded from: classes5.dex */
    public static final class k extends ix7 {
        public final /* synthetic */ String e;
        public final /* synthetic */ boolean f;
        public final /* synthetic */ l63 g;
        public final /* synthetic */ int h;
        public final /* synthetic */ ErrorCode i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(String str, boolean z, l63 l63Var, int i, ErrorCode errorCode) {
            super(str, z);
            this.e = str;
            this.f = z;
            this.g = l63Var;
            this.h = i;
            this.i = errorCode;
        }

        @Override // o.ix7
        public long f() {
            try {
                this.g.V0(this.h, this.i);
                return -1L;
            } catch (IOException e) {
                this.g.Z(e);
                return -1L;
            }
        }
    }

    /* loaded from: classes5.dex */
    public static final class l extends ix7 {
        public final /* synthetic */ String e;
        public final /* synthetic */ boolean f;
        public final /* synthetic */ l63 g;
        public final /* synthetic */ int h;
        public final /* synthetic */ long i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(String str, boolean z, l63 l63Var, int i, long j) {
            super(str, z);
            this.e = str;
            this.f = z;
            this.g = l63Var;
            this.h = i;
            this.i = j;
        }

        @Override // o.ix7
        public long f() {
            try {
                this.g.A0().u(this.h, this.i);
                return -1L;
            } catch (IOException e) {
                this.g.Z(e);
                return -1L;
            }
        }
    }

    static {
        p57 p57Var = new p57();
        p57Var.h(7, 65535);
        p57Var.h(5, 16384);
        D = p57Var;
    }

    public l63(a aVar) {
        int i2;
        cr3.f(aVar, "builder");
        boolean b2 = aVar.b();
        this.a = b2;
        this.b = aVar.d();
        this.c = new LinkedHashMap();
        String c2 = aVar.c();
        this.d = c2;
        if (aVar.b()) {
            i2 = 3;
        } else {
            i2 = 2;
        }
        this.f = i2;
        yy7 j2 = aVar.j();
        this.h = j2;
        ty7 i3 = j2.i();
        this.i = i3;
        this.j = j2.i();
        this.k = j2.i();
        this.l = aVar.f();
        p57 p57Var = new p57();
        if (aVar.b()) {
            p57Var.h(7, 16777216);
        }
        this.s = p57Var;
        p57 p57Var2 = D;
        this.t = p57Var2;
        this.x = p57Var2.c();
        this.y = aVar.h();
        this.z = new p63(aVar.g(), b2);
        this.A = new d(this, new n63(aVar.i(), b2));
        this.B = new LinkedHashSet();
        if (aVar.e() != 0) {
            long nanos = TimeUnit.MILLISECONDS.toNanos(aVar.e());
            i3.i(new j(cr3.o(c2, " ping"), this, nanos), nanos);
        }
    }

    public static /* synthetic */ void Q0(l63 l63Var, boolean z, yy7 yy7Var, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = true;
        }
        if ((i2 & 2) != 0) {
            yy7Var = yy7.i;
        }
        l63Var.P0(z, yy7Var);
    }

    public final p63 A0() {
        return this.z;
    }

    public final synchronized boolean B0(long j2) {
        if (this.g) {
            return false;
        }
        if (this.p < this.f598o) {
            if (j2 >= this.r) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0059 A[Catch: all -> 0x0016, TryCatch #2 {all -> 0x0071, blocks: (B:50:0x0006, B:71:0x0066, B:73:0x0069, B:76:0x0073, B:78:0x007a, B:83:0x008a, B:84:0x0095, B:51:0x0007, B:53:0x0010, B:56:0x0019, B:58:0x001d, B:60:0x0037, B:62:0x0043, B:67:0x0053, B:69:0x0059, B:70:0x0064, B:85:0x0096, B:86:0x009b), top: B:91:0x0006 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final o.o63 C0(int r12, java.util.List r13, boolean r14) {
        /*
            r11 = this;
            r0 = 1
            r7 = r14 ^ 1
            o.p63 r8 = r11.z
            monitor-enter(r8)
            monitor-enter(r11)     // Catch: java.lang.Throwable -> L71
            int r1 = r11.n0()     // Catch: java.lang.Throwable -> L16
            r2 = 1073741823(0x3fffffff, float:1.9999999)
            if (r1 <= r2) goto L19
            okhttp3.internal.http2.ErrorCode r1 = okhttp3.internal.http2.ErrorCode.REFUSED_STREAM     // Catch: java.lang.Throwable -> L16
            r11.O0(r1)     // Catch: java.lang.Throwable -> L16
            goto L19
        L16:
            r12 = move-exception
            goto L9c
        L19:
            boolean r1 = r11.g     // Catch: java.lang.Throwable -> L16
            if (r1 != 0) goto L96
            int r9 = r11.n0()     // Catch: java.lang.Throwable -> L16
            int r1 = r11.n0()     // Catch: java.lang.Throwable -> L16
            int r1 = r1 + 2
            r11.M0(r1)     // Catch: java.lang.Throwable -> L16
            o.o63 r10 = new o.o63     // Catch: java.lang.Throwable -> L16
            r6 = 0
            r5 = 0
            r1 = r10
            r2 = r9
            r3 = r11
            r4 = r7
            r1.<init>(r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L16
            if (r14 == 0) goto L52
            long r1 = r11.z0()     // Catch: java.lang.Throwable -> L16
            long r3 = r11.y0()     // Catch: java.lang.Throwable -> L16
            int r14 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r14 >= 0) goto L52
            long r1 = r10.r()     // Catch: java.lang.Throwable -> L16
            long r3 = r10.q()     // Catch: java.lang.Throwable -> L16
            int r14 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r14 < 0) goto L50
            goto L52
        L50:
            r14 = 0
            goto L53
        L52:
            r14 = 1
        L53:
            boolean r1 = r10.u()     // Catch: java.lang.Throwable -> L16
            if (r1 == 0) goto L64
            java.util.Map r1 = r11.x0()     // Catch: java.lang.Throwable -> L16
            java.lang.Integer r2 = java.lang.Integer.valueOf(r9)     // Catch: java.lang.Throwable -> L16
            r1.put(r2, r10)     // Catch: java.lang.Throwable -> L16
        L64:
            o.dd8 r1 = o.dd8.a     // Catch: java.lang.Throwable -> L16
            monitor-exit(r11)     // Catch: java.lang.Throwable -> L71
            if (r12 != 0) goto L73
            o.p63 r12 = r11.A0()     // Catch: java.lang.Throwable -> L71
            r12.k(r7, r9, r13)     // Catch: java.lang.Throwable -> L71
            goto L81
        L71:
            r12 = move-exception
            goto L9e
        L73:
            boolean r1 = r11.d0()     // Catch: java.lang.Throwable -> L71
            r0 = r0 ^ r1
            if (r0 == 0) goto L8a
            o.p63 r0 = r11.A0()     // Catch: java.lang.Throwable -> L71
            r0.o(r12, r9, r13)     // Catch: java.lang.Throwable -> L71
        L81:
            monitor-exit(r8)
            if (r14 == 0) goto L89
            o.p63 r12 = r11.z
            r12.flush()
        L89:
            return r10
        L8a:
            java.lang.String r12 = "client streams shouldn't have associated stream IDs"
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException     // Catch: java.lang.Throwable -> L71
            java.lang.String r12 = r12.toString()     // Catch: java.lang.Throwable -> L71
            r13.<init>(r12)     // Catch: java.lang.Throwable -> L71
            throw r13     // Catch: java.lang.Throwable -> L71
        L96:
            okhttp3.internal.http2.ConnectionShutdownException r12 = new okhttp3.internal.http2.ConnectionShutdownException     // Catch: java.lang.Throwable -> L16
            r12.<init>()     // Catch: java.lang.Throwable -> L16
            throw r12     // Catch: java.lang.Throwable -> L16
        L9c:
            monitor-exit(r11)     // Catch: java.lang.Throwable -> L71
            throw r12     // Catch: java.lang.Throwable -> L71
        L9e:
            monitor-exit(r8)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: o.l63.C0(int, java.util.List, boolean):o.o63");
    }

    public final o63 D0(List list, boolean z) {
        cr3.f(list, "requestHeaders");
        return C0(0, list, z);
    }

    public final void E0(int i2, ud0 ud0Var, int i3, boolean z) {
        cr3.f(ud0Var, "source");
        qd0 qd0Var = new qd0();
        long j2 = i3;
        ud0Var.require(j2);
        ud0Var.read(qd0Var, j2);
        this.j.i(new e(this.d + '[' + i2 + "] onData", true, this, i2, qd0Var, i3, z), 0L);
    }

    public final void F0(int i2, List list, boolean z) {
        cr3.f(list, "requestHeaders");
        ty7 ty7Var = this.j;
        ty7Var.i(new f(this.d + '[' + i2 + "] onHeaders", true, this, i2, list, z), 0L);
    }

    public final void G0(int i2, List list) {
        cr3.f(list, "requestHeaders");
        synchronized (this) {
            if (this.B.contains(Integer.valueOf(i2))) {
                W0(i2, ErrorCode.PROTOCOL_ERROR);
                return;
            }
            this.B.add(Integer.valueOf(i2));
            ty7 ty7Var = this.j;
            ty7Var.i(new g(this.d + '[' + i2 + "] onRequest", true, this, i2, list), 0L);
        }
    }

    public final void H0(int i2, ErrorCode errorCode) {
        cr3.f(errorCode, "errorCode");
        ty7 ty7Var = this.j;
        ty7Var.i(new h(this.d + '[' + i2 + "] onReset", true, this, i2, errorCode), 0L);
    }

    public final boolean I0(int i2) {
        if (i2 != 0 && (i2 & 1) == 0) {
            return true;
        }
        return false;
    }

    public final synchronized o63 J0(int i2) {
        o63 o63Var;
        o63Var = (o63) this.c.remove(Integer.valueOf(i2));
        notifyAll();
        return o63Var;
    }

    public final void K0() {
        synchronized (this) {
            long j2 = this.p;
            long j3 = this.f598o;
            if (j2 < j3) {
                return;
            }
            this.f598o = j3 + 1;
            this.r = System.nanoTime() + 1000000000;
            dd8 dd8Var = dd8.a;
            this.i.i(new i(cr3.o(this.d, " ping"), true, this), 0L);
        }
    }

    public final void L0(int i2) {
        this.e = i2;
    }

    public final void M0(int i2) {
        this.f = i2;
    }

    public final void N0(p57 p57Var) {
        cr3.f(p57Var, "<set-?>");
        this.t = p57Var;
    }

    public final void O0(ErrorCode errorCode) {
        cr3.f(errorCode, "statusCode");
        synchronized (this.z) {
            Ref$IntRef ref$IntRef = new Ref$IntRef();
            synchronized (this) {
                if (this.g) {
                    return;
                }
                this.g = true;
                ref$IntRef.element = g0();
                dd8 dd8Var = dd8.a;
                A0().g(ref$IntRef.element, errorCode, si8.a);
            }
        }
    }

    public final void P0(boolean z, yy7 yy7Var) {
        cr3.f(yy7Var, "taskRunner");
        if (z) {
            this.z.b();
            this.z.t(this.s);
            int c2 = this.s.c();
            if (c2 != 65535) {
                this.z.u(0, c2 - 65535);
            }
        }
        yy7Var.i().i(new sy7(this.d, true, this.A), 0L);
    }

    public final synchronized void R0(long j2) {
        long j3 = this.u + j2;
        this.u = j3;
        long j4 = j3 - this.v;
        if (j4 >= this.s.c() / 2) {
            X0(0, j4);
            this.v += j4;
        }
    }

    public final void S0(int i2, boolean z, qd0 qd0Var, long j2) {
        int min;
        long j3;
        boolean z2;
        if (j2 == 0) {
            this.z.c(z, i2, qd0Var, 0);
            return;
        }
        while (j2 > 0) {
            synchronized (this) {
                while (z0() >= y0()) {
                    try {
                        try {
                            if (x0().containsKey(Integer.valueOf(i2))) {
                                wait();
                            } else {
                                throw new IOException("stream closed");
                            }
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                            throw new InterruptedIOException();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                min = Math.min((int) Math.min(j2, y0() - z0()), A0().l());
                j3 = min;
                this.w = z0() + j3;
                dd8 dd8Var = dd8.a;
            }
            j2 -= j3;
            p63 p63Var = this.z;
            if (z && j2 == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            p63Var.c(z2, i2, qd0Var, min);
        }
    }

    public final void T0(int i2, boolean z, List list) {
        cr3.f(list, "alternating");
        this.z.k(z, i2, list);
    }

    public final void U0(boolean z, int i2, int i3) {
        try {
            this.z.m(z, i2, i3);
        } catch (IOException e2) {
            Z(e2);
        }
    }

    public final void V0(int i2, ErrorCode errorCode) {
        cr3.f(errorCode, "statusCode");
        this.z.r(i2, errorCode);
    }

    public final void W0(int i2, ErrorCode errorCode) {
        cr3.f(errorCode, "errorCode");
        ty7 ty7Var = this.i;
        ty7Var.i(new k(this.d + '[' + i2 + "] writeSynReset", true, this, i2, errorCode), 0L);
    }

    public final void X0(int i2, long j2) {
        ty7 ty7Var = this.i;
        ty7Var.i(new l(this.d + '[' + i2 + "] windowUpdate", true, this, i2, j2), 0L);
    }

    public final void Y(ErrorCode errorCode, ErrorCode errorCode2, IOException iOException) {
        int i2;
        Object[] objArr;
        cr3.f(errorCode, "connectionCode");
        cr3.f(errorCode2, "streamCode");
        if (si8.h && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST NOT hold lock on " + this);
        }
        try {
            O0(errorCode);
        } catch (IOException unused) {
        }
        synchronized (this) {
            try {
                if (!x0().isEmpty()) {
                    objArr = x0().values().toArray(new o63[0]);
                    if (objArr != null) {
                        x0().clear();
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                    }
                } else {
                    objArr = null;
                }
                dd8 dd8Var = dd8.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        o63[] o63VarArr = (o63[]) objArr;
        if (o63VarArr != null) {
            for (o63 o63Var : o63VarArr) {
                try {
                    o63Var.d(errorCode2, iOException);
                } catch (IOException unused2) {
                }
            }
        }
        try {
            A0().close();
        } catch (IOException unused3) {
        }
        try {
            r0().close();
        } catch (IOException unused4) {
        }
        this.i.o();
        this.j.o();
        this.k.o();
    }

    public final void Z(IOException iOException) {
        ErrorCode errorCode = ErrorCode.PROTOCOL_ERROR;
        Y(errorCode, errorCode, iOException);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Y(ErrorCode.NO_ERROR, ErrorCode.CANCEL, null);
    }

    public final boolean d0() {
        return this.a;
    }

    public final String e0() {
        return this.d;
    }

    public final void flush() {
        this.z.flush();
    }

    public final int g0() {
        return this.e;
    }

    public final c l0() {
        return this.b;
    }

    public final int n0() {
        return this.f;
    }

    public final p57 o0() {
        return this.s;
    }

    public final p57 q0() {
        return this.t;
    }

    public final Socket r0() {
        return this.y;
    }

    public final synchronized o63 w0(int i2) {
        return (o63) this.c.get(Integer.valueOf(i2));
    }

    public final Map x0() {
        return this.c;
    }

    public final long y0() {
        return this.x;
    }

    public final long z0() {
        return this.w;
    }

    /* loaded from: classes5.dex */
    public final class d implements n63.c, tu2 {
        public final n63 a;
        public final /* synthetic */ l63 b;

        /* loaded from: classes5.dex */
        public static final class a extends ix7 {
            public final /* synthetic */ String e;
            public final /* synthetic */ boolean f;
            public final /* synthetic */ l63 g;
            public final /* synthetic */ Ref$ObjectRef h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, boolean z, l63 l63Var, Ref$ObjectRef ref$ObjectRef) {
                super(str, z);
                this.e = str;
                this.f = z;
                this.g = l63Var;
                this.h = ref$ObjectRef;
            }

            @Override // o.ix7
            public long f() {
                this.g.l0().a(this.g, (p57) this.h.element);
                return -1L;
            }
        }

        /* loaded from: classes5.dex */
        public static final class b extends ix7 {
            public final /* synthetic */ String e;
            public final /* synthetic */ boolean f;
            public final /* synthetic */ l63 g;
            public final /* synthetic */ o63 h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str, boolean z, l63 l63Var, o63 o63Var) {
                super(str, z);
                this.e = str;
                this.f = z;
                this.g = l63Var;
                this.h = o63Var;
            }

            @Override // o.ix7
            public long f() {
                try {
                    this.g.l0().b(this.h);
                    return -1L;
                } catch (IOException e) {
                    cr5.a.g().k(cr3.o("Http2Connection.Listener failure for ", this.g.e0()), 4, e);
                    try {
                        this.h.d(ErrorCode.PROTOCOL_ERROR, e);
                        return -1L;
                    } catch (IOException unused) {
                        return -1L;
                    }
                }
            }
        }

        /* loaded from: classes5.dex */
        public static final class c extends ix7 {
            public final /* synthetic */ String e;
            public final /* synthetic */ boolean f;
            public final /* synthetic */ l63 g;
            public final /* synthetic */ int h;
            public final /* synthetic */ int i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(String str, boolean z, l63 l63Var, int i, int i2) {
                super(str, z);
                this.e = str;
                this.f = z;
                this.g = l63Var;
                this.h = i;
                this.i = i2;
            }

            @Override // o.ix7
            public long f() {
                this.g.U0(true, this.h, this.i);
                return -1L;
            }
        }

        /* renamed from: o.l63$d$d */
        /* loaded from: classes5.dex */
        public static final class C0537d extends ix7 {
            public final /* synthetic */ String e;
            public final /* synthetic */ boolean f;
            public final /* synthetic */ d g;
            public final /* synthetic */ boolean h;
            public final /* synthetic */ p57 i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0537d(String str, boolean z, d dVar, boolean z2, p57 p57Var) {
                super(str, z);
                this.e = str;
                this.f = z;
                this.g = dVar;
                this.h = z2;
                this.i = p57Var;
            }

            @Override // o.ix7
            public long f() {
                this.g.e(this.h, this.i);
                return -1L;
            }
        }

        public d(l63 l63Var, n63 n63Var) {
            cr3.f(l63Var, "this$0");
            cr3.f(n63Var, "reader");
            this.b = l63Var;
            this.a = n63Var;
        }

        @Override // o.n63.c
        public void a(boolean z, p57 p57Var) {
            cr3.f(p57Var, "settings");
            this.b.i.i(new C0537d(cr3.o(this.b.e0(), " applyAndAckSettings"), true, this, z, p57Var), 0L);
        }

        @Override // o.n63.c
        public void b(boolean z, int i, ud0 ud0Var, int i2) {
            cr3.f(ud0Var, "source");
            if (this.b.I0(i)) {
                this.b.E0(i, ud0Var, i2, z);
                return;
            }
            o63 w0 = this.b.w0(i);
            if (w0 == null) {
                this.b.W0(i, ErrorCode.PROTOCOL_ERROR);
                long j = i2;
                this.b.R0(j);
                ud0Var.skip(j);
                return;
            }
            w0.w(ud0Var, i2);
            if (z) {
                w0.x(si8.b, true);
            }
        }

        @Override // o.n63.c
        public void c(int i, ErrorCode errorCode) {
            cr3.f(errorCode, "errorCode");
            if (this.b.I0(i)) {
                this.b.H0(i, errorCode);
                return;
            }
            o63 J0 = this.b.J0(i);
            if (J0 != null) {
                J0.y(errorCode);
            }
        }

        @Override // o.n63.c
        public void d(int i, ErrorCode errorCode, ByteString byteString) {
            int i2;
            Object[] array;
            cr3.f(errorCode, "errorCode");
            cr3.f(byteString, "debugData");
            byteString.size();
            l63 l63Var = this.b;
            synchronized (l63Var) {
                i2 = 0;
                array = l63Var.x0().values().toArray(new o63[0]);
                if (array != null) {
                    l63Var.g = true;
                    dd8 dd8Var = dd8.a;
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                }
            }
            o63[] o63VarArr = (o63[]) array;
            int length = o63VarArr.length;
            while (i2 < length) {
                o63 o63Var = o63VarArr[i2];
                i2++;
                if (o63Var.j() > i && o63Var.t()) {
                    o63Var.y(ErrorCode.REFUSED_STREAM);
                    this.b.J0(o63Var.j());
                }
            }
        }

        /* JADX WARN: Type inference failed for: r13v1 */
        /* JADX WARN: Type inference failed for: r13v2, types: [o.p57, T] */
        /* JADX WARN: Type inference failed for: r13v3 */
        public final void e(boolean z, p57 p57Var) {
            ?? r13;
            long c2;
            int i;
            o63[] o63VarArr;
            cr3.f(p57Var, "settings");
            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            p63 A0 = this.b.A0();
            l63 l63Var = this.b;
            synchronized (A0) {
                synchronized (l63Var) {
                    p57 q0 = l63Var.q0();
                    if (z) {
                        r13 = p57Var;
                    } else {
                        p57 p57Var2 = new p57();
                        p57Var2.g(q0);
                        p57Var2.g(p57Var);
                        r13 = p57Var2;
                    }
                    ref$ObjectRef.element = r13;
                    c2 = r13.c() - q0.c();
                    i = 0;
                    if (c2 != 0 && !l63Var.x0().isEmpty()) {
                        Object[] array = l63Var.x0().values().toArray(new o63[0]);
                        if (array != null) {
                            o63VarArr = (o63[]) array;
                            l63Var.N0((p57) ref$ObjectRef.element);
                            l63Var.k.i(new a(cr3.o(l63Var.e0(), " onSettings"), true, l63Var, ref$ObjectRef), 0L);
                            dd8 dd8Var = dd8.a;
                        } else {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                        }
                    }
                    o63VarArr = null;
                    l63Var.N0((p57) ref$ObjectRef.element);
                    l63Var.k.i(new a(cr3.o(l63Var.e0(), " onSettings"), true, l63Var, ref$ObjectRef), 0L);
                    dd8 dd8Var2 = dd8.a;
                }
                try {
                    l63Var.A0().a((p57) ref$ObjectRef.element);
                } catch (IOException e) {
                    l63Var.Z(e);
                }
                dd8 dd8Var3 = dd8.a;
            }
            if (o63VarArr != null) {
                int length = o63VarArr.length;
                while (i < length) {
                    o63 o63Var = o63VarArr[i];
                    i++;
                    synchronized (o63Var) {
                        o63Var.a(c2);
                        dd8 dd8Var4 = dd8.a;
                    }
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [okhttp3.internal.http2.ErrorCode] */
        /* JADX WARN: Type inference failed for: r0v3 */
        /* JADX WARN: Type inference failed for: r0v5, types: [java.io.Closeable, o.n63] */
        public void f() {
            ErrorCode errorCode;
            ErrorCode errorCode2 = ErrorCode.INTERNAL_ERROR;
            IOException e = null;
            try {
                try {
                    this.a.c(this);
                    while (this.a.b(false, this)) {
                    }
                    ErrorCode errorCode3 = ErrorCode.NO_ERROR;
                    try {
                        this.b.Y(errorCode3, ErrorCode.CANCEL, null);
                        errorCode = errorCode3;
                    } catch (IOException e2) {
                        e = e2;
                        ErrorCode errorCode4 = ErrorCode.PROTOCOL_ERROR;
                        l63 l63Var = this.b;
                        l63Var.Y(errorCode4, errorCode4, e);
                        errorCode = l63Var;
                        errorCode2 = this.a;
                        si8.m(errorCode2);
                    }
                } catch (Throwable th) {
                    th = th;
                    this.b.Y(errorCode, errorCode2, e);
                    si8.m(this.a);
                    throw th;
                }
            } catch (IOException e3) {
                e = e3;
            } catch (Throwable th2) {
                th = th2;
                errorCode = errorCode2;
                this.b.Y(errorCode, errorCode2, e);
                si8.m(this.a);
                throw th;
            }
            errorCode2 = this.a;
            si8.m(errorCode2);
        }

        @Override // o.n63.c
        public void headers(boolean z, int i, int i2, List list) {
            cr3.f(list, "headerBlock");
            if (this.b.I0(i)) {
                this.b.F0(i, list, z);
                return;
            }
            l63 l63Var = this.b;
            synchronized (l63Var) {
                o63 w0 = l63Var.w0(i);
                if (w0 == null) {
                    if (l63Var.g) {
                        return;
                    }
                    if (i <= l63Var.g0()) {
                        return;
                    }
                    if (i % 2 == l63Var.n0() % 2) {
                        return;
                    }
                    o63 o63Var = new o63(i, l63Var, false, z, si8.Q(list));
                    l63Var.L0(i);
                    l63Var.x0().put(Integer.valueOf(i), o63Var);
                    ty7 i3 = l63Var.h.i();
                    i3.i(new b(l63Var.e0() + '[' + i + "] onStream", true, l63Var, o63Var), 0L);
                    return;
                }
                dd8 dd8Var = dd8.a;
                w0.x(si8.Q(list), z);
            }
        }

        @Override // o.tu2
        public /* bridge */ /* synthetic */ Object invoke() {
            f();
            return dd8.a;
        }

        @Override // o.n63.c
        public void ping(boolean z, int i, int i2) {
            if (z) {
                l63 l63Var = this.b;
                synchronized (l63Var) {
                    try {
                        if (i == 1) {
                            l63Var.n++;
                        } else if (i == 2) {
                            l63Var.p++;
                        } else {
                            if (i == 3) {
                                l63Var.q++;
                                l63Var.notifyAll();
                            }
                            dd8 dd8Var = dd8.a;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            }
            this.b.i.i(new c(cr3.o(this.b.e0(), " ping"), true, this.b, i, i2), 0L);
        }

        @Override // o.n63.c
        public void pushPromise(int i, int i2, List list) {
            cr3.f(list, "requestHeaders");
            this.b.G0(i2, list);
        }

        @Override // o.n63.c
        public void windowUpdate(int i, long j) {
            if (i == 0) {
                l63 l63Var = this.b;
                synchronized (l63Var) {
                    l63Var.x = l63Var.y0() + j;
                    l63Var.notifyAll();
                    dd8 dd8Var = dd8.a;
                }
                return;
            }
            o63 w0 = this.b.w0(i);
            if (w0 != null) {
                synchronized (w0) {
                    w0.a(j);
                    dd8 dd8Var2 = dd8.a;
                }
            }
        }

        @Override // o.n63.c
        public void ackSettings() {
        }

        @Override // o.n63.c
        public void priority(int i, int i2, int i3, boolean z) {
        }
    }
}
