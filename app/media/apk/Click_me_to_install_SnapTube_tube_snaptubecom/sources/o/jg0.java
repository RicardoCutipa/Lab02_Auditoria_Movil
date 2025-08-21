package o;

import java.net.ProtocolException;
import o.gk6;
import o.iq3;
/* loaded from: classes5.dex */
public final class jg0 implements iq3 {
    public final boolean a;

    public jg0(boolean z) {
        this.a = z;
    }

    @Override // o.iq3
    public gk6 intercept(iq3.a aVar) {
        gk6.a aVar2;
        boolean z;
        gk6 c;
        long contentLength;
        cr3.f(aVar, "chain");
        rc6 rc6Var = (rc6) aVar;
        g62 f = rc6Var.f();
        cr3.c(f);
        di6 h = rc6Var.h();
        fi6 a = h.a();
        long currentTimeMillis = System.currentTimeMillis();
        f.v(h);
        Long l = null;
        if (e73.b(h.h()) && a != null) {
            if (wq7.x("100-continue", h.d("Expect"), true)) {
                f.f();
                aVar2 = f.q(true);
                f.s();
                z = false;
            } else {
                aVar2 = null;
                z = true;
            }
            if (aVar2 == null) {
                if (a.isDuplex()) {
                    f.f();
                    a.writeTo(se5.c(f.c(h, true)));
                } else {
                    td0 c2 = se5.c(f.c(h, false));
                    a.writeTo(c2);
                    c2.close();
                }
            } else {
                f.o();
                if (!f.h().u()) {
                    f.n();
                }
            }
        } else {
            f.o();
            aVar2 = null;
            z = true;
        }
        if (a == null || !a.isDuplex()) {
            f.e();
        }
        if (aVar2 == null) {
            aVar2 = f.q(false);
            cr3.c(aVar2);
            if (z) {
                f.s();
                z = false;
            }
        }
        gk6 c3 = aVar2.t(h).j(f.h().handshake()).u(currentTimeMillis).r(System.currentTimeMillis()).c();
        int f2 = c3.f();
        if (f2 == 100) {
            gk6.a q = f.q(false);
            cr3.c(q);
            if (z) {
                f.s();
            }
            c3 = q.t(h).j(f.h().handshake()).u(currentTimeMillis).r(System.currentTimeMillis()).c();
            f2 = c3.f();
        }
        f.r(c3);
        if (this.a && f2 == 101) {
            c = c3.x().b(si8.c).c();
        } else {
            c = c3.x().b(f.p(c3)).c();
        }
        if (wq7.x("close", c.Z().d("Connection"), true) || wq7.x("close", gk6.o(c, "Connection", null, 2, null), true)) {
            f.n();
        }
        if (f2 == 204 || f2 == 205) {
            hk6 a2 = c.a();
            if (a2 == null) {
                contentLength = -1;
            } else {
                contentLength = a2.contentLength();
            }
            if (contentLength > 0) {
                StringBuilder sb = new StringBuilder();
                sb.append("HTTP ");
                sb.append(f2);
                sb.append(" had non-zero Content-Length: ");
                hk6 a3 = c.a();
                if (a3 != null) {
                    l = Long.valueOf(a3.contentLength());
                }
                sb.append(l);
                throw new ProtocolException(sb.toString());
            }
        }
        return c;
    }
}
