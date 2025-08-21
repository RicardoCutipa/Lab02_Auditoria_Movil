package o;

import android.view.View;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.ads.base.AdsPos;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import o.ve7;
/* loaded from: classes3.dex */
public final class yc0 {
    public static final yc0 a = new yc0();
    public static long b;
    public static int c;
    public static final String d;

    static {
        String pos = AdsPos.NATIVE_BROWSER_BANNER.pos();
        cr3.e(pos, "NATIVE_BROWSER_BANNER.pos()");
        d = pos;
    }

    public static final void k(ve7.c cVar, View view) {
        cVar.b();
    }

    public final boolean b() {
        int d2;
        long currentTimeMillis = System.currentTimeMillis();
        int e = e();
        if (e != 0 && currentTimeMillis - b < e * 1000) {
            ProductionEnv.debugLog("BrowserAdHelper", " can`t show ad as minRefreshTime " + e);
            return false;
        } else if (g()) {
            return false;
        } else {
            long j = GlobalConfig.getGenericSharedPrefs().getLong("browser_ad_close_timestamp", 0L);
            if (j <= 0 || (d2 = d()) == 0) {
                return true;
            }
            if (d2 < 0) {
                return !rd1.h(j, currentTimeMillis);
            }
            if (j + (d2 * pd1.a) >= currentTimeMillis) {
                return false;
            }
            return true;
        }
    }

    public final boolean c() {
        com.snaptube.premium.ads.b x = PhoenixApplication.B().x();
        String str = d;
        Boolean X = x.X("/" + str + "/can_show_tips", false);
        cr3.e(X, "getInstance().adsManager…s}/can_show_tips\", false)");
        return X.booleanValue();
    }

    public final int d() {
        com.snaptube.premium.ads.b x = PhoenixApplication.B().x();
        String str = d;
        return x.c0("/" + str + "/keep_ads_off_time_hr", 0);
    }

    public final int e() {
        com.snaptube.premium.ads.b x = PhoenixApplication.B().x();
        String str = d;
        return x.c0("/" + str + "/min_refresh_time_second", 0);
    }

    public final int f() {
        com.snaptube.premium.ads.b x = PhoenixApplication.B().x();
        String str = d;
        return x.c0("/" + str + "/max_show_count", 0);
    }

    public final boolean g() {
        int i;
        int f = f();
        if (1 <= f && f < (i = c)) {
            ProductionEnv.debugLog("BrowserAdHelper", " can`t show ad as showMaxCount " + i);
            return true;
        }
        return false;
    }

    public final void h() {
        ProductionEnv.debugLog("BrowserAdHelper", "record Ad Show");
        b = System.currentTimeMillis();
        c++;
    }

    public final void i() {
        GlobalConfig.getGenericSharedPrefs().edit().putLong("browser_ad_close_timestamp", System.currentTimeMillis()).apply();
    }

    public final void j(View view) {
        int d2;
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        if (!c() || (d2 = d()) == 0) {
            return;
        }
        String string = view.getContext().getString(R.string.not_show_today);
        cr3.e(string, "view.context.getString(c….R.string.not_show_today)");
        if (d2 > 0 && d2 < pd1.b) {
            string = view.getContext().getString(R.string.not_show_in_hours, Integer.valueOf(d2));
            cr3.e(string, "view.context.getString(c…_in_hours, keepAdOffTime)");
        } else if (d2 > 0) {
            string = view.getContext().getString(R.string.not_show_in_days, Integer.valueOf((int) (d2 / pd1.b)));
            cr3.e(string, "view.context.getString(c…g.not_show_in_days, days)");
        }
        final ve7.c g = ve7.g(view, string, 0);
        g.c(R.string.get, new View.OnClickListener() { // from class: o.xc0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                yc0.k(ve7.c.this, view2);
            }
        });
        g.f();
    }
}
