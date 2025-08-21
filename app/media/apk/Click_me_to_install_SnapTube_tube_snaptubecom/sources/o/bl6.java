package o;

import com.google.firebase.perf.FirebasePerformance;
import com.snaptube.plugin.HostConfigType;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import java.util.List;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.text.Regex;
import o.di6;
import o.iq3;
import okhttp3.internal.connection.RealConnection;
import okhttp3.internal.connection.RouteException;
import okhttp3.internal.http2.ConnectionShutdownException;
/* loaded from: classes5.dex */
public final class bl6 implements iq3 {
    public static final a b = new a(null);
    public final ee5 a;

    /* loaded from: classes5.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public bl6(ee5 ee5Var) {
        cr3.f(ee5Var, HostConfigType.CLIENT);
        this.a = ee5Var;
    }

    public final di6 a(gk6 gk6Var, String str) {
        String o2;
        m73 v;
        boolean z;
        fi6 fi6Var = null;
        if (!this.a.r() || (o2 = gk6.o(gk6Var, "Location", null, 2, null)) == null || (v = gk6Var.Z().k().v(o2)) == null) {
            return null;
        }
        if (!cr3.a(v.w(), gk6Var.Z().k().w()) && !this.a.s()) {
            return null;
        }
        di6.a i = gk6Var.Z().i();
        if (e73.b(str)) {
            int f = gk6Var.f();
            e73 e73Var = e73.a;
            if (!e73Var.d(str) && f != 308 && f != 307) {
                z = false;
            } else {
                z = true;
            }
            if (e73Var.c(str) && f != 308 && f != 307) {
                i.j(FirebasePerformance.HttpMethod.GET, null);
            } else {
                if (z) {
                    fi6Var = gk6Var.Z().a();
                }
                i.j(str, fi6Var);
            }
            if (!z) {
                i.l("Transfer-Encoding");
                i.l("Content-Length");
                i.l("Content-Type");
            }
        }
        if (!si8.j(gk6Var.Z().k(), v)) {
            i.l("Authorization");
        }
        return i.t(v).b();
    }

    public final di6 b(gk6 gk6Var, g62 g62Var) {
        RealConnection h;
        cm6 z;
        if (g62Var == null || (h = g62Var.h()) == null) {
            z = null;
        } else {
            z = h.z();
        }
        int f = gk6Var.f();
        String h2 = gk6Var.Z().h();
        if (f != 307 && f != 308) {
            if (f != 401) {
                if (f != 421) {
                    if (f != 503) {
                        if (f != 407) {
                            if (f != 408) {
                                switch (f) {
                                    case 300:
                                    case MRAID_ERROR_VALUE:
                                    case INVALID_IFA_STATUS_VALUE:
                                    case 303:
                                        break;
                                    default:
                                        return null;
                                }
                            } else if (!this.a.G()) {
                                return null;
                            } else {
                                fi6 a2 = gk6Var.Z().a();
                                if (a2 != null && a2.isOneShot()) {
                                    return null;
                                }
                                gk6 y = gk6Var.y();
                                if ((y != null && y.f() == 408) || f(gk6Var, 0) > 0) {
                                    return null;
                                }
                                return gk6Var.Z();
                            }
                        } else {
                            cr3.c(z);
                            if (z.b().type() == Proxy.Type.HTTP) {
                                return this.a.D().a(z, gk6Var);
                            }
                            throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                        }
                    } else {
                        gk6 y2 = gk6Var.y();
                        if ((y2 != null && y2.f() == 503) || f(gk6Var, Integer.MAX_VALUE) != 0) {
                            return null;
                        }
                        return gk6Var.Z();
                    }
                } else {
                    fi6 a3 = gk6Var.Z().a();
                    if ((a3 != null && a3.isOneShot()) || g62Var == null || !g62Var.k()) {
                        return null;
                    }
                    g62Var.h().x();
                    return gk6Var.Z();
                }
            } else {
                return this.a.f().a(z, gk6Var);
            }
        }
        return a(gk6Var, h2);
    }

    public final boolean c(IOException iOException, boolean z) {
        if (iOException instanceof ProtocolException) {
            return false;
        }
        if (iOException instanceof InterruptedIOException) {
            if (!(iOException instanceof SocketTimeoutException) || z) {
                return false;
            }
            return true;
        } else if (((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException)) {
            return false;
        } else {
            return true;
        }
    }

    public final boolean d(IOException iOException, oc6 oc6Var, di6 di6Var, boolean z) {
        if (!this.a.G()) {
            return false;
        }
        if ((z && e(iOException, di6Var)) || !c(iOException, z) || !oc6Var.w()) {
            return false;
        }
        return true;
    }

    public final boolean e(IOException iOException, di6 di6Var) {
        fi6 a2 = di6Var.a();
        if ((a2 != null && a2.isOneShot()) || (iOException instanceof FileNotFoundException)) {
            return true;
        }
        return false;
    }

    public final int f(gk6 gk6Var, int i) {
        String o2 = gk6.o(gk6Var, "Retry-After", null, 2, null);
        if (o2 == null) {
            return i;
        }
        if (new Regex("\\d+").matches(o2)) {
            Integer valueOf = Integer.valueOf(o2);
            cr3.e(valueOf, "valueOf(header)");
            return valueOf.intValue();
        }
        return Integer.MAX_VALUE;
    }

    @Override // o.iq3
    public gk6 intercept(iq3.a aVar) {
        g62 o2;
        di6 b2;
        cr3.f(aVar, "chain");
        rc6 rc6Var = (rc6) aVar;
        di6 h = rc6Var.h();
        oc6 d = rc6Var.d();
        List j = vu0.j();
        gk6 gk6Var = null;
        boolean z = true;
        int i = 0;
        while (true) {
            d.i(h, z);
            try {
                if (!d.isCanceled()) {
                    try {
                        try {
                            gk6 a2 = rc6Var.a(h);
                            if (gk6Var != null) {
                                a2 = a2.x().p(gk6Var.x().b(null).c()).c();
                            }
                            gk6Var = a2;
                            o2 = d.o();
                            b2 = b(gk6Var, o2);
                        } catch (RouteException e) {
                            if (d(e.getLastConnectException(), d, h, false)) {
                                j = CollectionsKt___CollectionsKt.s0(j, e.getFirstConnectException());
                                d.j(true);
                                z = false;
                            } else {
                                throw si8.b0(e.getFirstConnectException(), j);
                            }
                        }
                    } catch (IOException e2) {
                        if (d(e2, d, h, !(e2 instanceof ConnectionShutdownException))) {
                            j = CollectionsKt___CollectionsKt.s0(j, e2);
                            d.j(true);
                            z = false;
                        } else {
                            throw si8.b0(e2, j);
                        }
                    }
                    if (b2 == null) {
                        if (o2 != null && o2.l()) {
                            d.z();
                        }
                        d.j(false);
                        return gk6Var;
                    }
                    fi6 a3 = b2.a();
                    if (a3 != null && a3.isOneShot()) {
                        d.j(false);
                        return gk6Var;
                    }
                    hk6 a4 = gk6Var.a();
                    if (a4 != null) {
                        si8.m(a4);
                    }
                    i++;
                    if (i <= 20) {
                        d.j(true);
                        h = b2;
                        z = true;
                    } else {
                        throw new ProtocolException(cr3.o("Too many follow-up requests: ", Integer.valueOf(i)));
                    }
                } else {
                    throw new IOException("Canceled");
                }
            } catch (Throwable th) {
                d.j(true);
                throw th;
            }
        }
    }
}
