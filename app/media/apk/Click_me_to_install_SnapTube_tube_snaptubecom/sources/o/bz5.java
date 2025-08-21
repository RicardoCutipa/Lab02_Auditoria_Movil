package o;

import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;
/* loaded from: classes3.dex */
public final class bz5 {
    public static final bz5 a = new bz5();

    public static final void a() {
        xb3 f = gm3.d().f();
        if (f == null) {
            return;
        }
        f.n("");
        f.g("");
    }

    public static final az5 b() {
        md3 g;
        xb3 f = gm3.d().f();
        if (f == null || (g = gm3.d().g()) == null) {
            return null;
        }
        if (System.currentTimeMillis() > f.d() + (g.n() * 1000)) {
            return null;
        }
        String f2 = f.f();
        String c = f.c();
        if (f2 == null || f2.length() == 0 || c == null || c.length() == 0 || !c(c)) {
            return null;
        }
        return new az5(c, f2);
    }

    public static final boolean c(String str) {
        if (str == null || str.length() <= 16) {
            return false;
        }
        return true;
    }

    public static final void d(az5 az5Var) {
        cr3.f(az5Var, DbParams.KEY_CHANNEL_RESULT);
        xb3 f = gm3.d().f();
        if (f != null) {
            f.n(az5Var.c);
            f.g(az5Var.a);
            f.j(System.currentTimeMillis());
        }
    }
}
