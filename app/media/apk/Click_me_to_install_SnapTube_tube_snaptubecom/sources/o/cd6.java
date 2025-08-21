package o;

import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.firebase.perf.FirebasePerformance;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import com.snaptube.plugin.HostConfigType;
import java.io.Closeable;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import o.bz8;
import okhttp3.Protocol;
import okio.ByteString;
/* loaded from: classes5.dex */
public final class cd6 implements xy8, bz8.a {
    public final di6 a;
    public final zy8 b;
    public final Random c;
    public final long d;
    public yy8 e;
    public long f;
    public final String g;
    public ig0 h;
    public ix7 i;
    public bz8 j;
    public cz8 k;
    public ty7 l;
    public String m;
    public d n;

    /* renamed from: o  reason: collision with root package name */
    public final ArrayDeque f541o;
    public final ArrayDeque p;
    public long q;
    public boolean r;
    public int s;
    public String t;
    public boolean u;
    public int v;
    public int w;
    public int x;
    public boolean y;
    public static final b z = new b(null);
    public static final List A = uu0.d(Protocol.HTTP_1_1);

    /* loaded from: classes5.dex */
    public static final class a {
        public final int a;
        public final ByteString b;
        public final long c;

        public a(int i, ByteString byteString, long j) {
            this.a = i;
            this.b = byteString;
            this.c = j;
        }

        public final long a() {
            return this.c;
        }

        public final int b() {
            return this.a;
        }

        public final ByteString c() {
            return this.b;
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

    /* loaded from: classes5.dex */
    public static final class c {
        public final int a;
        public final ByteString b;

        public c(int i, ByteString byteString) {
            cr3.f(byteString, "data");
            this.a = i;
            this.b = byteString;
        }

        public final ByteString a() {
            return this.b;
        }

        public final int b() {
            return this.a;
        }
    }

    /* loaded from: classes5.dex */
    public static abstract class d implements Closeable {
        public final boolean a;
        public final ud0 b;
        public final td0 c;

        public d(boolean z, ud0 ud0Var, td0 td0Var) {
            cr3.f(ud0Var, "source");
            cr3.f(td0Var, "sink");
            this.a = z;
            this.b = ud0Var;
            this.c = td0Var;
        }

        public final boolean a() {
            return this.a;
        }

        public final td0 b() {
            return this.c;
        }

        public final ud0 c() {
            return this.b;
        }
    }

    /* loaded from: classes5.dex */
    public final class e extends ix7 {
        public final /* synthetic */ cd6 e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(cd6 cd6Var) {
            super(cr3.o(cd6Var.m, " writer"), false, 2, null);
            cr3.f(cd6Var, "this$0");
            this.e = cd6Var;
        }

        @Override // o.ix7
        public long f() {
            try {
                if (this.e.s()) {
                    return 0L;
                }
                return -1L;
            } catch (IOException e) {
                this.e.l(e, null);
                return -1L;
            }
        }
    }

    /* loaded from: classes5.dex */
    public static final class f implements kg0 {
        public final /* synthetic */ di6 b;

        public f(di6 di6Var) {
            this.b = di6Var;
        }

        @Override // o.kg0
        public void onFailure(ig0 ig0Var, IOException iOException) {
            cr3.f(ig0Var, NotificationCompat.CATEGORY_CALL);
            cr3.f(iOException, "e");
            cd6.this.l(iOException, null);
        }

        @Override // o.kg0
        public void onResponse(ig0 ig0Var, gk6 gk6Var) {
            cr3.f(ig0Var, NotificationCompat.CATEGORY_CALL);
            cr3.f(gk6Var, "response");
            g62 g = gk6Var.g();
            try {
                cd6.this.i(gk6Var, g);
                cr3.c(g);
                d m = g.m();
                yy8 a = yy8.g.a(gk6Var.t());
                cd6.this.e = a;
                if (!cd6.this.o(a)) {
                    cd6 cd6Var = cd6.this;
                    synchronized (cd6Var) {
                        cd6Var.p.clear();
                        cd6Var.close(TTAdConstant.IMAGE_MODE_1010, "unexpected Sec-WebSocket-Extensions in response header");
                    }
                }
                try {
                    cd6.this.n(si8.i + " WebSocket " + this.b.k().u(), m);
                    cd6.this.m().onOpen(cd6.this, gk6Var);
                    cd6.this.p();
                } catch (Exception e) {
                    cd6.this.l(e, null);
                }
            } catch (IOException e2) {
                if (g != null) {
                    g.u();
                }
                cd6.this.l(e2, gk6Var);
                si8.m(gk6Var);
            }
        }
    }

    /* loaded from: classes5.dex */
    public static final class g extends ix7 {
        public final /* synthetic */ String e;
        public final /* synthetic */ cd6 f;
        public final /* synthetic */ long g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str, cd6 cd6Var, long j) {
            super(str, false, 2, null);
            this.e = str;
            this.f = cd6Var;
            this.g = j;
        }

        @Override // o.ix7
        public long f() {
            this.f.t();
            return this.g;
        }
    }

    /* loaded from: classes5.dex */
    public static final class h extends ix7 {
        public final /* synthetic */ String e;
        public final /* synthetic */ boolean f;
        public final /* synthetic */ cd6 g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(String str, boolean z, cd6 cd6Var) {
            super(str, z);
            this.e = str;
            this.f = z;
            this.g = cd6Var;
        }

        @Override // o.ix7
        public long f() {
            this.g.h();
            return -1L;
        }
    }

    public cd6(yy7 yy7Var, di6 di6Var, zy8 zy8Var, Random random, long j, yy8 yy8Var, long j2) {
        cr3.f(yy7Var, "taskRunner");
        cr3.f(di6Var, "originalRequest");
        cr3.f(zy8Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        cr3.f(random, "random");
        this.a = di6Var;
        this.b = zy8Var;
        this.c = random;
        this.d = j;
        this.e = yy8Var;
        this.f = j2;
        this.l = yy7Var.i();
        this.f541o = new ArrayDeque();
        this.p = new ArrayDeque();
        this.s = -1;
        if (cr3.a(FirebasePerformance.HttpMethod.GET, di6Var.h())) {
            ByteString.a aVar = ByteString.Companion;
            byte[] bArr = new byte[16];
            random.nextBytes(bArr);
            dd8 dd8Var = dd8.a;
            this.g = ByteString.a.h(aVar, bArr, 0, 0, 3, null).base64();
            return;
        }
        throw new IllegalArgumentException(cr3.o("Request must be GET: ", di6Var.h()).toString());
    }

    @Override // o.bz8.a
    public void a(ByteString byteString) {
        cr3.f(byteString, "bytes");
        this.b.onMessage(this, byteString);
    }

    @Override // o.bz8.a
    public synchronized void b(ByteString byteString) {
        try {
            cr3.f(byteString, "payload");
            if (!this.u && (!this.r || !this.p.isEmpty())) {
                this.f541o.add(byteString);
                q();
                this.w++;
            }
        } finally {
        }
    }

    @Override // o.bz8.a
    public synchronized void c(ByteString byteString) {
        cr3.f(byteString, "payload");
        this.x++;
        this.y = false;
    }

    @Override // o.xy8
    public boolean close(int i, String str) {
        return j(i, str, ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS);
    }

    public void h() {
        ig0 ig0Var = this.h;
        cr3.c(ig0Var);
        ig0Var.cancel();
    }

    public final void i(gk6 gk6Var, g62 g62Var) {
        cr3.f(gk6Var, "response");
        if (gk6Var.f() == 101) {
            String o2 = gk6.o(gk6Var, "Connection", null, 2, null);
            if (wq7.x("Upgrade", o2, true)) {
                String o3 = gk6.o(gk6Var, "Upgrade", null, 2, null);
                if (wq7.x("websocket", o3, true)) {
                    String o4 = gk6.o(gk6Var, "Sec-WebSocket-Accept", null, 2, null);
                    String base64 = ByteString.Companion.d(cr3.o(this.g, "258EAFA5-E914-47DA-95CA-C5AB0DC85B11")).sha1().base64();
                    if (cr3.a(base64, o4)) {
                        if (g62Var != null) {
                            return;
                        }
                        throw new ProtocolException("Web Socket exchange missing: bad interceptor?");
                    }
                    throw new ProtocolException("Expected 'Sec-WebSocket-Accept' header value '" + base64 + "' but was '" + ((Object) o4) + '\'');
                }
                throw new ProtocolException("Expected 'Upgrade' header value 'websocket' but was '" + ((Object) o3) + '\'');
            }
            throw new ProtocolException("Expected 'Connection' header value 'Upgrade' but was '" + ((Object) o2) + '\'');
        }
        throw new ProtocolException("Expected HTTP 101 response but was '" + gk6Var.f() + ' ' + gk6Var.v() + '\'');
    }

    public final synchronized boolean j(int i, String str, long j) {
        ByteString byteString;
        try {
            az8.a.c(i);
            if (str != null) {
                byteString = ByteString.Companion.d(str);
                if (byteString.size() > 123) {
                    throw new IllegalArgumentException(cr3.o("reason.size() > 123: ", str).toString());
                }
            } else {
                byteString = null;
            }
            if (!this.u && !this.r) {
                this.r = true;
                this.p.add(new a(i, byteString, j));
                q();
                return true;
            }
            return false;
        } finally {
        }
    }

    public final void k(ee5 ee5Var) {
        cr3.f(ee5Var, HostConfigType.CLIENT);
        if (this.a.d("Sec-WebSocket-Extensions") != null) {
            l(new ProtocolException("Request header not permitted: 'Sec-WebSocket-Extensions'"), null);
            return;
        }
        ee5 c2 = ee5Var.y().i(a52.b).Q(A).c();
        di6 b2 = this.a.i().h("Upgrade", "websocket").h("Connection", "Upgrade").h("Sec-WebSocket-Key", this.g).h("Sec-WebSocket-Version", "13").h("Sec-WebSocket-Extensions", "permessage-deflate").b();
        oc6 oc6Var = new oc6(c2, b2, true);
        this.h = oc6Var;
        cr3.c(oc6Var);
        oc6Var.d(new f(b2));
    }

    public final void l(Exception exc, gk6 gk6Var) {
        cr3.f(exc, "e");
        synchronized (this) {
            if (this.u) {
                return;
            }
            this.u = true;
            d dVar = this.n;
            this.n = null;
            bz8 bz8Var = this.j;
            this.j = null;
            cz8 cz8Var = this.k;
            this.k = null;
            this.l.o();
            dd8 dd8Var = dd8.a;
            try {
                this.b.onFailure(this, exc, gk6Var);
            } finally {
                if (dVar != null) {
                    si8.m(dVar);
                }
                if (bz8Var != null) {
                    si8.m(bz8Var);
                }
                if (cz8Var != null) {
                    si8.m(cz8Var);
                }
            }
        }
    }

    public final zy8 m() {
        return this.b;
    }

    public final void n(String str, d dVar) {
        cr3.f(str, "name");
        cr3.f(dVar, "streams");
        yy8 yy8Var = this.e;
        cr3.c(yy8Var);
        synchronized (this) {
            try {
                this.m = str;
                this.n = dVar;
                this.k = new cz8(dVar.a(), dVar.b(), this.c, yy8Var.a, yy8Var.a(dVar.a()), this.f);
                this.i = new e(this);
                long j = this.d;
                if (j != 0) {
                    long nanos = TimeUnit.MILLISECONDS.toNanos(j);
                    this.l.i(new g(cr3.o(str, " ping"), this, nanos), nanos);
                }
                if (!this.p.isEmpty()) {
                    q();
                }
                dd8 dd8Var = dd8.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.j = new bz8(dVar.a(), dVar.c(), this, yy8Var.a, yy8Var.a(!dVar.a()));
    }

    public final boolean o(yy8 yy8Var) {
        if (yy8Var.f || yy8Var.b != null) {
            return false;
        }
        if (yy8Var.d != null && !new pp3(8, 15).i(yy8Var.d.intValue())) {
            return false;
        }
        return true;
    }

    @Override // o.bz8.a
    public void onReadClose(int i, String str) {
        d dVar;
        bz8 bz8Var;
        cz8 cz8Var;
        cr3.f(str, "reason");
        if (i != -1) {
            synchronized (this) {
                try {
                    if (this.s == -1) {
                        this.s = i;
                        this.t = str;
                        dVar = null;
                        if (this.r && this.p.isEmpty()) {
                            d dVar2 = this.n;
                            this.n = null;
                            bz8Var = this.j;
                            this.j = null;
                            cz8Var = this.k;
                            this.k = null;
                            this.l.o();
                            dVar = dVar2;
                        } else {
                            bz8Var = null;
                            cz8Var = null;
                        }
                        dd8 dd8Var = dd8.a;
                    } else {
                        throw new IllegalStateException("already closed".toString());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            try {
                this.b.onClosing(this, i, str);
                if (dVar != null) {
                    this.b.onClosed(this, i, str);
                }
                if (cz8Var == null) {
                    return;
                }
                return;
            } finally {
                if (dVar != null) {
                    si8.m(dVar);
                }
                if (bz8Var != null) {
                    si8.m(bz8Var);
                }
                if (cz8Var != null) {
                    si8.m(cz8Var);
                }
            }
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    @Override // o.bz8.a
    public void onReadMessage(String str) {
        cr3.f(str, "text");
        this.b.onMessage(this, str);
    }

    public final void p() {
        while (this.s == -1) {
            bz8 bz8Var = this.j;
            cr3.c(bz8Var);
            bz8Var.a();
        }
    }

    public final void q() {
        if (si8.h && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST hold lock on " + this);
        }
        ix7 ix7Var = this.i;
        if (ix7Var != null) {
            ty7.j(this.l, ix7Var, 0L, 2, null);
        }
    }

    public final synchronized boolean r(ByteString byteString, int i) {
        if (!this.u && !this.r) {
            if (this.q + byteString.size() > 16777216) {
                close(1001, null);
                return false;
            }
            this.q += byteString.size();
            this.p.add(new c(i, byteString));
            q();
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0073 A[Catch: all -> 0x007c, TRY_ENTER, TryCatch #2 {all -> 0x007c, blocks: (B:29:0x0073, B:32:0x007e, B:34:0x0082, B:35:0x0092, B:37:0x00a1, B:42:0x00a6, B:44:0x00aa, B:46:0x00bc, B:57:0x00d7, B:58:0x00dc, B:36:0x0093), top: B:73:0x0071 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x007e A[Catch: all -> 0x007c, TryCatch #2 {all -> 0x007c, blocks: (B:29:0x0073, B:32:0x007e, B:34:0x0082, B:35:0x0092, B:37:0x00a1, B:42:0x00a6, B:44:0x00aa, B:46:0x00bc, B:57:0x00d7, B:58:0x00dc, B:36:0x0093), top: B:73:0x0071 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00c7 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00cd A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d3 A[DONT_GENERATE] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean s() {
        /*
            Method dump skipped, instructions count: 242
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o.cd6.s():boolean");
    }

    @Override // o.xy8
    public boolean send(String str) {
        cr3.f(str, "text");
        return r(ByteString.Companion.d(str), 1);
    }

    public final void t() {
        int i;
        synchronized (this) {
            try {
                if (this.u) {
                    return;
                }
                cz8 cz8Var = this.k;
                if (cz8Var == null) {
                    return;
                }
                if (this.y) {
                    i = this.v;
                } else {
                    i = -1;
                }
                this.v++;
                this.y = true;
                dd8 dd8Var = dd8.a;
                if (i != -1) {
                    l(new SocketTimeoutException("sent ping but didn't receive pong within " + this.d + "ms (after " + (i - 1) + " successful ping/pongs)"), null);
                    return;
                }
                try {
                    cz8Var.d(ByteString.EMPTY);
                } catch (IOException e2) {
                    l(e2, null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
