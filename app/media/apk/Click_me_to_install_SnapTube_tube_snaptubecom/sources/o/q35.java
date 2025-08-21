package o;

import com.google.firebase.perf.FirebasePerformance;
import com.google.firebase.perf.session.PerfSession;
import com.google.firebase.perf.session.SessionManager;
import com.google.firebase.perf.session.gauges.GaugeManager;
import com.google.firebase.perf.v1.NetworkRequestMetric;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
/* loaded from: classes2.dex */
public final class q35 extends wr implements p47 {
    public static final oh i = oh.e();
    public final List a;
    public final GaugeManager b;
    public final b98 c;
    public final NetworkRequestMetric.b d;
    public final WeakReference e;
    public String f;
    public boolean g;
    public boolean h;

    public q35(b98 b98Var) {
        this(b98Var, ur.b(), GaugeManager.getInstance());
    }

    public static q35 c(b98 b98Var) {
        return new q35(b98Var);
    }

    private boolean h() {
        return this.d.k();
    }

    private boolean i() {
        return this.d.m();
    }

    public static boolean j(String str) {
        if (str.length() > 128) {
            return false;
        }
        for (int i2 = 0; i2 < str.length(); i2++) {
            char charAt = str.charAt(i2);
            if (charAt <= 31 || charAt > 127) {
                return false;
            }
        }
        return true;
    }

    public q35 A(String str) {
        if (str == null) {
            this.d.i();
            return this;
        }
        if (j(str)) {
            this.d.s(str);
        } else {
            oh ohVar = i;
            ohVar.j("The content type of the response is not a valid content-type:" + str);
        }
        return this;
    }

    public q35 B(long j) {
        this.d.t(j);
        return this;
    }

    public q35 C(long j) {
        this.d.u(j);
        return this;
    }

    public q35 D(long j) {
        this.d.v(j);
        if (SessionManager.getInstance().perfSession().f()) {
            this.b.collectGaugeMetricOnce(SessionManager.getInstance().perfSession().d());
        }
        return this;
    }

    public q35 E(long j) {
        this.d.w(j);
        return this;
    }

    public q35 F(String str) {
        if (str != null) {
            this.d.x(fj8.e(fj8.d(str), 2000));
        }
        return this;
    }

    public q35 G(String str) {
        this.f = str;
        return this;
    }

    @Override // o.p47
    public void a(PerfSession perfSession) {
        if (perfSession == null) {
            i.j("Unable to add new SessionId to the Network Trace. Continuing without it.");
        } else if (h() && !i()) {
            this.a.add(perfSession);
        }
    }

    public NetworkRequestMetric b() {
        SessionManager.getInstance().unregisterForSessionUpdates(this.e);
        unregisterForAppState();
        com.google.firebase.perf.v1.h[] b = PerfSession.b(d());
        if (b != null) {
            this.d.h(Arrays.asList(b));
        }
        NetworkRequestMetric networkRequestMetric = (NetworkRequestMetric) this.d.build();
        if (!r35.c(this.f)) {
            i.a("Dropping network request from a 'User-Agent' that is not allowed");
            return networkRequestMetric;
        } else if (!this.g) {
            this.c.B(networkRequestMetric, getAppState());
            this.g = true;
            return networkRequestMetric;
        } else {
            if (this.h) {
                i.a("This metric has already been queued for transmission.  Please create a new HttpMetric for each request/response");
            }
            return networkRequestMetric;
        }
    }

    public List d() {
        List unmodifiableList;
        synchronized (this.a) {
            try {
                ArrayList arrayList = new ArrayList();
                for (PerfSession perfSession : this.a) {
                    if (perfSession != null) {
                        arrayList.add(perfSession);
                    }
                }
                unmodifiableList = Collections.unmodifiableList(arrayList);
            } catch (Throwable th) {
                throw th;
            }
        }
        return unmodifiableList;
    }

    public long e() {
        return this.d.j();
    }

    public boolean f() {
        return this.d.l();
    }

    public q35 n(String str) {
        NetworkRequestMetric.HttpMethod httpMethod;
        if (str != null) {
            NetworkRequestMetric.HttpMethod httpMethod2 = NetworkRequestMetric.HttpMethod.HTTP_METHOD_UNKNOWN;
            String upperCase = str.toUpperCase();
            upperCase.hashCode();
            char c = 65535;
            switch (upperCase.hashCode()) {
                case -531492226:
                    if (upperCase.equals(FirebasePerformance.HttpMethod.OPTIONS)) {
                        c = 0;
                        break;
                    }
                    break;
                case 70454:
                    if (upperCase.equals(FirebasePerformance.HttpMethod.GET)) {
                        c = 1;
                        break;
                    }
                    break;
                case 79599:
                    if (upperCase.equals(FirebasePerformance.HttpMethod.PUT)) {
                        c = 2;
                        break;
                    }
                    break;
                case 2213344:
                    if (upperCase.equals(FirebasePerformance.HttpMethod.HEAD)) {
                        c = 3;
                        break;
                    }
                    break;
                case 2461856:
                    if (upperCase.equals(FirebasePerformance.HttpMethod.POST)) {
                        c = 4;
                        break;
                    }
                    break;
                case 75900968:
                    if (upperCase.equals(FirebasePerformance.HttpMethod.PATCH)) {
                        c = 5;
                        break;
                    }
                    break;
                case 80083237:
                    if (upperCase.equals(FirebasePerformance.HttpMethod.TRACE)) {
                        c = 6;
                        break;
                    }
                    break;
                case 1669334218:
                    if (upperCase.equals(FirebasePerformance.HttpMethod.CONNECT)) {
                        c = 7;
                        break;
                    }
                    break;
                case 2012838315:
                    if (upperCase.equals(FirebasePerformance.HttpMethod.DELETE)) {
                        c = '\b';
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    httpMethod = NetworkRequestMetric.HttpMethod.OPTIONS;
                    break;
                case 1:
                    httpMethod = NetworkRequestMetric.HttpMethod.GET;
                    break;
                case 2:
                    httpMethod = NetworkRequestMetric.HttpMethod.PUT;
                    break;
                case 3:
                    httpMethod = NetworkRequestMetric.HttpMethod.HEAD;
                    break;
                case 4:
                    httpMethod = NetworkRequestMetric.HttpMethod.POST;
                    break;
                case 5:
                    httpMethod = NetworkRequestMetric.HttpMethod.PATCH;
                    break;
                case 6:
                    httpMethod = NetworkRequestMetric.HttpMethod.TRACE;
                    break;
                case 7:
                    httpMethod = NetworkRequestMetric.HttpMethod.CONNECT;
                    break;
                case '\b':
                    httpMethod = NetworkRequestMetric.HttpMethod.DELETE;
                    break;
                default:
                    httpMethod = NetworkRequestMetric.HttpMethod.HTTP_METHOD_UNKNOWN;
                    break;
            }
            this.d.o(httpMethod);
        }
        return this;
    }

    public q35 p(int i2) {
        this.d.p(i2);
        return this;
    }

    public q35 q() {
        this.d.q(NetworkRequestMetric.NetworkClientErrorReason.GENERIC_CLIENT_ERROR);
        return this;
    }

    public q35 s(long j) {
        this.d.r(j);
        return this;
    }

    public q35 z(long j) {
        PerfSession perfSession = SessionManager.getInstance().perfSession();
        SessionManager.getInstance().registerForSessionUpdates(this.e);
        this.d.n(j);
        a(perfSession);
        if (perfSession.f()) {
            this.b.collectGaugeMetricOnce(perfSession.d());
        }
        return this;
    }

    public q35(b98 b98Var, ur urVar, GaugeManager gaugeManager) {
        super(urVar);
        this.d = NetworkRequestMetric.R();
        this.e = new WeakReference(this);
        this.c = b98Var;
        this.b = gaugeManager;
        this.a = Collections.synchronizedList(new ArrayList());
        registerForAppState();
    }
}
