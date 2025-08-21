package o;

import java.io.PrintStream;
import rx.b;
import rx.c;
import rx.e;
/* loaded from: classes5.dex */
public abstract class xm6 {
    public static volatile boolean a;
    public static volatile w3 b;
    public static volatile pu2 c;
    public static volatile pu2 d;
    public static volatile pu2 e;
    public static volatile qu2 f;
    public static volatile qu2 g;
    public static volatile qu2 h;
    public static volatile pu2 i;
    public static volatile pu2 j;
    public static volatile pu2 k;
    public static volatile pu2 l;
    public static volatile pu2 m;
    public static volatile ou2 n;

    /* renamed from: o  reason: collision with root package name */
    public static volatile pu2 f680o;
    public static volatile pu2 p;
    public static volatile pu2 q;
    public static volatile pu2 r;
    public static volatile pu2 s;
    public static volatile pu2 t;

    /* loaded from: classes5.dex */
    public static class a implements pu2 {
        @Override // o.pu2
        /* renamed from: a */
        public Throwable call(Throwable th) {
            return an6.c().g().c(th);
        }
    }

    /* loaded from: classes5.dex */
    public static class b implements pu2 {
        @Override // o.pu2
        /* renamed from: a */
        public c.b call(c.b bVar) {
            return an6.c().g().b(bVar);
        }
    }

    /* loaded from: classes5.dex */
    public static class c implements pu2 {
        @Override // o.pu2
        /* renamed from: a */
        public Throwable call(Throwable th) {
            return an6.c().a().c(th);
        }
    }

    /* loaded from: classes5.dex */
    public static class d implements pu2 {
        public b.i a(b.i iVar) {
            an6.c().a().b(iVar);
            return null;
        }

        @Override // o.pu2
        public /* bridge */ /* synthetic */ Object call(Object obj) {
            j58.a(obj);
            a(null);
            return null;
        }
    }

    /* loaded from: classes5.dex */
    public static class e implements pu2 {
        @Override // o.pu2
        /* renamed from: a */
        public c.a call(c.a aVar) {
            return an6.c().d().a(aVar);
        }
    }

    /* loaded from: classes5.dex */
    public static class f implements pu2 {
        @Override // o.pu2
        /* renamed from: a */
        public e.c call(e.c cVar) {
            return an6.c().g().a(cVar);
        }
    }

    /* loaded from: classes5.dex */
    public static class g implements pu2 {
        @Override // o.pu2
        /* renamed from: a */
        public b.h call(b.h hVar) {
            return an6.c().a().a(hVar);
        }
    }

    /* loaded from: classes5.dex */
    public static class h implements w3 {
        @Override // o.w3
        /* renamed from: a */
        public void call(Throwable th) {
            an6.c().b().a(th);
        }
    }

    /* loaded from: classes5.dex */
    public static class i implements qu2 {
        @Override // o.qu2
        /* renamed from: b */
        public c.a a(rx.c cVar, c.a aVar) {
            return an6.c().d().e(cVar, aVar);
        }
    }

    /* loaded from: classes5.dex */
    public static class j implements pu2 {
        @Override // o.pu2
        /* renamed from: a */
        public qr7 call(qr7 qr7Var) {
            return an6.c().d().d(qr7Var);
        }
    }

    /* loaded from: classes5.dex */
    public static class k implements qu2 {
        @Override // o.qu2
        /* renamed from: b */
        public e.c a(rx.e eVar, e.c cVar) {
            dn6 g = an6.c().g();
            if (g == en6.f()) {
                return cVar;
            }
            return new fc7(g.e(eVar, new wc7(cVar)));
        }
    }

    /* loaded from: classes5.dex */
    public static class l implements pu2 {
        @Override // o.pu2
        /* renamed from: a */
        public qr7 call(qr7 qr7Var) {
            return an6.c().g().d(qr7Var);
        }
    }

    /* loaded from: classes5.dex */
    public static class m implements qu2 {
        @Override // o.qu2
        /* renamed from: b */
        public b.h a(rx.b bVar, b.h hVar) {
            return an6.c().a().d(bVar, hVar);
        }
    }

    /* loaded from: classes5.dex */
    public static class n implements pu2 {
        @Override // o.pu2
        /* renamed from: a */
        public v3 call(v3 v3Var) {
            return an6.c().f().k(v3Var);
        }
    }

    /* loaded from: classes5.dex */
    public static class o implements pu2 {
        @Override // o.pu2
        /* renamed from: a */
        public Throwable call(Throwable th) {
            return an6.c().d().c(th);
        }
    }

    /* loaded from: classes5.dex */
    public static class p implements pu2 {
        @Override // o.pu2
        /* renamed from: a */
        public c.b call(c.b bVar) {
            return an6.c().d().b(bVar);
        }
    }

    static {
        b();
    }

    public static ou2 a() {
        return n;
    }

    public static void b() {
        b = new h();
        f = new i();
        l = new j();
        g = new k();
        m = new l();
        h = new m();
        k = new n();
        f680o = new o();
        r = new p();
        p = new a();
        s = new b();
        q = new c();
        t = new d();
        c();
    }

    public static void c() {
        c = new e();
        d = new f();
        e = new g();
    }

    public static Throwable d(Throwable th) {
        pu2 pu2Var = q;
        if (pu2Var != null) {
            return (Throwable) pu2Var.call(th);
        }
        return th;
    }

    public static b.h e(rx.b bVar, b.h hVar) {
        qu2 qu2Var = h;
        if (qu2Var != null) {
            return (b.h) qu2Var.a(bVar, hVar);
        }
        return hVar;
    }

    public static rx.d f(rx.d dVar) {
        pu2 pu2Var = i;
        if (pu2Var != null) {
            return (rx.d) pu2Var.call(dVar);
        }
        return dVar;
    }

    public static b.h g(b.h hVar) {
        pu2 pu2Var = e;
        if (pu2Var != null) {
            return (b.h) pu2Var.call(hVar);
        }
        return hVar;
    }

    public static c.a h(c.a aVar) {
        pu2 pu2Var = c;
        if (pu2Var != null) {
            return (c.a) pu2Var.call(aVar);
        }
        return aVar;
    }

    public static e.c i(e.c cVar) {
        pu2 pu2Var = d;
        if (pu2Var != null) {
            return (e.c) pu2Var.call(cVar);
        }
        return cVar;
    }

    public static void j(Throwable th) {
        w3 w3Var = b;
        if (w3Var != null) {
            try {
                w3Var.call(th);
                return;
            } catch (Throwable th2) {
                PrintStream printStream = System.err;
                printStream.println("The onError handler threw an Exception. It shouldn't. => " + th2.getMessage());
                th2.printStackTrace();
                u(th2);
            }
        }
        u(th);
    }

    public static rx.d k(rx.d dVar) {
        pu2 pu2Var = j;
        if (pu2Var != null) {
            return (rx.d) pu2Var.call(dVar);
        }
        return dVar;
    }

    public static Throwable l(Throwable th) {
        pu2 pu2Var = f680o;
        if (pu2Var != null) {
            return (Throwable) pu2Var.call(th);
        }
        return th;
    }

    public static c.b m(c.b bVar) {
        pu2 pu2Var = r;
        if (pu2Var != null) {
            return (c.b) pu2Var.call(bVar);
        }
        return bVar;
    }

    public static qr7 n(qr7 qr7Var) {
        pu2 pu2Var = l;
        if (pu2Var != null) {
            return (qr7) pu2Var.call(qr7Var);
        }
        return qr7Var;
    }

    public static c.a o(rx.c cVar, c.a aVar) {
        qu2 qu2Var = f;
        if (qu2Var != null) {
            return (c.a) qu2Var.a(cVar, aVar);
        }
        return aVar;
    }

    public static v3 p(v3 v3Var) {
        pu2 pu2Var = k;
        if (pu2Var != null) {
            return (v3) pu2Var.call(v3Var);
        }
        return v3Var;
    }

    public static Throwable q(Throwable th) {
        pu2 pu2Var = p;
        if (pu2Var != null) {
            return (Throwable) pu2Var.call(th);
        }
        return th;
    }

    public static qr7 r(qr7 qr7Var) {
        pu2 pu2Var = m;
        if (pu2Var != null) {
            return (qr7) pu2Var.call(qr7Var);
        }
        return qr7Var;
    }

    public static e.c s(rx.e eVar, e.c cVar) {
        qu2 qu2Var = g;
        if (qu2Var != null) {
            return (e.c) qu2Var.a(eVar, cVar);
        }
        return cVar;
    }

    public static void t(pu2 pu2Var) {
        if (a) {
            return;
        }
        c = pu2Var;
    }

    public static void u(Throwable th) {
        Thread currentThread = Thread.currentThread();
        currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, th);
    }
}
