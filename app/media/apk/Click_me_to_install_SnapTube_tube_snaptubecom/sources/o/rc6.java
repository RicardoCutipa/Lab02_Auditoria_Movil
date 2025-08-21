package o;

import androidx.core.app.NotificationCompat;
import com.vungle.ads.internal.ui.AdActivity;
import java.util.List;
import java.util.concurrent.TimeUnit;
import o.iq3;
/* loaded from: classes5.dex */
public final class rc6 implements iq3.a {
    public final oc6 a;
    public final List b;
    public final int c;
    public final g62 d;
    public final di6 e;
    public final int f;
    public final int g;
    public final int h;
    public int i;

    public rc6(oc6 oc6Var, List list, int i, g62 g62Var, di6 di6Var, int i2, int i3, int i4) {
        cr3.f(oc6Var, NotificationCompat.CATEGORY_CALL);
        cr3.f(list, "interceptors");
        cr3.f(di6Var, AdActivity.REQUEST_KEY_EXTRA);
        this.a = oc6Var;
        this.b = list;
        this.c = i;
        this.d = g62Var;
        this.e = di6Var;
        this.f = i2;
        this.g = i3;
        this.h = i4;
    }

    public static /* synthetic */ rc6 c(rc6 rc6Var, int i, g62 g62Var, di6 di6Var, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = rc6Var.c;
        }
        if ((i5 & 2) != 0) {
            g62Var = rc6Var.d;
        }
        g62 g62Var2 = g62Var;
        if ((i5 & 4) != 0) {
            di6Var = rc6Var.e;
        }
        di6 di6Var2 = di6Var;
        if ((i5 & 8) != 0) {
            i2 = rc6Var.f;
        }
        int i6 = i2;
        if ((i5 & 16) != 0) {
            i3 = rc6Var.g;
        }
        int i7 = i3;
        if ((i5 & 32) != 0) {
            i4 = rc6Var.h;
        }
        return rc6Var.b(i, g62Var2, di6Var2, i6, i7, i4);
    }

    @Override // o.iq3.a
    public gk6 a(di6 di6Var) {
        cr3.f(di6Var, AdActivity.REQUEST_KEY_EXTRA);
        if (this.c < this.b.size()) {
            this.i++;
            g62 g62Var = this.d;
            if (g62Var != null) {
                if (g62Var.j().g(di6Var.k())) {
                    if (this.i != 1) {
                        throw new IllegalStateException(("network interceptor " + this.b.get(this.c - 1) + " must call proceed() exactly once").toString());
                    }
                } else {
                    throw new IllegalStateException(("network interceptor " + this.b.get(this.c - 1) + " must retain the same host and port").toString());
                }
            }
            rc6 c = c(this, this.c + 1, null, di6Var, 0, 0, 0, 58, null);
            iq3 iq3Var = (iq3) this.b.get(this.c);
            gk6 intercept = iq3Var.intercept(c);
            if (intercept != null) {
                if (this.d != null && this.c + 1 < this.b.size() && c.i != 1) {
                    throw new IllegalStateException(("network interceptor " + iq3Var + " must call proceed() exactly once").toString());
                } else if (intercept.a() != null) {
                    return intercept;
                } else {
                    throw new IllegalStateException(("interceptor " + iq3Var + " returned a response with no body").toString());
                }
            }
            throw new NullPointerException("interceptor " + iq3Var + " returned null");
        }
        throw new IllegalStateException("Check failed.".toString());
    }

    public final rc6 b(int i, g62 g62Var, di6 di6Var, int i2, int i3, int i4) {
        cr3.f(di6Var, AdActivity.REQUEST_KEY_EXTRA);
        return new rc6(this.a, this.b, i, g62Var, di6Var, i2, i3, i4);
    }

    @Override // o.iq3.a
    public ig0 call() {
        return this.a;
    }

    @Override // o.iq3.a
    public n21 connection() {
        g62 g62Var = this.d;
        if (g62Var == null) {
            return null;
        }
        return g62Var.h();
    }

    public final oc6 d() {
        return this.a;
    }

    public final int e() {
        return this.f;
    }

    public final g62 f() {
        return this.d;
    }

    public final int g() {
        return this.g;
    }

    public final di6 h() {
        return this.e;
    }

    public final int i() {
        return this.h;
    }

    public int j() {
        return this.g;
    }

    @Override // o.iq3.a
    public di6 request() {
        return this.e;
    }

    @Override // o.iq3.a
    public iq3.a withConnectTimeout(int i, TimeUnit timeUnit) {
        cr3.f(timeUnit, "unit");
        if (this.d == null) {
            return c(this, 0, null, null, si8.k("connectTimeout", i, timeUnit), 0, 0, 55, null);
        }
        throw new IllegalStateException("Timeouts can't be adjusted in a network interceptor".toString());
    }

    @Override // o.iq3.a
    public iq3.a withReadTimeout(int i, TimeUnit timeUnit) {
        cr3.f(timeUnit, "unit");
        if (this.d == null) {
            return c(this, 0, null, null, 0, si8.k("readTimeout", i, timeUnit), 0, 47, null);
        }
        throw new IllegalStateException("Timeouts can't be adjusted in a network interceptor".toString());
    }

    @Override // o.iq3.a
    public iq3.a withWriteTimeout(int i, TimeUnit timeUnit) {
        cr3.f(timeUnit, "unit");
        if (this.d == null) {
            return c(this, 0, null, null, 0, 0, si8.k("writeTimeout", i, timeUnit), 31, null);
        }
        throw new IllegalStateException("Timeouts can't be adjusted in a network interceptor".toString());
    }
}
