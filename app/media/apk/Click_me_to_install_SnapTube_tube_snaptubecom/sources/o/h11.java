package o;

import android.content.Context;
import com.google.firebase.perf.config.ConfigurationConstants$LogSourceName;
import com.google.firebase.perf.config.RemoteConfigManager;
/* loaded from: classes2.dex */
public class h11 {
    public static final oh d = oh.e();
    public static volatile h11 e;
    public final RemoteConfigManager a;
    public vk3 b;
    public ml1 c;

    public h11(RemoteConfigManager remoteConfigManager, vk3 vk3Var, ml1 ml1Var) {
        this.a = remoteConfigManager == null ? RemoteConfigManager.getInstance() : remoteConfigManager;
        this.b = vk3Var == null ? new vk3() : vk3Var;
        this.c = ml1Var == null ? ml1.f() : ml1Var;
    }

    public static synchronized h11 g() {
        h11 h11Var;
        synchronized (h11.class) {
            try {
                if (e == null) {
                    e = new h11(null, null, null);
                }
                h11Var = e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return h11Var;
    }

    public long A() {
        y11 e2 = y11.e();
        gj5 p = p(e2);
        if (p.d() && M(((Long) p.c()).longValue())) {
            return ((Long) p.c()).longValue();
        }
        gj5 w = w(e2);
        if (w.d() && M(((Long) w.c()).longValue())) {
            this.c.l(e2.a(), ((Long) w.c()).longValue());
            return ((Long) w.c()).longValue();
        }
        gj5 d2 = d(e2);
        if (d2.d() && M(((Long) d2.c()).longValue())) {
            return ((Long) d2.c()).longValue();
        }
        return e2.d().longValue();
    }

    public long B() {
        z11 e2 = z11.e();
        gj5 p = p(e2);
        if (p.d() && J(((Long) p.c()).longValue())) {
            return ((Long) p.c()).longValue();
        }
        gj5 w = w(e2);
        if (w.d() && J(((Long) w.c()).longValue())) {
            this.c.l(e2.a(), ((Long) w.c()).longValue());
            return ((Long) w.c()).longValue();
        }
        gj5 d2 = d(e2);
        if (d2.d() && J(((Long) d2.c()).longValue())) {
            return ((Long) d2.c()).longValue();
        }
        return e2.d().longValue();
    }

    public long C() {
        a21 e2 = a21.e();
        gj5 p = p(e2);
        if (p.d() && J(((Long) p.c()).longValue())) {
            return ((Long) p.c()).longValue();
        }
        gj5 w = w(e2);
        if (w.d() && J(((Long) w.c()).longValue())) {
            this.c.l(e2.a(), ((Long) w.c()).longValue());
            return ((Long) w.c()).longValue();
        }
        gj5 d2 = d(e2);
        if (d2.d() && J(((Long) d2.c()).longValue())) {
            return ((Long) d2.c()).longValue();
        }
        return e2.d().longValue();
    }

    public float D() {
        b21 e2 = b21.e();
        gj5 o2 = o(e2);
        if (o2.d()) {
            float floatValue = ((Float) o2.c()).floatValue() / 100.0f;
            if (L(floatValue)) {
                return floatValue;
            }
        }
        gj5 v = v(e2);
        if (v.d() && L(((Float) v.c()).floatValue())) {
            this.c.k(e2.a(), ((Float) v.c()).floatValue());
            return ((Float) v.c()).floatValue();
        }
        gj5 c = c(e2);
        if (c.d() && L(((Float) c.c()).floatValue())) {
            return ((Float) c.c()).floatValue();
        }
        return e2.d().floatValue();
    }

    public long E() {
        c21 e2 = c21.e();
        gj5 w = w(e2);
        if (w.d() && H(((Long) w.c()).longValue())) {
            this.c.l(e2.a(), ((Long) w.c()).longValue());
            return ((Long) w.c()).longValue();
        }
        gj5 d2 = d(e2);
        if (d2.d() && H(((Long) d2.c()).longValue())) {
            return ((Long) d2.c()).longValue();
        }
        return e2.d().longValue();
    }

    public long F() {
        d21 e2 = d21.e();
        gj5 w = w(e2);
        if (w.d() && H(((Long) w.c()).longValue())) {
            this.c.l(e2.a(), ((Long) w.c()).longValue());
            return ((Long) w.c()).longValue();
        }
        gj5 d2 = d(e2);
        if (d2.d() && H(((Long) d2.c()).longValue())) {
            return ((Long) d2.c()).longValue();
        }
        return e2.d().longValue();
    }

    public float G() {
        e21 e2 = e21.e();
        gj5 v = v(e2);
        if (v.d() && L(((Float) v.c()).floatValue())) {
            this.c.k(e2.a(), ((Float) v.c()).floatValue());
            return ((Float) v.c()).floatValue();
        }
        gj5 c = c(e2);
        if (c.d() && L(((Float) c.c()).floatValue())) {
            return ((Float) c.c()).floatValue();
        }
        return e2.d().floatValue();
    }

    public final boolean H(long j) {
        if (j >= 0) {
            return true;
        }
        return false;
    }

    public final boolean I(String str) {
        if (str.trim().isEmpty()) {
            return false;
        }
        for (String str2 : str.split(";")) {
            if (str2.trim().equals(vd0.b)) {
                return true;
            }
        }
        return false;
    }

    public final boolean J(long j) {
        if (j >= 0) {
            return true;
        }
        return false;
    }

    public boolean K() {
        Boolean j = j();
        if ((j == null || j.booleanValue()) && m()) {
            return true;
        }
        return false;
    }

    public final boolean L(float f) {
        if (0.0f <= f && f <= 1.0f) {
            return true;
        }
        return false;
    }

    public final boolean M(long j) {
        if (j > 0) {
            return true;
        }
        return false;
    }

    public final boolean N(long j) {
        if (j > 0) {
            return true;
        }
        return false;
    }

    public void O(Context context) {
        d.i(fj8.b(context));
        this.c.j(context);
    }

    public void P(Context context) {
        O(context.getApplicationContext());
    }

    public void Q(Boolean bool) {
        String a;
        if (!i().booleanValue() && (a = n11.d().a()) != null) {
            if (bool != null) {
                this.c.n(a, Boolean.TRUE.equals(bool));
            } else {
                this.c.b(a);
            }
        }
    }

    public void R(vk3 vk3Var) {
        this.b = vk3Var;
    }

    public String a() {
        String f;
        ConfigurationConstants$LogSourceName e2 = ConfigurationConstants$LogSourceName.e();
        if (vd0.a.booleanValue()) {
            return e2.d();
        }
        String c = e2.c();
        long j = -1;
        if (c != null) {
            j = ((Long) this.a.getRemoteConfigValueOrDefault(c, -1L)).longValue();
        }
        String a = e2.a();
        if (ConfigurationConstants$LogSourceName.g(j) && (f = ConfigurationConstants$LogSourceName.f(j)) != null) {
            this.c.m(a, f);
            return f;
        }
        gj5 e3 = e(e2);
        if (e3.d()) {
            return (String) e3.c();
        }
        return e2.d();
    }

    public final gj5 b(f21 f21Var) {
        return this.c.c(f21Var.a());
    }

    public final gj5 c(f21 f21Var) {
        return this.c.e(f21Var.a());
    }

    public final gj5 d(f21 f21Var) {
        return this.c.g(f21Var.a());
    }

    public final gj5 e(f21 f21Var) {
        return this.c.h(f21Var.a());
    }

    public float f() {
        p11 e2 = p11.e();
        gj5 o2 = o(e2);
        if (o2.d()) {
            float floatValue = ((Float) o2.c()).floatValue() / 100.0f;
            if (L(floatValue)) {
                return floatValue;
            }
        }
        gj5 v = v(e2);
        if (v.d() && L(((Float) v.c()).floatValue())) {
            this.c.k(e2.a(), ((Float) v.c()).floatValue());
            return ((Float) v.c()).floatValue();
        }
        gj5 c = c(e2);
        if (c.d() && L(((Float) c.c()).floatValue())) {
            return ((Float) c.c()).floatValue();
        }
        return e2.d().floatValue();
    }

    public boolean h() {
        o11 e2 = o11.e();
        gj5 n = n(e2);
        if (n.d()) {
            return ((Boolean) n.c()).booleanValue();
        }
        gj5 u = u(e2);
        if (u.d()) {
            this.c.n(e2.a(), ((Boolean) u.c()).booleanValue());
            return ((Boolean) u.c()).booleanValue();
        }
        gj5 b = b(e2);
        if (b.d()) {
            return ((Boolean) b.c()).booleanValue();
        }
        return e2.d().booleanValue();
    }

    public Boolean i() {
        m11 e2 = m11.e();
        gj5 n = n(e2);
        if (n.d()) {
            return (Boolean) n.c();
        }
        return e2.d();
    }

    public Boolean j() {
        if (i().booleanValue()) {
            return Boolean.FALSE;
        }
        n11 d2 = n11.d();
        gj5 b = b(d2);
        if (b.d()) {
            return (Boolean) b.c();
        }
        gj5 n = n(d2);
        if (n.d()) {
            return (Boolean) n.c();
        }
        return null;
    }

    public final boolean k() {
        v11 e2 = v11.e();
        gj5 u = u(e2);
        if (u.d()) {
            if (this.a.isLastFetchFailed()) {
                return false;
            }
            this.c.n(e2.a(), ((Boolean) u.c()).booleanValue());
            return ((Boolean) u.c()).booleanValue();
        }
        gj5 b = b(e2);
        if (b.d()) {
            return ((Boolean) b.c()).booleanValue();
        }
        return e2.d().booleanValue();
    }

    public final boolean l() {
        u11 e2 = u11.e();
        gj5 x = x(e2);
        if (x.d()) {
            this.c.m(e2.a(), (String) x.c());
            return I((String) x.c());
        }
        gj5 e3 = e(e2);
        if (e3.d()) {
            return I((String) e3.c());
        }
        return I(e2.d());
    }

    public boolean m() {
        if (k() && !l()) {
            return true;
        }
        return false;
    }

    public final gj5 n(f21 f21Var) {
        return this.b.b(f21Var.b());
    }

    public final gj5 o(f21 f21Var) {
        return this.b.c(f21Var.b());
    }

    public final gj5 p(f21 f21Var) {
        return this.b.e(f21Var.b());
    }

    public long q() {
        q11 e2 = q11.e();
        gj5 w = w(e2);
        if (w.d() && H(((Long) w.c()).longValue())) {
            this.c.l(e2.a(), ((Long) w.c()).longValue());
            return ((Long) w.c()).longValue();
        }
        gj5 d2 = d(e2);
        if (d2.d() && H(((Long) d2.c()).longValue())) {
            return ((Long) d2.c()).longValue();
        }
        return e2.d().longValue();
    }

    public long r() {
        r11 e2 = r11.e();
        gj5 w = w(e2);
        if (w.d() && H(((Long) w.c()).longValue())) {
            this.c.l(e2.a(), ((Long) w.c()).longValue());
            return ((Long) w.c()).longValue();
        }
        gj5 d2 = d(e2);
        if (d2.d() && H(((Long) d2.c()).longValue())) {
            return ((Long) d2.c()).longValue();
        }
        return e2.d().longValue();
    }

    public float s() {
        s11 e2 = s11.e();
        gj5 v = v(e2);
        if (v.d() && L(((Float) v.c()).floatValue())) {
            this.c.k(e2.a(), ((Float) v.c()).floatValue());
            return ((Float) v.c()).floatValue();
        }
        gj5 c = c(e2);
        if (c.d() && L(((Float) c.c()).floatValue())) {
            return ((Float) c.c()).floatValue();
        }
        return e2.d().floatValue();
    }

    public long t() {
        t11 e2 = t11.e();
        gj5 w = w(e2);
        if (w.d() && N(((Long) w.c()).longValue())) {
            this.c.l(e2.a(), ((Long) w.c()).longValue());
            return ((Long) w.c()).longValue();
        }
        gj5 d2 = d(e2);
        if (d2.d() && N(((Long) d2.c()).longValue())) {
            return ((Long) d2.c()).longValue();
        }
        return e2.d().longValue();
    }

    public final gj5 u(f21 f21Var) {
        return this.a.getBoolean(f21Var.c());
    }

    public final gj5 v(f21 f21Var) {
        return this.a.getFloat(f21Var.c());
    }

    public final gj5 w(f21 f21Var) {
        return this.a.getLong(f21Var.c());
    }

    public final gj5 x(f21 f21Var) {
        return this.a.getString(f21Var.c());
    }

    public long y() {
        w11 e2 = w11.e();
        gj5 p = p(e2);
        if (p.d() && J(((Long) p.c()).longValue())) {
            return ((Long) p.c()).longValue();
        }
        gj5 w = w(e2);
        if (w.d() && J(((Long) w.c()).longValue())) {
            this.c.l(e2.a(), ((Long) w.c()).longValue());
            return ((Long) w.c()).longValue();
        }
        gj5 d2 = d(e2);
        if (d2.d() && J(((Long) d2.c()).longValue())) {
            return ((Long) d2.c()).longValue();
        }
        return e2.d().longValue();
    }

    public long z() {
        x11 e2 = x11.e();
        gj5 p = p(e2);
        if (p.d() && J(((Long) p.c()).longValue())) {
            return ((Long) p.c()).longValue();
        }
        gj5 w = w(e2);
        if (w.d() && J(((Long) w.c()).longValue())) {
            this.c.l(e2.a(), ((Long) w.c()).longValue());
            return ((Long) w.c()).longValue();
        }
        gj5 d2 = d(e2);
        if (d2.d() && J(((Long) d2.c()).longValue())) {
            return ((Long) d2.c()).longValue();
        }
        return e2.d().longValue();
    }
}
