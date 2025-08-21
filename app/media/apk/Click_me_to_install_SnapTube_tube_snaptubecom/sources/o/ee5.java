package o;

import android.support.v4.media.session.PlaybackStateCompat;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.vungle.ads.internal.ui.AdActivity;
import java.net.Proxy;
import java.net.ProxySelector;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.collections.CollectionsKt___CollectionsKt;
import net.pubnative.mediation.insights.model.PubnativeInsightCrashModel;
import o.a52;
import o.cr5;
import o.ig0;
import o.tj0;
import okhttp3.CertificatePinner;
import okhttp3.Protocol;
/* loaded from: classes5.dex */
public class ee5 implements Cloneable, ig0.a {
    public static final b E = new b(null);
    public static final List F = si8.w(Protocol.HTTP_2, Protocol.HTTP_1_1);
    public static final List G = si8.w(p21.i, p21.k);
    public final int A;
    public final int B;
    public final long C;
    public final em6 D;
    public final ln1 a;
    public final o21 b;
    public final List c;
    public final List d;
    public final a52.c e;
    public final boolean f;
    public final fx g;
    public final boolean h;
    public final boolean i;
    public final q51 j;
    public final ef0 k;
    public final qo1 l;
    public final Proxy m;
    public final ProxySelector n;

    /* renamed from: o  reason: collision with root package name */
    public final fx f553o;
    public final SocketFactory p;
    public final SSLSocketFactory q;
    public final X509TrustManager r;
    public final List s;
    public final List t;
    public final HostnameVerifier u;
    public final CertificatePinner v;
    public final tj0 w;
    public final int x;
    public final int y;
    public final int z;

    /* loaded from: classes5.dex */
    public static final class b {
        public b() {
        }

        public final List a() {
            return ee5.G;
        }

        public final List b() {
            return ee5.F;
        }

        public /* synthetic */ b(nf1 nf1Var) {
            this();
        }
    }

    public ee5(a aVar) {
        ProxySelector I;
        cr3.f(aVar, "builder");
        this.a = aVar.v();
        this.b = aVar.s();
        this.c = si8.V(aVar.B());
        this.d = si8.V(aVar.D());
        this.e = aVar.x();
        this.f = aVar.K();
        this.g = aVar.m();
        this.h = aVar.y();
        this.i = aVar.z();
        this.j = aVar.u();
        this.k = aVar.n();
        this.l = aVar.w();
        this.m = aVar.G();
        if (aVar.G() != null) {
            I = hc5.a;
        } else {
            I = aVar.I();
            I = I == null ? ProxySelector.getDefault() : I;
            if (I == null) {
                I = hc5.a;
            }
        }
        this.n = I;
        this.f553o = aVar.H();
        this.p = aVar.M();
        List<p21> t = aVar.t();
        this.s = t;
        this.t = aVar.F();
        this.u = aVar.A();
        this.x = aVar.o();
        this.y = aVar.r();
        this.z = aVar.J();
        this.A = aVar.O();
        this.B = aVar.E();
        this.C = aVar.C();
        em6 L = aVar.L();
        this.D = L == null ? new em6() : L;
        if (!(t instanceof Collection) || !t.isEmpty()) {
            for (p21 p21Var : t) {
                if (p21Var.f()) {
                    if (aVar.N() != null) {
                        this.q = aVar.N();
                        tj0 p = aVar.p();
                        cr3.c(p);
                        this.w = p;
                        X509TrustManager P = aVar.P();
                        cr3.c(P);
                        this.r = P;
                        CertificatePinner q = aVar.q();
                        cr3.c(p);
                        this.v = q.e(p);
                    } else {
                        cr5.a aVar2 = cr5.a;
                        X509TrustManager p2 = aVar2.g().p();
                        this.r = p2;
                        cr5 g = aVar2.g();
                        cr3.c(p2);
                        this.q = g.o(p2);
                        tj0.a aVar3 = tj0.a;
                        cr3.c(p2);
                        tj0 a2 = aVar3.a(p2);
                        this.w = a2;
                        CertificatePinner q2 = aVar.q();
                        cr3.c(a2);
                        this.v = q2.e(a2);
                    }
                    J();
                }
            }
        }
        this.q = null;
        this.w = null;
        this.r = null;
        this.v = CertificatePinner.d;
        J();
    }

    public final int A() {
        return this.B;
    }

    public final List B() {
        return this.t;
    }

    public final Proxy C() {
        return this.m;
    }

    public final fx D() {
        return this.f553o;
    }

    public final ProxySelector E() {
        return this.n;
    }

    public final int F() {
        return this.z;
    }

    public final boolean G() {
        return this.f;
    }

    public final SocketFactory H() {
        return this.p;
    }

    public final SSLSocketFactory I() {
        SSLSocketFactory sSLSocketFactory = this.q;
        if (sSLSocketFactory != null) {
            return sSLSocketFactory;
        }
        throw new IllegalStateException("CLEARTEXT-only client");
    }

    public final void J() {
        if (!this.c.contains(null)) {
            if (!this.d.contains(null)) {
                List<p21> list = this.s;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    for (p21 p21Var : list) {
                        if (p21Var.f()) {
                            if (this.q != null) {
                                if (this.w != null) {
                                    if (this.r == null) {
                                        throw new IllegalStateException("x509TrustManager == null".toString());
                                    }
                                    return;
                                }
                                throw new IllegalStateException("certificateChainCleaner == null".toString());
                            }
                            throw new IllegalStateException("sslSocketFactory == null".toString());
                        }
                    }
                }
                if (this.q == null) {
                    if (this.w == null) {
                        if (this.r == null) {
                            if (cr3.a(this.v, CertificatePinner.d)) {
                                return;
                            }
                            throw new IllegalStateException("Check failed.".toString());
                        }
                        throw new IllegalStateException("Check failed.".toString());
                    }
                    throw new IllegalStateException("Check failed.".toString());
                }
                throw new IllegalStateException("Check failed.".toString());
            }
            throw new IllegalStateException(cr3.o("Null network interceptor: ", x()).toString());
        }
        throw new IllegalStateException(cr3.o("Null interceptor: ", v()).toString());
    }

    public final int K() {
        return this.A;
    }

    public final X509TrustManager L() {
        return this.r;
    }

    @Override // o.ig0.a
    public ig0 a(di6 di6Var) {
        cr3.f(di6Var, AdActivity.REQUEST_KEY_EXTRA);
        return new oc6(this, di6Var, false);
    }

    public Object clone() {
        return super.clone();
    }

    public final fx f() {
        return this.g;
    }

    public final ef0 g() {
        return this.k;
    }

    public final int h() {
        return this.x;
    }

    public final tj0 i() {
        return this.w;
    }

    public final CertificatePinner j() {
        return this.v;
    }

    public final int k() {
        return this.y;
    }

    public final o21 l() {
        return this.b;
    }

    public final List m() {
        return this.s;
    }

    public final q51 n() {
        return this.j;
    }

    public final ln1 o() {
        return this.a;
    }

    public final qo1 p() {
        return this.l;
    }

    public final a52.c q() {
        return this.e;
    }

    public final boolean r() {
        return this.h;
    }

    public final boolean s() {
        return this.i;
    }

    public final em6 t() {
        return this.D;
    }

    public final HostnameVerifier u() {
        return this.u;
    }

    public final List v() {
        return this.c;
    }

    public final long w() {
        return this.C;
    }

    public final List x() {
        return this.d;
    }

    public a y() {
        return new a(this);
    }

    public xy8 z(di6 di6Var, zy8 zy8Var) {
        cr3.f(di6Var, AdActivity.REQUEST_KEY_EXTRA);
        cr3.f(zy8Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        cd6 cd6Var = new cd6(yy7.i, di6Var, zy8Var, new Random(), this.B, null, this.C);
        cd6Var.k(this);
        return cd6Var;
    }

    /* loaded from: classes5.dex */
    public static final class a {
        public int A;
        public int B;
        public long C;
        public em6 D;
        public ln1 a;
        public o21 b;
        public final List c;
        public final List d;
        public a52.c e;
        public boolean f;
        public fx g;
        public boolean h;
        public boolean i;
        public q51 j;
        public ef0 k;
        public qo1 l;
        public Proxy m;
        public ProxySelector n;

        /* renamed from: o  reason: collision with root package name */
        public fx f554o;
        public SocketFactory p;
        public SSLSocketFactory q;
        public X509TrustManager r;
        public List s;
        public List t;
        public HostnameVerifier u;
        public CertificatePinner v;
        public tj0 w;
        public int x;
        public int y;
        public int z;

        public a() {
            this.a = new ln1();
            this.b = new o21();
            this.c = new ArrayList();
            this.d = new ArrayList();
            this.e = si8.g(a52.b);
            this.f = true;
            fx fxVar = fx.b;
            this.g = fxVar;
            this.h = true;
            this.i = true;
            this.j = q51.b;
            this.l = qo1.b;
            this.f554o = fxVar;
            SocketFactory socketFactory = SocketFactory.getDefault();
            cr3.e(socketFactory, "getDefault()");
            this.p = socketFactory;
            b bVar = ee5.E;
            this.s = bVar.a();
            this.t = bVar.b();
            this.u = ce5.a;
            this.v = CertificatePinner.d;
            this.y = 10000;
            this.z = 10000;
            this.A = 10000;
            this.C = PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        }

        public final HostnameVerifier A() {
            return this.u;
        }

        public final List B() {
            return this.c;
        }

        public final long C() {
            return this.C;
        }

        public final List D() {
            return this.d;
        }

        public final int E() {
            return this.B;
        }

        public final List F() {
            return this.t;
        }

        public final Proxy G() {
            return this.m;
        }

        public final fx H() {
            return this.f554o;
        }

        public final ProxySelector I() {
            return this.n;
        }

        public final int J() {
            return this.z;
        }

        public final boolean K() {
            return this.f;
        }

        public final em6 L() {
            return this.D;
        }

        public final SocketFactory M() {
            return this.p;
        }

        public final SSLSocketFactory N() {
            return this.q;
        }

        public final int O() {
            return this.A;
        }

        public final X509TrustManager P() {
            return this.r;
        }

        public final a Q(List list) {
            cr3.f(list, "protocols");
            List M0 = CollectionsKt___CollectionsKt.M0(list);
            Protocol protocol = Protocol.H2_PRIOR_KNOWLEDGE;
            if (!M0.contains(protocol) && !M0.contains(Protocol.HTTP_1_1)) {
                throw new IllegalArgumentException(cr3.o("protocols must contain h2_prior_knowledge or http/1.1: ", M0).toString());
            }
            if (M0.contains(protocol) && M0.size() > 1) {
                throw new IllegalArgumentException(cr3.o("protocols containing h2_prior_knowledge cannot use other protocols: ", M0).toString());
            }
            if (!M0.contains(Protocol.HTTP_1_0)) {
                if (true ^ M0.contains(null)) {
                    M0.remove(Protocol.SPDY_3);
                    if (!cr3.a(M0, F())) {
                        f0(null);
                    }
                    List unmodifiableList = Collections.unmodifiableList(M0);
                    cr3.e(unmodifiableList, "unmodifiableList(protocolsCopy)");
                    c0(unmodifiableList);
                    return this;
                }
                throw new IllegalArgumentException("protocols must not contain null".toString());
            }
            throw new IllegalArgumentException(cr3.o("protocols must not contain http/1.0: ", M0).toString());
        }

        public final a R(ProxySelector proxySelector) {
            cr3.f(proxySelector, "proxySelector");
            if (!cr3.a(proxySelector, I())) {
                f0(null);
            }
            d0(proxySelector);
            return this;
        }

        public final a S(long j, TimeUnit timeUnit) {
            cr3.f(timeUnit, "unit");
            e0(si8.k(PubnativeInsightCrashModel.ERROR_TIMEOUT, j, timeUnit));
            return this;
        }

        public final void T(ef0 ef0Var) {
            this.k = ef0Var;
        }

        public final void U(tj0 tj0Var) {
            this.w = tj0Var;
        }

        public final void V(int i) {
            this.y = i;
        }

        public final void W(List list) {
            cr3.f(list, "<set-?>");
            this.s = list;
        }

        public final void X(q51 q51Var) {
            cr3.f(q51Var, "<set-?>");
            this.j = q51Var;
        }

        public final void Y(qo1 qo1Var) {
            cr3.f(qo1Var, "<set-?>");
            this.l = qo1Var;
        }

        public final void Z(a52.c cVar) {
            cr3.f(cVar, "<set-?>");
            this.e = cVar;
        }

        public final a a(iq3 iq3Var) {
            cr3.f(iq3Var, "interceptor");
            B().add(iq3Var);
            return this;
        }

        public final void a0(boolean z) {
            this.h = z;
        }

        public final a b(iq3 iq3Var) {
            cr3.f(iq3Var, "interceptor");
            D().add(iq3Var);
            return this;
        }

        public final void b0(boolean z) {
            this.i = z;
        }

        public final ee5 c() {
            return new ee5(this);
        }

        public final void c0(List list) {
            cr3.f(list, "<set-?>");
            this.t = list;
        }

        public final a d(ef0 ef0Var) {
            T(ef0Var);
            return this;
        }

        public final void d0(ProxySelector proxySelector) {
            this.n = proxySelector;
        }

        public final a e(long j, TimeUnit timeUnit) {
            cr3.f(timeUnit, "unit");
            V(si8.k(PubnativeInsightCrashModel.ERROR_TIMEOUT, j, timeUnit));
            return this;
        }

        public final void e0(int i) {
            this.z = i;
        }

        public final a f(List list) {
            cr3.f(list, "connectionSpecs");
            if (!cr3.a(list, t())) {
                f0(null);
            }
            W(si8.V(list));
            return this;
        }

        public final void f0(em6 em6Var) {
            this.D = em6Var;
        }

        public final a g(q51 q51Var) {
            cr3.f(q51Var, "cookieJar");
            X(q51Var);
            return this;
        }

        public final void g0(SocketFactory socketFactory) {
            cr3.f(socketFactory, "<set-?>");
            this.p = socketFactory;
        }

        public final a h(qo1 qo1Var) {
            cr3.f(qo1Var, "dns");
            if (!cr3.a(qo1Var, w())) {
                f0(null);
            }
            Y(qo1Var);
            return this;
        }

        public final void h0(SSLSocketFactory sSLSocketFactory) {
            this.q = sSLSocketFactory;
        }

        public final a i(a52 a52Var) {
            cr3.f(a52Var, "eventListener");
            Z(si8.g(a52Var));
            return this;
        }

        public final void i0(int i) {
            this.A = i;
        }

        public final a j(a52.c cVar) {
            cr3.f(cVar, "eventListenerFactory");
            Z(cVar);
            return this;
        }

        public final void j0(X509TrustManager x509TrustManager) {
            this.r = x509TrustManager;
        }

        public final a k(boolean z) {
            a0(z);
            return this;
        }

        public final a k0(SocketFactory socketFactory) {
            cr3.f(socketFactory, "socketFactory");
            if (!(socketFactory instanceof SSLSocketFactory)) {
                if (!cr3.a(socketFactory, M())) {
                    f0(null);
                }
                g0(socketFactory);
                return this;
            }
            throw new IllegalArgumentException("socketFactory instanceof SSLSocketFactory".toString());
        }

        public final a l(boolean z) {
            b0(z);
            return this;
        }

        public final a l0(SSLSocketFactory sSLSocketFactory, X509TrustManager x509TrustManager) {
            cr3.f(sSLSocketFactory, "sslSocketFactory");
            cr3.f(x509TrustManager, "trustManager");
            if (!cr3.a(sSLSocketFactory, N()) || !cr3.a(x509TrustManager, P())) {
                f0(null);
            }
            h0(sSLSocketFactory);
            U(tj0.a.a(x509TrustManager));
            j0(x509TrustManager);
            return this;
        }

        public final fx m() {
            return this.g;
        }

        public final a m0(long j, TimeUnit timeUnit) {
            cr3.f(timeUnit, "unit");
            i0(si8.k(PubnativeInsightCrashModel.ERROR_TIMEOUT, j, timeUnit));
            return this;
        }

        public final ef0 n() {
            return this.k;
        }

        public final int o() {
            return this.x;
        }

        public final tj0 p() {
            return this.w;
        }

        public final CertificatePinner q() {
            return this.v;
        }

        public final int r() {
            return this.y;
        }

        public final o21 s() {
            return this.b;
        }

        public final List t() {
            return this.s;
        }

        public final q51 u() {
            return this.j;
        }

        public final ln1 v() {
            return this.a;
        }

        public final qo1 w() {
            return this.l;
        }

        public final a52.c x() {
            return this.e;
        }

        public final boolean y() {
            return this.h;
        }

        public final boolean z() {
            return this.i;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public a(ee5 ee5Var) {
            this();
            cr3.f(ee5Var, "okHttpClient");
            this.a = ee5Var.o();
            this.b = ee5Var.l();
            av0.x(this.c, ee5Var.v());
            av0.x(this.d, ee5Var.x());
            this.e = ee5Var.q();
            this.f = ee5Var.G();
            this.g = ee5Var.f();
            this.h = ee5Var.r();
            this.i = ee5Var.s();
            this.j = ee5Var.n();
            this.k = ee5Var.g();
            this.l = ee5Var.p();
            this.m = ee5Var.C();
            this.n = ee5Var.E();
            this.f554o = ee5Var.D();
            this.p = ee5Var.H();
            this.q = ee5Var.q;
            this.r = ee5Var.L();
            this.s = ee5Var.m();
            this.t = ee5Var.B();
            this.u = ee5Var.u();
            this.v = ee5Var.j();
            this.w = ee5Var.i();
            this.x = ee5Var.h();
            this.y = ee5Var.k();
            this.z = ee5Var.F();
            this.A = ee5Var.K();
            this.B = ee5Var.A();
            this.C = ee5Var.w();
            this.D = ee5Var.t();
        }
    }

    public ee5() {
        this(new a());
    }
}
