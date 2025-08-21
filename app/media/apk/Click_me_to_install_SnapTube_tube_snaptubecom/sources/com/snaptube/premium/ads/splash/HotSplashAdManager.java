package com.snaptube.premium.ads.splash;

import com.snaptube.ads.base.AdsPos;
import com.snaptube.ads.feedback.data.AdFbPostKey;
import com.snaptube.premium.ads.SplashAdManager;
import com.snaptube.premium.ads.splash.HotSplashAdManager;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import com.wandoujia.base.config.GlobalConfig;
import java.util.regex.Pattern;
import kotlin.b;
import o.cr3;
import o.d61;
import o.eb8;
import o.eu2;
import o.fb1;
import o.i14;
import o.it3;
import o.ke;
import o.nn1;
import o.tu2;
import o.un;
import o.vb;
import o.wd;
import o.zd0;
/* loaded from: classes3.dex */
public final class HotSplashAdManager {
    public static final HotSplashAdManager a = new HotSplashAdManager();
    public static final i14 b = b.b(new tu2() { // from class: com.snaptube.premium.ads.splash.HotSplashAdManager$PATTERN_HOT_SPLASH_ENABLED$2
        @Override // o.tu2
        public final Pattern invoke() {
            return Pattern.compile("^.{15}f.+$");
        }
    });
    public static final String c = AdsPos.HOT_SPLASH.pos();
    public static it3 d;

    public static final boolean e() {
        return Config.B3(a.c());
    }

    public static final void g() {
        String pos = AdsPos.HOT_SPLASH.pos();
        if (!e() || !wd.w(pos)) {
            return;
        }
        eu2 eu2Var = eu2.a;
        cr3.e(pos, AdFbPostKey.AD_POS);
        if (!eu2Var.e(pos, SplashAdManager.d0().Z())) {
            return;
        }
        ((un) fb1.a(PhoenixApplication.y())).F0().c(vb.e.a(pos).a("ad_request_scene", "enter_background"));
    }

    public final boolean c() {
        String g = eb8.g(GlobalConfig.getAppContext());
        if (g == null || g.length() == 0) {
            return true;
        }
        return !d().matcher(g).matches();
    }

    public final Pattern d() {
        return (Pattern) b.getValue();
    }

    public final void f() {
        Runnable runnable = new Runnable() { // from class: o.a63
            @Override // java.lang.Runnable
            public final void run() {
                HotSplashAdManager.g();
            }
        };
        runnable.run();
        i(runnable);
    }

    public final void h() {
        it3 it3Var = d;
        if (it3Var != null) {
            it3.a.a(it3Var, null, 1, null);
        }
    }

    public final void i(Runnable runnable) {
        it3 d2;
        if (ke.a(PhoenixApplication.y()).i()) {
            it3 it3Var = d;
            if (it3Var != null) {
                it3.a.a(it3Var, null, 1, null);
            }
            d2 = zd0.d(d61.a(nn1.c().q0()), null, null, new HotSplashAdManager$tryBackgroundDelayedPreload$1(runnable, null), 3, null);
            d = d2;
        }
    }
}
