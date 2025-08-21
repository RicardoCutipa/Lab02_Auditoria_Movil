package com.snaptube.player_guide;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.text.format.DateUtils;
import com.snaptube.ads_log_v2.AdLogAttributionCache;
import com.snaptube.ads_log_v2.AdLogV2Event;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import com.snaptube.util.ProductionEnv;
import java.io.File;
import o.bl5;
import o.bz3;
import o.cr3;
import o.eb8;
import o.i14;
import o.m03;
import o.tu2;
import o.wq7;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes3.dex */
public final class LpFirstLaunchCheck {
    public static final LpFirstLaunchCheck a = new LpFirstLaunchCheck();
    public static final i14 b = kotlin.b.b(new tu2() { // from class: com.snaptube.player_guide.LpFirstLaunchCheck$udid$2
        @Override // o.tu2
        public final String invoke() {
            return eb8.g(PhoenixApplication.y());
        }
    });
    public static final i14 c = kotlin.b.b(new tu2() { // from class: com.snaptube.player_guide.LpFirstLaunchCheck$enableCanShow$2
        @Override // o.tu2
        @NotNull
        public final Boolean invoke() {
            return Boolean.valueOf(Config.m1().getBoolean("key.enable_lp_guide_can_show_optimize", false));
        }
    });
    public static final i14 d = kotlin.b.b(new tu2() { // from class: com.snaptube.player_guide.LpFirstLaunchCheck$enableAutoLaunch$2
        @Override // o.tu2
        @NotNull
        public final Boolean invoke() {
            return Boolean.valueOf(Config.m1().getBoolean("key.enable_lp_guide_auto_launch", false));
        }
    });
    public static final i14 e = kotlin.b.b(new tu2() { // from class: com.snaptube.player_guide.LpFirstLaunchCheck$gpApk$2
        @Override // o.tu2
        @NotNull
        public final Integer invoke() {
            return Integer.valueOf(Config.i1().getInt("key.enable_lp_guide_gp_and_apk", 0));
        }
    });
    public static volatile boolean f;
    public static volatile PlayerGuideAdPos g;

    public static final boolean b(PlayerGuideAdPos playerGuideAdPos) {
        cr3.f(playerGuideAdPos, IntentUtil.POS);
        if (!m03.f(playerGuideAdPos) || !cr3.a("com.dywx.larkplayer", m03.x(playerGuideAdPos))) {
            return false;
        }
        return !a.i();
    }

    public static final void c(boolean z, String str) {
        boolean z2;
        cr3.f(str, "packageName");
        if (!cr3.a(str, "com.dywx.larkplayer")) {
            return;
        }
        if (z && !bz3.a.d()) {
            z2 = false;
        } else {
            z2 = true;
        }
        f = z2;
    }

    public static final void m(boolean z, String str) {
        cr3.f(str, "packageName");
        if (z && cr3.a(str, "com.dywx.larkplayer") && !bz3.a.d()) {
            Config.c0().edit().putBoolean("has_launch_lp_when_front", true).apply();
        }
    }

    public static final void n() {
        PlayerGuideAdPos playerGuideAdPos = g;
        if (playerGuideAdPos != null) {
            m03.b0().e(m03.z(playerGuideAdPos));
        }
        g = null;
    }

    public final void a() {
        String str;
        if (!bl5.e(PhoenixApplication.y(), "com.dywx.larkplayer")) {
            d();
            return;
        }
        AdLogV2Event l = AdLogAttributionCache.j().l("com.dywx.larkplayer");
        if (l != null) {
            str = l.getAdPos();
        } else {
            str = null;
        }
        if (!m03.b(m03.i(str)) || !f || i()) {
            return;
        }
        IPlayerGuide b0 = m03.b0();
        if (b0 instanceof f) {
            ProductionEnv.d("LpFirstLaunchCheck", "checkAutoLaunch: ");
            ((f) b0).onAppInstalled("com.dywx.larkplayer", false);
        }
    }

    public final void d() {
        Config.c0().edit().putBoolean("guide_provider_has_queries", false).putBoolean("has_launch_lp_when_front", false).apply();
    }

    public final boolean e() {
        return ((Boolean) d.getValue()).booleanValue();
    }

    public final boolean f() {
        return ((Boolean) c.getValue()).booleanValue();
    }

    public final int g() {
        return ((Number) e.getValue()).intValue();
    }

    public final boolean h() {
        return Config.c0().getBoolean("guide_provider_has_queries", false);
    }

    public final boolean i() {
        int i;
        try {
            File externalFilesDir = PhoenixApplication.y().getExternalFilesDir(null);
            cr3.c(externalFilesDir);
            String absolutePath = externalFilesDir.getAbsolutePath();
            cr3.e(absolutePath, "getAppContext().getExter…sDir(null)!!.absolutePath");
            String packageName = PhoenixApplication.y().getPackageName();
            cr3.e(packageName, "getAppContext().packageName");
            if (new File(wq7.G(absolutePath, packageName, "com.dywx.larkplayer", false, 4, null), "launch.txt").exists()) {
                return true;
            }
        } catch (Throwable th) {
            ProductionEnv.throwExceptForDebugging("TmpDebugException", th);
        }
        if (h() || j()) {
            return true;
        }
        PackageInfo b2 = bl5.b(PhoenixApplication.y(), "com.dywx.larkplayer");
        if (b2 != null) {
            if (!DateUtils.isToday(b2.firstInstallTime)) {
                return true;
            }
            if (Build.VERSION.SDK_INT >= 26) {
                ApplicationInfo applicationInfo = b2.applicationInfo;
                if (applicationInfo != null) {
                    i = applicationInfo.category;
                    if (i == -1) {
                        return false;
                    }
                }
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean j() {
        return Config.c0().getBoolean("has_launch_lp_when_front", false);
    }

    public final void k(PlayerGuideAdPos playerGuideAdPos) {
        g = playerGuideAdPos;
    }

    public final void l() {
        Config.c0().edit().putBoolean("guide_provider_has_queries", true).apply();
    }
}
