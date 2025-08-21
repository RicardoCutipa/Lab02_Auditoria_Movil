package o;

import androidx.core.app.NotificationCompat;
import com.google.firebase.perf.FirebasePerformance;
import com.snaptube.plugin.HostConfigType;
import java.io.IOException;
import o.fm6;
import okhttp3.internal.connection.RealConnection;
import okhttp3.internal.connection.RouteException;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.StreamResetException;
/* loaded from: classes5.dex */
public final class i62 {
    public final pc6 a;
    public final rd b;
    public final oc6 c;
    public final a52 d;
    public fm6.b e;
    public fm6 f;
    public int g;
    public int h;
    public int i;
    public cm6 j;

    public i62(pc6 pc6Var, rd rdVar, oc6 oc6Var, a52 a52Var) {
        cr3.f(pc6Var, "connectionPool");
        cr3.f(rdVar, "address");
        cr3.f(oc6Var, NotificationCompat.CATEGORY_CALL);
        cr3.f(a52Var, "eventListener");
        this.a = pc6Var;
        this.b = rdVar;
        this.c = oc6Var;
        this.d = a52Var;
    }

    public final h62 a(ee5 ee5Var, rc6 rc6Var) {
        cr3.f(ee5Var, HostConfigType.CLIENT);
        cr3.f(rc6Var, "chain");
        try {
            return c(rc6Var.e(), rc6Var.g(), rc6Var.i(), ee5Var.A(), ee5Var.G(), !cr3.a(rc6Var.h().h(), FirebasePerformance.HttpMethod.GET)).v(ee5Var, rc6Var);
        } catch (IOException e) {
            h(e);
            throw new RouteException(e);
        } catch (RouteException e2) {
            h(e2.getLastConnectException());
            throw e2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x014e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final okhttp3.internal.connection.RealConnection b(int r15, int r16, int r17, int r18, boolean r19) {
        /*
            Method dump skipped, instructions count: 382
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o.i62.b(int, int, int, int, boolean):okhttp3.internal.connection.RealConnection");
    }

    public final RealConnection c(int i, int i2, int i3, int i4, boolean z, boolean z2) {
        boolean b;
        while (true) {
            RealConnection b2 = b(i, i2, i3, i4, z);
            if (b2.t(z2)) {
                return b2;
            }
            b2.y();
            if (this.j == null) {
                fm6.b bVar = this.e;
                boolean z3 = true;
                if (bVar == null) {
                    b = true;
                } else {
                    b = bVar.b();
                }
                if (b) {
                    continue;
                } else {
                    fm6 fm6Var = this.f;
                    if (fm6Var != null) {
                        z3 = fm6Var.a();
                    }
                    if (!z3) {
                        throw new IOException("exhausted all routes");
                    }
                }
            }
        }
    }

    public final rd d() {
        return this.b;
    }

    public final boolean e() {
        fm6 fm6Var;
        if (this.g == 0 && this.h == 0 && this.i == 0) {
            return false;
        }
        if (this.j != null) {
            return true;
        }
        cm6 f = f();
        if (f != null) {
            this.j = f;
            return true;
        }
        fm6.b bVar = this.e;
        if ((bVar != null && bVar.b()) || (fm6Var = this.f) == null) {
            return true;
        }
        return fm6Var.a();
    }

    public final cm6 f() {
        RealConnection l;
        if (this.g > 1 || this.h > 1 || this.i > 0 || (l = this.c.l()) == null) {
            return null;
        }
        synchronized (l) {
            if (l.q() != 0) {
                return null;
            }
            if (!si8.j(l.z().a().l(), d().l())) {
                return null;
            }
            return l.z();
        }
    }

    public final boolean g(m73 m73Var) {
        cr3.f(m73Var, "url");
        m73 l = this.b.l();
        if (m73Var.o() == l.o() && cr3.a(m73Var.i(), l.i())) {
            return true;
        }
        return false;
    }

    public final void h(IOException iOException) {
        cr3.f(iOException, "e");
        this.j = null;
        if ((iOException instanceof StreamResetException) && ((StreamResetException) iOException).errorCode == ErrorCode.REFUSED_STREAM) {
            this.g++;
        } else if (iOException instanceof ConnectionShutdownException) {
            this.h++;
        } else {
            this.i++;
        }
    }
}
