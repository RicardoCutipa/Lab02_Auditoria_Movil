package o;

import java.util.Random;
/* loaded from: classes3.dex */
public class zy5 {
    public static final a b = new a(null);
    public static final int c = new Random().nextInt(100);
    public final String a;

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public zy5(String str) {
        cr3.f(str, "providerName");
        this.a = str;
    }

    public static /* synthetic */ void f(zy5 zy5Var, long j, String str, Throwable th, int i, Object obj) {
        if (obj == null) {
            if ((i & 4) != 0) {
                th = null;
            }
            zy5Var.e(j, str, th);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logFail");
    }

    public mf3 a(String str) {
        mf3 property = d78.g(str).setProperty("position_source", this.a);
        cr3.e(property, "getReportBuilder(action)…on_source\", providerName)");
        return property;
    }

    public boolean b() {
        if (c < 10) {
            return true;
        }
        return false;
    }

    public final void c(long j) {
        if (!b()) {
            return;
        }
        a("potoken_delay_ok").setProperty("elapsed", Long.valueOf(j)).reportEvent();
    }

    public final void d(long j, String str) {
        f(this, j, str, null, 4, null);
    }

    public final void e(long j, String str, Throwable th) {
        if (!b()) {
            return;
        }
        mf3 property = a("potoken_fail").setProperty("elapsed", Long.valueOf(j)).setProperty("error", str);
        if (th != null) {
            property.setProperty("cause", th.getMessage());
        }
        property.reportEvent();
    }

    public final void g() {
        if (!b()) {
            return;
        }
        a("potoken_start").reportEvent();
    }

    public final void h(long j) {
        if (!b()) {
            return;
        }
        a("potoken_ok").setProperty("elapsed", Long.valueOf(j)).reportEvent();
    }

    public final void i(long j, String str) {
        if (!b()) {
            return;
        }
        a("potoken_inner_fail").setProperty("elapsed", Long.valueOf(j)).setProperty("error", str).reportEvent();
    }
}
