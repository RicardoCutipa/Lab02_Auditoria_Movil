package o;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import o.b23;
import o.gk6;
import o.iq3;
import o.sf0;
import okhttp3.Protocol;
import org.jsoup.helper.HttpConnection;
/* loaded from: classes5.dex */
public final class mf0 implements iq3 {
    public static final a b = new a(null);
    public final ef0 a;

    /* loaded from: classes5.dex */
    public static final class a {
        public a() {
        }

        public final b23 c(b23 b23Var, b23 b23Var2) {
            b23.a aVar = new b23.a();
            int size = b23Var.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size) {
                int i3 = i2 + 1;
                String b = b23Var.b(i2);
                String g = b23Var.g(i2);
                if ((!wq7.x("Warning", b, true) || !wq7.M(g, "1", false, 2, null)) && (d(b) || !e(b) || b23Var2.a(b) == null)) {
                    aVar.d(b, g);
                }
                i2 = i3;
            }
            int size2 = b23Var2.size();
            while (i < size2) {
                int i4 = i + 1;
                String b2 = b23Var2.b(i);
                if (!d(b2) && e(b2)) {
                    aVar.d(b2, b23Var2.g(i));
                }
                i = i4;
            }
            return aVar.f();
        }

        public final boolean d(String str) {
            if (wq7.x("Content-Length", str, true) || wq7.x(HttpConnection.CONTENT_ENCODING, str, true) || wq7.x("Content-Type", str, true)) {
                return true;
            }
            return false;
        }

        public final boolean e(String str) {
            if (!wq7.x("Connection", str, true) && !wq7.x("Keep-Alive", str, true) && !wq7.x("Proxy-Authenticate", str, true) && !wq7.x("Proxy-Authorization", str, true) && !wq7.x("TE", str, true) && !wq7.x("Trailers", str, true) && !wq7.x("Transfer-Encoding", str, true) && !wq7.x("Upgrade", str, true)) {
                return true;
            }
            return false;
        }

        public final gk6 f(gk6 gk6Var) {
            hk6 a;
            if (gk6Var == null) {
                a = null;
            } else {
                a = gk6Var.a();
            }
            if (a != null) {
                return gk6Var.x().b(null).c();
            }
            return gk6Var;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes5.dex */
    public static final class b implements bi7 {
        public boolean a;
        public final /* synthetic */ ud0 b;
        public final /* synthetic */ qf0 c;
        public final /* synthetic */ td0 d;

        public b(ud0 ud0Var, qf0 qf0Var, td0 td0Var) {
            this.b = ud0Var;
            this.c = qf0Var;
            this.d = td0Var;
        }

        @Override // o.bi7, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (!this.a && !si8.s(this, 100, TimeUnit.MILLISECONDS)) {
                this.a = true;
                this.c.abort();
            }
            this.b.close();
        }

        @Override // o.bi7
        public long read(qd0 qd0Var, long j) {
            cr3.f(qd0Var, "sink");
            try {
                long read = this.b.read(qd0Var, j);
                if (read == -1) {
                    if (!this.a) {
                        this.a = true;
                        this.d.close();
                    }
                    return -1L;
                }
                qd0Var.g(this.d.A(), qd0Var.x() - read, read);
                this.d.emitCompleteSegments();
                return read;
            } catch (IOException e) {
                if (!this.a) {
                    this.a = true;
                    this.c.abort();
                }
                throw e;
            }
        }

        @Override // o.bi7
        public l38 timeout() {
            return this.b.timeout();
        }
    }

    public mf0(ef0 ef0Var) {
        this.a = ef0Var;
    }

    public final gk6 a(qf0 qf0Var, gk6 gk6Var) {
        if (qf0Var == null) {
            return gk6Var;
        }
        zc7 body = qf0Var.body();
        hk6 a2 = gk6Var.a();
        cr3.c(a2);
        b bVar = new b(a2.source(), qf0Var, se5.c(body));
        return gk6Var.x().b(new tc6(gk6.o(gk6Var, "Content-Type", null, 2, null), gk6Var.a().contentLength(), se5.d(bVar))).c();
    }

    @Override // o.iq3
    public gk6 intercept(iq3.a aVar) {
        gk6 b2;
        oc6 oc6Var;
        hk6 a2;
        hk6 a3;
        cr3.f(aVar, "chain");
        ig0 call = aVar.call();
        ef0 ef0Var = this.a;
        a52 a52Var = null;
        if (ef0Var == null) {
            b2 = null;
        } else {
            b2 = ef0Var.b(aVar.request());
        }
        sf0 b3 = new sf0.b(System.currentTimeMillis(), aVar.request(), b2).b();
        di6 b4 = b3.b();
        gk6 a4 = b3.a();
        ef0 ef0Var2 = this.a;
        if (ef0Var2 != null) {
            ef0Var2.o(b3);
        }
        if (call instanceof oc6) {
            oc6Var = (oc6) call;
        } else {
            oc6Var = null;
        }
        if (oc6Var != null) {
            a52Var = oc6Var.m();
        }
        if (a52Var == null) {
            a52Var = a52.b;
        }
        if (b2 != null && a4 == null && (a3 = b2.a()) != null) {
            si8.m(a3);
        }
        if (b4 == null && a4 == null) {
            gk6 c = new gk6.a().t(aVar.request()).q(Protocol.HTTP_1_1).g(PglCryptUtils.BASE64_FAILED).n("Unsatisfiable Request (only-if-cached)").b(si8.c).u(-1L).r(System.currentTimeMillis()).c();
            a52Var.A(call, c);
            return c;
        } else if (b4 == null) {
            cr3.c(a4);
            gk6 c2 = a4.x().d(b.f(a4)).c();
            a52Var.b(call, c2);
            return c2;
        } else {
            if (a4 != null) {
                a52Var.a(call, a4);
            } else if (this.a != null) {
                a52Var.c(call);
            }
            try {
                gk6 a5 = aVar.a(b4);
                if (a5 == null && b2 != null && a2 != null) {
                }
                if (a4 != null) {
                    if (a5 != null && a5.f() == 304) {
                        gk6.a x = a4.x();
                        a aVar2 = b;
                        gk6 c3 = x.l(aVar2.c(a4.t(), a5.t())).u(a5.d0()).r(a5.Y()).d(aVar2.f(a4)).o(aVar2.f(a5)).c();
                        hk6 a6 = a5.a();
                        cr3.c(a6);
                        a6.close();
                        ef0 ef0Var3 = this.a;
                        cr3.c(ef0Var3);
                        ef0Var3.m();
                        this.a.r(a4, c3);
                        a52Var.b(call, c3);
                        return c3;
                    }
                    hk6 a7 = a4.a();
                    if (a7 != null) {
                        si8.m(a7);
                    }
                }
                cr3.c(a5);
                gk6.a x2 = a5.x();
                a aVar3 = b;
                gk6 c4 = x2.d(aVar3.f(a4)).o(aVar3.f(a5)).c();
                if (this.a != null) {
                    if (d73.b(c4) && sf0.c.a(c4, b4)) {
                        gk6 a8 = a(this.a.f(c4), c4);
                        if (a4 != null) {
                            a52Var.c(call);
                        }
                        return a8;
                    } else if (e73.a.a(b4.h())) {
                        try {
                            this.a.g(b4);
                        } catch (IOException unused) {
                        }
                    }
                }
                return c4;
            } finally {
                if (b2 != null && (a2 = b2.a()) != null) {
                    si8.m(a2);
                }
            }
        }
    }
}
