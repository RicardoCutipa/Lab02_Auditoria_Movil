package m5;

import g5.b0;
import g5.p;
import g5.r;
import g5.v;
import g5.x;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;
import m5.p;
/* compiled from: Http2Codec.java */
/* loaded from: classes.dex */
public final class e implements k5.c {

    /* renamed from: f  reason: collision with root package name */
    public static final List<String> f2546f = h5.c.n("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", ":method", ":path", ":scheme", ":authority");

    /* renamed from: g  reason: collision with root package name */
    public static final List<String> f2547g = h5.c.n("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade");

    /* renamed from: a  reason: collision with root package name */
    public final r.a f2548a;

    /* renamed from: b  reason: collision with root package name */
    public final j5.f f2549b;

    /* renamed from: c  reason: collision with root package name */
    public final g f2550c;

    /* renamed from: d  reason: collision with root package name */
    public p f2551d;
    public final v e;

    /* compiled from: Http2Codec.java */
    /* loaded from: classes.dex */
    public class a extends q5.i {

        /* renamed from: b  reason: collision with root package name */
        public boolean f2552b;

        /* renamed from: c  reason: collision with root package name */
        public long f2553c;

        public a(p.b bVar) {
            super(bVar);
            this.f2552b = false;
            this.f2553c = 0L;
        }

        @Override // q5.i, q5.w, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            super.close();
            if (!this.f2552b) {
                this.f2552b = true;
                e eVar = e.this;
                eVar.f2549b.i(false, eVar, null);
            }
        }

        @Override // q5.w
        public final long p(q5.d dVar, long j6) {
            try {
                long p2 = this.f4146a.p(dVar, j6);
                if (p2 > 0) {
                    this.f2553c += p2;
                }
                return p2;
            } catch (IOException e) {
                if (!this.f2552b) {
                    this.f2552b = true;
                    e eVar = e.this;
                    eVar.f2549b.i(false, eVar, e);
                }
                throw e;
            }
        }
    }

    public e(g5.u uVar, k5.f fVar, j5.f fVar2, g gVar) {
        this.f2548a = fVar;
        this.f2549b = fVar2;
        this.f2550c = gVar;
        List<v> list = uVar.f1696c;
        v vVar = v.f1747f;
        this.e = list.contains(vVar) ? vVar : v.e;
    }

    @Override // k5.c
    public final q5.v a(x xVar, long j6) {
        p pVar = this.f2551d;
        synchronized (pVar) {
            if (!pVar.f2621f && !pVar.e()) {
                throw new IllegalStateException("reply before requesting the sink");
            }
        }
        return pVar.f2623h;
    }

    @Override // k5.c
    public final k5.g b(b0 b0Var) {
        this.f2549b.f2131f.getClass();
        String m6 = b0Var.m("Content-Type");
        long a6 = k5.e.a(b0Var);
        a aVar = new a(this.f2551d.f2622g);
        Logger logger = q5.p.f4160a;
        return new k5.g(m6, a6, new q5.r(aVar));
    }

    @Override // k5.c
    public final void c() {
        p pVar = this.f2551d;
        synchronized (pVar) {
            if (!pVar.f2621f && !pVar.e()) {
                throw new IllegalStateException("reply before requesting the sink");
            }
        }
        pVar.f2623h.close();
    }

    @Override // k5.c
    public final void cancel() {
        p pVar = this.f2551d;
        if (pVar != null && pVar.d(6)) {
            pVar.f2620d.K(pVar.f2619c, 6);
        }
    }

    @Override // k5.c
    public final void d() {
        this.f2550c.flush();
    }

    @Override // k5.c
    public final void e(x xVar) {
        boolean z5;
        int i6;
        p pVar;
        if (this.f2551d != null) {
            return;
        }
        boolean z6 = false;
        if (xVar.f1761d != null) {
            z5 = true;
        } else {
            z5 = false;
        }
        g5.p pVar2 = xVar.f1760c;
        ArrayList arrayList = new ArrayList((pVar2.f1659a.length / 2) + 4);
        arrayList.add(new b(b.f2519f, xVar.f1759b));
        arrayList.add(new b(b.f2520g, k5.h.a(xVar.f1758a)));
        String a6 = xVar.a("Host");
        if (a6 != null) {
            arrayList.add(new b(b.f2522i, a6));
        }
        arrayList.add(new b(b.f2521h, xVar.f1758a.f1662a));
        int length = pVar2.f1659a.length / 2;
        for (int i7 = 0; i7 < length; i7++) {
            q5.g i8 = q5.g.i(pVar2.d(i7).toLowerCase(Locale.US));
            if (!f2546f.contains(i8.r())) {
                arrayList.add(new b(i8, pVar2.f(i7)));
            }
        }
        g gVar = this.f2550c;
        boolean z7 = !z5;
        synchronized (gVar.f2575r) {
            synchronized (gVar) {
                if (gVar.f2563f > 1073741823) {
                    gVar.H(5);
                }
                if (!gVar.f2564g) {
                    i6 = gVar.f2563f;
                    gVar.f2563f = i6 + 2;
                    pVar = new p(i6, gVar, z7, false, null);
                    z6 = (!z5 || gVar.f2570m == 0 || pVar.f2618b == 0) ? true : true;
                    if (pVar.f()) {
                        gVar.f2561c.put(Integer.valueOf(i6), pVar);
                    }
                } else {
                    throw new m5.a();
                }
            }
            q qVar = gVar.f2575r;
            synchronized (qVar) {
                if (!qVar.e) {
                    qVar.G(i6, arrayList, z7);
                } else {
                    throw new IOException("closed");
                }
            }
        }
        if (z6) {
            q qVar2 = gVar.f2575r;
            synchronized (qVar2) {
                if (!qVar2.e) {
                    qVar2.f2638a.flush();
                } else {
                    throw new IOException("closed");
                }
            }
        }
        this.f2551d = pVar;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        pVar.f2624i.g(((k5.f) this.f2548a).f2192j, timeUnit);
        this.f2551d.f2625j.g(((k5.f) this.f2548a).f2193k, timeUnit);
    }

    @Override // k5.c
    public final b0.a f(boolean z5) {
        g5.p pVar;
        p pVar2 = this.f2551d;
        synchronized (pVar2) {
            pVar2.f2624i.i();
            while (pVar2.e.isEmpty() && pVar2.f2626k == 0) {
                pVar2.g();
            }
            pVar2.f2624i.o();
            if (!pVar2.e.isEmpty()) {
                pVar = (g5.p) pVar2.e.removeFirst();
            } else {
                throw new u(pVar2.f2626k);
            }
        }
        v vVar = this.e;
        ArrayList arrayList = new ArrayList(20);
        int length = pVar.f1659a.length / 2;
        r0.i iVar = null;
        for (int i6 = 0; i6 < length; i6++) {
            String d2 = pVar.d(i6);
            String f6 = pVar.f(i6);
            if (d2.equals(":status")) {
                iVar = r0.i.a("HTTP/1.1 " + f6);
            } else if (!f2547g.contains(d2)) {
                h5.a.f1845a.getClass();
                arrayList.add(d2);
                arrayList.add(f6.trim());
            }
        }
        if (iVar != null) {
            b0.a aVar = new b0.a();
            aVar.f1558b = vVar;
            aVar.f1559c = iVar.f4235b;
            aVar.f1560d = (String) iVar.f4237d;
            p.a aVar2 = new p.a();
            Collections.addAll(aVar2.f1660a, (String[]) arrayList.toArray(new String[arrayList.size()]));
            aVar.f1561f = aVar2;
            if (z5) {
                h5.a.f1845a.getClass();
                if (aVar.f1559c == 100) {
                    return null;
                }
            }
            return aVar;
        }
        throw new ProtocolException("Expected ':status' header not present");
    }
}
