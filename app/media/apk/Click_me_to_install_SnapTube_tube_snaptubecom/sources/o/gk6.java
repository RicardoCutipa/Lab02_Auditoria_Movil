package o;

import com.snaptube.extractor.pluginlib.models.Format;
import com.vungle.ads.internal.ui.AdActivity;
import java.io.Closeable;
import java.util.List;
import o.b23;
import okhttp3.Handshake;
import okhttp3.Protocol;
/* loaded from: classes5.dex */
public final class gk6 implements Closeable {
    public final di6 a;
    public final Protocol b;
    public final String c;
    public final int d;
    public final Handshake e;
    public final b23 f;
    public final hk6 g;
    public final gk6 h;
    public final gk6 i;
    public final gk6 j;
    public final long k;
    public final long l;
    public final g62 m;
    public gf0 n;

    public gk6(di6 di6Var, Protocol protocol, String str, int i, Handshake handshake, b23 b23Var, hk6 hk6Var, gk6 gk6Var, gk6 gk6Var2, gk6 gk6Var3, long j, long j2, g62 g62Var) {
        cr3.f(di6Var, AdActivity.REQUEST_KEY_EXTRA);
        cr3.f(protocol, "protocol");
        cr3.f(str, "message");
        cr3.f(b23Var, Format.Fields.HEADERS);
        this.a = di6Var;
        this.b = protocol;
        this.c = str;
        this.d = i;
        this.e = handshake;
        this.f = b23Var;
        this.g = hk6Var;
        this.h = gk6Var;
        this.i = gk6Var2;
        this.j = gk6Var3;
        this.k = j;
        this.l = j2;
        this.m = g62Var;
    }

    public static /* synthetic */ String o(gk6 gk6Var, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        return gk6Var.m(str, str2);
    }

    public final Protocol U() {
        return this.b;
    }

    public final long Y() {
        return this.l;
    }

    public final di6 Z() {
        return this.a;
    }

    public final hk6 a() {
        return this.g;
    }

    public final gf0 b() {
        gf0 gf0Var = this.n;
        if (gf0Var == null) {
            gf0 b = gf0.n.b(this.f);
            this.n = b;
            return b;
        }
        return gf0Var;
    }

    public final gk6 c() {
        return this.i;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        hk6 hk6Var = this.g;
        if (hk6Var != null) {
            hk6Var.close();
            return;
        }
        throw new IllegalStateException("response is not eligible for a body and must not be closed".toString());
    }

    public final List d() {
        String str;
        b23 b23Var = this.f;
        int i = this.d;
        if (i != 401) {
            if (i != 407) {
                return vu0.j();
            }
            str = "Proxy-Authenticate";
        } else {
            str = "WWW-Authenticate";
        }
        return d73.a(b23Var, str);
    }

    public final long d0() {
        return this.k;
    }

    public final int f() {
        return this.d;
    }

    public final g62 g() {
        return this.m;
    }

    public final boolean isSuccessful() {
        int i = this.d;
        if (200 > i || i >= 300) {
            return false;
        }
        return true;
    }

    public final Handshake k() {
        return this.e;
    }

    public final String l(String str) {
        cr3.f(str, "name");
        return o(this, str, null, 2, null);
    }

    public final String m(String str, String str2) {
        cr3.f(str, "name");
        String a2 = this.f.a(str);
        if (a2 != null) {
            return a2;
        }
        return str2;
    }

    public final List r(String str) {
        cr3.f(str, "name");
        return this.f.h(str);
    }

    public final b23 t() {
        return this.f;
    }

    public String toString() {
        return "Response{protocol=" + this.b + ", code=" + this.d + ", message=" + this.c + ", url=" + this.a.k() + '}';
    }

    public final boolean u() {
        int i = this.d;
        if (i != 307 && i != 308) {
            switch (i) {
                case 300:
                case MRAID_ERROR_VALUE:
                case INVALID_IFA_STATUS_VALUE:
                case 303:
                    break;
                default:
                    return false;
            }
        }
        return true;
    }

    public final String v() {
        return this.c;
    }

    public final gk6 w() {
        return this.h;
    }

    public final a x() {
        return new a(this);
    }

    public final gk6 y() {
        return this.j;
    }

    /* loaded from: classes5.dex */
    public static class a {
        public di6 a;
        public Protocol b;
        public int c;
        public String d;
        public Handshake e;
        public b23.a f;
        public hk6 g;
        public gk6 h;
        public gk6 i;
        public gk6 j;
        public long k;
        public long l;
        public g62 m;

        public a() {
            this.c = -1;
            this.f = new b23.a();
        }

        public final void A(String str) {
            this.d = str;
        }

        public final void B(gk6 gk6Var) {
            this.h = gk6Var;
        }

        public final void C(gk6 gk6Var) {
            this.j = gk6Var;
        }

        public final void D(Protocol protocol) {
            this.b = protocol;
        }

        public final void E(long j) {
            this.l = j;
        }

        public final void F(di6 di6Var) {
            this.a = di6Var;
        }

        public final void G(long j) {
            this.k = j;
        }

        public a a(String str, String str2) {
            cr3.f(str, "name");
            cr3.f(str2, "value");
            i().a(str, str2);
            return this;
        }

        public a b(hk6 hk6Var) {
            v(hk6Var);
            return this;
        }

        public gk6 c() {
            int i = this.c;
            if (i >= 0) {
                di6 di6Var = this.a;
                if (di6Var != null) {
                    Protocol protocol = this.b;
                    if (protocol != null) {
                        String str = this.d;
                        if (str != null) {
                            return new gk6(di6Var, protocol, str, i, this.e, this.f.f(), this.g, this.h, this.i, this.j, this.k, this.l, this.m);
                        }
                        throw new IllegalStateException("message == null".toString());
                    }
                    throw new IllegalStateException("protocol == null".toString());
                }
                throw new IllegalStateException("request == null".toString());
            }
            throw new IllegalStateException(cr3.o("code < 0: ", Integer.valueOf(h())).toString());
        }

        public a d(gk6 gk6Var) {
            f("cacheResponse", gk6Var);
            w(gk6Var);
            return this;
        }

        public final void e(gk6 gk6Var) {
            if (gk6Var == null || gk6Var.a() == null) {
                return;
            }
            throw new IllegalArgumentException("priorResponse.body != null".toString());
        }

        public final void f(String str, gk6 gk6Var) {
            if (gk6Var != null) {
                if (gk6Var.a() == null) {
                    if (gk6Var.w() == null) {
                        if (gk6Var.c() == null) {
                            if (gk6Var.y() == null) {
                                return;
                            }
                            throw new IllegalArgumentException(cr3.o(str, ".priorResponse != null").toString());
                        }
                        throw new IllegalArgumentException(cr3.o(str, ".cacheResponse != null").toString());
                    }
                    throw new IllegalArgumentException(cr3.o(str, ".networkResponse != null").toString());
                }
                throw new IllegalArgumentException(cr3.o(str, ".body != null").toString());
            }
        }

        public a g(int i) {
            x(i);
            return this;
        }

        public final int h() {
            return this.c;
        }

        public final b23.a i() {
            return this.f;
        }

        public a j(Handshake handshake) {
            y(handshake);
            return this;
        }

        public a k(String str, String str2) {
            cr3.f(str, "name");
            cr3.f(str2, "value");
            i().j(str, str2);
            return this;
        }

        public a l(b23 b23Var) {
            cr3.f(b23Var, Format.Fields.HEADERS);
            z(b23Var.d());
            return this;
        }

        public final void m(g62 g62Var) {
            cr3.f(g62Var, "deferredTrailers");
            this.m = g62Var;
        }

        public a n(String str) {
            cr3.f(str, "message");
            A(str);
            return this;
        }

        public a o(gk6 gk6Var) {
            f("networkResponse", gk6Var);
            B(gk6Var);
            return this;
        }

        public a p(gk6 gk6Var) {
            e(gk6Var);
            C(gk6Var);
            return this;
        }

        public a q(Protocol protocol) {
            cr3.f(protocol, "protocol");
            D(protocol);
            return this;
        }

        public a r(long j) {
            E(j);
            return this;
        }

        public a s(String str) {
            cr3.f(str, "name");
            i().i(str);
            return this;
        }

        public a t(di6 di6Var) {
            cr3.f(di6Var, AdActivity.REQUEST_KEY_EXTRA);
            F(di6Var);
            return this;
        }

        public a u(long j) {
            G(j);
            return this;
        }

        public final void v(hk6 hk6Var) {
            this.g = hk6Var;
        }

        public final void w(gk6 gk6Var) {
            this.i = gk6Var;
        }

        public final void x(int i) {
            this.c = i;
        }

        public final void y(Handshake handshake) {
            this.e = handshake;
        }

        public final void z(b23.a aVar) {
            cr3.f(aVar, "<set-?>");
            this.f = aVar;
        }

        public a(gk6 gk6Var) {
            cr3.f(gk6Var, "response");
            this.c = -1;
            this.a = gk6Var.Z();
            this.b = gk6Var.U();
            this.c = gk6Var.f();
            this.d = gk6Var.v();
            this.e = gk6Var.k();
            this.f = gk6Var.t().d();
            this.g = gk6Var.a();
            this.h = gk6Var.w();
            this.i = gk6Var.c();
            this.j = gk6Var.y();
            this.k = gk6Var.d0();
            this.l = gk6Var.Y();
            this.m = gk6Var.g();
        }
    }
}
