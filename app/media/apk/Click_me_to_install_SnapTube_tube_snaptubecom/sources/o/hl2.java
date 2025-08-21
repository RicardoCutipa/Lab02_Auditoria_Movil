package o;

import android.content.Context;
import com.google.firebase.perf.v1.NetworkRequestMetric;
import java.net.URI;
/* loaded from: classes2.dex */
public final class hl2 extends bo5 {
    public static final oh c = oh.e();
    public final NetworkRequestMetric a;
    public final Context b;

    public hl2(NetworkRequestMetric networkRequestMetric, Context context) {
        this.b = context;
        this.a = networkRequestMetric;
    }

    @Override // o.bo5
    public boolean c() {
        NetworkRequestMetric.HttpMethod httpMethod;
        if (j(this.a.I())) {
            oh ohVar = c;
            ohVar.j("URL is missing:" + this.a.I());
            return false;
        }
        URI g = g(this.a.I());
        if (g == null) {
            c.j("URL cannot be parsed");
            return false;
        } else if (!h(g, this.b)) {
            oh ohVar2 = c;
            ohVar2.j("URL fails allowlist rule: " + g);
            return false;
        } else if (!k(g.getHost())) {
            c.j("URL host is null or invalid");
            return false;
        } else if (!p(g.getScheme())) {
            c.j("URL scheme is null or invalid");
            return false;
        } else if (!r(g.getUserInfo())) {
            c.j("URL user info is null");
            return false;
        } else if (!o(g.getPort())) {
            c.j("URL port is less than or equal to 0");
            return false;
        } else {
            if (this.a.K()) {
                httpMethod = this.a.z();
            } else {
                httpMethod = null;
            }
            if (!l(httpMethod)) {
                oh ohVar3 = c;
                ohVar3.j("HTTP Method is null or invalid: " + this.a.z());
                return false;
            } else if (this.a.L() && !m(this.a.A())) {
                oh ohVar4 = c;
                ohVar4.j("HTTP ResponseCode is a negative value:" + this.a.A());
                return false;
            } else if (this.a.M() && !n(this.a.C())) {
                oh ohVar5 = c;
                ohVar5.j("Request Payload is a negative value:" + this.a.C());
                return false;
            } else if (this.a.N() && !n(this.a.E())) {
                oh ohVar6 = c;
                ohVar6.j("Response Payload is a negative value:" + this.a.E());
                return false;
            } else if (this.a.J() && this.a.x() > 0) {
                if (this.a.O() && !q(this.a.F())) {
                    oh ohVar7 = c;
                    ohVar7.j("Time to complete the request is a negative value:" + this.a.F());
                    return false;
                } else if (this.a.Q() && !q(this.a.H())) {
                    oh ohVar8 = c;
                    ohVar8.j("Time from the start of the request to the start of the response is null or a negative value:" + this.a.H());
                    return false;
                } else if (this.a.P() && this.a.G() > 0) {
                    if (!this.a.L()) {
                        c.j("Did not receive a HTTP Response Code");
                        return false;
                    }
                    return true;
                } else {
                    oh ohVar9 = c;
                    ohVar9.j("Time from the start of the request to the end of the response is null, negative or zero:" + this.a.G());
                    return false;
                }
            } else {
                oh ohVar10 = c;
                ohVar10.j("Start time of the request is null, or zero, or a negative value:" + this.a.x());
                return false;
            }
        }
    }

    public final URI g(String str) {
        if (str == null) {
            return null;
        }
        try {
            return URI.create(str);
        } catch (IllegalArgumentException | IllegalStateException e) {
            c.k("getResultUrl throws exception %s", e.getMessage());
            return null;
        }
    }

    public final boolean h(URI uri, Context context) {
        if (uri == null) {
            return false;
        }
        return xb8.a(uri, context);
    }

    public final boolean i(String str) {
        if (str == null) {
            return true;
        }
        return str.trim().isEmpty();
    }

    public final boolean j(String str) {
        return i(str);
    }

    public final boolean k(String str) {
        if (str != null && !i(str) && str.length() <= 255) {
            return true;
        }
        return false;
    }

    public boolean l(NetworkRequestMetric.HttpMethod httpMethod) {
        if (httpMethod != null && httpMethod != NetworkRequestMetric.HttpMethod.HTTP_METHOD_UNKNOWN) {
            return true;
        }
        return false;
    }

    public final boolean m(int i) {
        if (i > 0) {
            return true;
        }
        return false;
    }

    public final boolean n(long j) {
        if (j >= 0) {
            return true;
        }
        return false;
    }

    public final boolean o(int i) {
        if (i != -1 && i <= 0) {
            return false;
        }
        return true;
    }

    public final boolean p(String str) {
        if (str == null) {
            return false;
        }
        if (!"http".equalsIgnoreCase(str) && !"https".equalsIgnoreCase(str)) {
            return false;
        }
        return true;
    }

    public final boolean q(long j) {
        if (j >= 0) {
            return true;
        }
        return false;
    }

    public final boolean r(String str) {
        if (str == null) {
            return true;
        }
        return false;
    }
}
