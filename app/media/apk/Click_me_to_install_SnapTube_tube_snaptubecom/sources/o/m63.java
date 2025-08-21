package o;

import com.mbridge.msdk.thrid.okhttp.internal.http2.Header;
import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import com.snaptube.plugin.HostConfigType;
import com.vungle.ads.internal.ui.AdActivity;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import o.b23;
import o.gk6;
import okhttp3.Protocol;
import okhttp3.internal.connection.RealConnection;
import okhttp3.internal.http2.ErrorCode;
/* loaded from: classes5.dex */
public final class m63 implements h62 {
    public static final a g = new a(null);
    public static final List h = si8.w("connection", SiteExtractLog.INFO_HOST, "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", Header.TARGET_METHOD_UTF8, Header.TARGET_PATH_UTF8, Header.TARGET_SCHEME_UTF8, Header.TARGET_AUTHORITY_UTF8);
    public static final List i = si8.w("connection", SiteExtractLog.INFO_HOST, "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade");
    public final RealConnection a;
    public final rc6 b;
    public final l63 c;
    public volatile o63 d;
    public final Protocol e;
    public volatile boolean f;

    /* loaded from: classes5.dex */
    public static final class a {
        public a() {
        }

        public final List a(di6 di6Var) {
            cr3.f(di6Var, AdActivity.REQUEST_KEY_EXTRA);
            b23 f = di6Var.f();
            ArrayList arrayList = new ArrayList(f.size() + 4);
            arrayList.add(new y13(y13.g, di6Var.h()));
            arrayList.add(new y13(y13.h, qi6.a.c(di6Var.k())));
            String d = di6Var.d("Host");
            if (d != null) {
                arrayList.add(new y13(y13.j, d));
            }
            arrayList.add(new y13(y13.i, di6Var.k().w()));
            int size = f.size();
            int i = 0;
            while (i < size) {
                int i2 = i + 1;
                String b = f.b(i);
                Locale locale = Locale.US;
                cr3.e(locale, "US");
                String lowerCase = b.toLowerCase(locale);
                cr3.e(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                if (!m63.h.contains(lowerCase) || (cr3.a(lowerCase, "te") && cr3.a(f.g(i), "trailers"))) {
                    arrayList.add(new y13(lowerCase, f.g(i)));
                }
                i = i2;
            }
            return arrayList;
        }

        public final gk6.a b(b23 b23Var, Protocol protocol) {
            cr3.f(b23Var, "headerBlock");
            cr3.f(protocol, "protocol");
            b23.a aVar = new b23.a();
            int size = b23Var.size();
            no7 no7Var = null;
            int i = 0;
            while (i < size) {
                int i2 = i + 1;
                String b = b23Var.b(i);
                String g = b23Var.g(i);
                if (cr3.a(b, Header.RESPONSE_STATUS_UTF8)) {
                    no7Var = no7.d.a(cr3.o("HTTP/1.1 ", g));
                } else if (!m63.i.contains(b)) {
                    aVar.d(b, g);
                }
                i = i2;
            }
            if (no7Var != null) {
                return new gk6.a().q(protocol).g(no7Var.b).n(no7Var.c).l(aVar.f());
            }
            throw new ProtocolException("Expected ':status' header not present");
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public m63(ee5 ee5Var, RealConnection realConnection, rc6 rc6Var, l63 l63Var) {
        cr3.f(ee5Var, HostConfigType.CLIENT);
        cr3.f(realConnection, "connection");
        cr3.f(rc6Var, "chain");
        cr3.f(l63Var, "http2Connection");
        this.a = realConnection;
        this.b = rc6Var;
        this.c = l63Var;
        List B = ee5Var.B();
        Protocol protocol = Protocol.H2_PRIOR_KNOWLEDGE;
        this.e = B.contains(protocol) ? protocol : Protocol.HTTP_2;
    }

    @Override // o.h62
    public zc7 a(di6 di6Var, long j) {
        cr3.f(di6Var, AdActivity.REQUEST_KEY_EXTRA);
        o63 o63Var = this.d;
        cr3.c(o63Var);
        return o63Var.n();
    }

    @Override // o.h62
    public RealConnection b() {
        return this.a;
    }

    @Override // o.h62
    public bi7 c(gk6 gk6Var) {
        cr3.f(gk6Var, "response");
        o63 o63Var = this.d;
        cr3.c(o63Var);
        return o63Var.p();
    }

    @Override // o.h62
    public void cancel() {
        this.f = true;
        o63 o63Var = this.d;
        if (o63Var != null) {
            o63Var.f(ErrorCode.CANCEL);
        }
    }

    @Override // o.h62
    public void d(di6 di6Var) {
        boolean z;
        cr3.f(di6Var, AdActivity.REQUEST_KEY_EXTRA);
        if (this.d != null) {
            return;
        }
        if (di6Var.a() != null) {
            z = true;
        } else {
            z = false;
        }
        this.d = this.c.D0(g.a(di6Var), z);
        if (!this.f) {
            o63 o63Var = this.d;
            cr3.c(o63Var);
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            o63Var.v().g(this.b.g(), timeUnit);
            o63 o63Var2 = this.d;
            cr3.c(o63Var2);
            o63Var2.G().g(this.b.i(), timeUnit);
            return;
        }
        o63 o63Var3 = this.d;
        cr3.c(o63Var3);
        o63Var3.f(ErrorCode.CANCEL);
        throw new IOException("Canceled");
    }

    @Override // o.h62
    public long e(gk6 gk6Var) {
        cr3.f(gk6Var, "response");
        if (!d73.b(gk6Var)) {
            return 0L;
        }
        return si8.v(gk6Var);
    }

    @Override // o.h62
    public void finishRequest() {
        o63 o63Var = this.d;
        cr3.c(o63Var);
        o63Var.n().close();
    }

    @Override // o.h62
    public void flushRequest() {
        this.c.flush();
    }

    @Override // o.h62
    public gk6.a readResponseHeaders(boolean z) {
        o63 o63Var = this.d;
        cr3.c(o63Var);
        gk6.a b = g.b(o63Var.E(), this.e);
        if (z && b.h() == 100) {
            return null;
        }
        return b;
    }
}
