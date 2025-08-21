package com.snaptube.plugin.extension.nonlifecycle.viewmodel;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.format.DateUtils;
import com.snaptube.ads.activity.SplashAdActivity;
import com.snaptube.ads.base.AdsPos;
import com.snaptube.ads.feedback.data.AdFbPostKey;
import com.snaptube.ads_log_v2.AdImpressionSceneTrack;
import com.snaptube.player_guide.IPlayerGuide;
import com.snaptube.player_guide.IPlayerGuideConfig;
import com.snaptube.player_guide.PlayerGuideAdPos;
import com.snaptube.player_guide.h;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import o.cn0;
import o.cr3;
import o.du2;
import o.el3;
import o.eu2;
import o.eu4;
import o.fb1;
import o.hc3;
import o.i14;
import o.j78;
import o.ke;
import o.m03;
import o.m83;
import o.oh4;
import o.t9;
import o.tb;
import o.tb6;
import o.tu2;
import o.uc;
import o.vb;
import o.vl5;
import o.z06;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes3.dex */
public final class StartDownloadAdViewModel {
    public static final StartDownloadAdViewModel a;
    public static final AdsPos b;
    public static final String c;
    public static final String d;
    public static final String e;
    public static final String f;
    public static final PlayerGuideAdPos g;
    public static final i14 h;
    public static final i14 i;
    public static final i14 j;

    /* loaded from: classes3.dex */
    public static final class a implements du2 {
        @Override // o.du2
        public Bundle a(String str, Bundle bundle) {
            return du2.a.a(this, str, bundle);
        }

        @Override // o.du2
        public uc b(String str, Bundle bundle) {
            int i;
            cr3.f(str, AdFbPostKey.AD_POS);
            SharedPreferences genericSharedPrefs = GlobalConfig.getGenericSharedPrefs();
            StartDownloadAdViewModel startDownloadAdViewModel = StartDownloadAdViewModel.a;
            cr3.e(genericSharedPrefs, "prefs");
            int l = startDownloadAdViewModel.l(genericSharedPrefs);
            if (vl5.h(bundle) && l >= 0 && l < startDownloadAdViewModel.q()) {
                startDownloadAdViewModel.F(genericSharedPrefs, startDownloadAdViewModel.l(genericSharedPrefs) + 1);
                int q = startDownloadAdViewModel.q();
                return new uc.b("in install ad impression interval", "interval=" + q + ",afterLastGuideImpressionDownloadCount=" + l);
            }
            int i2 = 0;
            if (bundle != null) {
                i = bundle.getInt("key_interval");
            } else {
                i = 0;
            }
            if (bundle != null) {
                i2 = bundle.getInt("key_start_count");
            }
            if (i >= 0 && i2 > 0) {
                int n = startDownloadAdViewModel.n(genericSharedPrefs);
                if (n >= i2) {
                    int k = startDownloadAdViewModel.k(genericSharedPrefs);
                    if (k >= 0 && k < i) {
                        startDownloadAdViewModel.E(genericSharedPrefs, startDownloadAdViewModel.k(genericSharedPrefs) + 1);
                        return new uc.b("in download count interval", "interval=" + i + ",afterLastAdImpressionDownloadCount=" + k);
                    }
                    return uc.c.d;
                }
                return new uc.b("in start download limit", "startCount=" + i2 + ",todayDownloadCount=" + n + "}");
            }
            return new uc.b("invalid param", "interval=" + i + ",startCount=" + i2);
        }

        @Override // o.du2
        public uc c(String str, Bundle bundle) {
            double d;
            cr3.f(str, AdFbPostKey.AD_POS);
            StartDownloadAdViewModel startDownloadAdViewModel = StartDownloadAdViewModel.a;
            startDownloadAdViewModel.D();
            if (bundle != null) {
                d = vl5.f(bundle);
            } else {
                d = 0.0d;
            }
            if (startDownloadAdViewModel.v(d)) {
                return uc.c.d;
            }
            return new uc.b("strategy fail", "");
        }
    }

    /* loaded from: classes3.dex */
    public static final class b implements du2 {
        @Override // o.du2
        public Bundle a(String str, Bundle bundle) {
            return du2.a.a(this, str, bundle);
        }

        @Override // o.du2
        public uc b(String str, Bundle bundle) {
            int i;
            int i2;
            boolean z;
            cr3.f(str, AdFbPostKey.AD_POS);
            if (bundle != null) {
                i = bundle.getInt("key_interval");
            } else {
                i = 0;
            }
            if (bundle != null) {
                i2 = bundle.getInt("key_start_count");
            } else {
                i2 = 0;
            }
            if (bundle != null) {
                z = bundle.getBoolean("key_ad_shown");
            } else {
                z = false;
            }
            if (i >= 0 && i2 > 0) {
                SharedPreferences genericSharedPrefs = GlobalConfig.getGenericSharedPrefs();
                StartDownloadAdViewModel startDownloadAdViewModel = StartDownloadAdViewModel.a;
                cr3.e(genericSharedPrefs, "prefs");
                if (startDownloadAdViewModel.n(genericSharedPrefs) >= i2) {
                    int l = startDownloadAdViewModel.l(genericSharedPrefs);
                    if (l >= 0 && l < i) {
                        startDownloadAdViewModel.F(genericSharedPrefs, startDownloadAdViewModel.l(genericSharedPrefs) + 1);
                        return new uc.b("in download count interval", "interval=" + i + ",afterLastGuideImpressionDownloadCount=" + l);
                    } else if (!z) {
                        startDownloadAdViewModel.I();
                        startDownloadAdViewModel.F(genericSharedPrefs, 0);
                        t9.a aVar = t9.a;
                        aVar.b(System.currentTimeMillis());
                        aVar.c(1);
                        return uc.c.d;
                    } else {
                        return new uc.b("ad show", "");
                    }
                }
                return new uc.b("invalid param", "interval=" + i + ",startCount=" + i2);
            }
            return new uc.b("invalid param", "interval=" + i + ",startCount=" + i2);
        }

        @Override // o.du2
        public uc c(String str, Bundle bundle) {
            cr3.f(str, AdFbPostKey.AD_POS);
            return uc.c.d;
        }
    }

    static {
        StartDownloadAdViewModel startDownloadAdViewModel = new StartDownloadAdViewModel();
        a = startDownloadAdViewModel;
        AdsPos adsPos = AdsPos.START_DOWNLOAD_INTERSTITIAL;
        b = adsPos;
        String pos = adsPos.pos();
        c = pos + "_download_count";
        String pos2 = adsPos.pos();
        d = pos2 + "_last_download_count_time";
        String pos3 = adsPos.pos();
        e = pos3 + "_after_ad_impression_download_count";
        String pos4 = adsPos.pos();
        f = pos4 + "_after_guide_impression_download_count";
        g = PlayerGuideAdPos.AD_POS_START_DOWNLOAD_INTERSTITIAL;
        h = kotlin.b.b(new tu2() { // from class: com.snaptube.plugin.extension.nonlifecycle.viewmodel.StartDownloadAdViewModel$playerGuide$2
            @Override // o.tu2
            public final IPlayerGuide invoke() {
                return m03.b0();
            }
        });
        i = kotlin.b.b(new tu2() { // from class: com.snaptube.plugin.extension.nonlifecycle.viewmodel.StartDownloadAdViewModel$installedAdImpressionInterval$2
            @Override // o.tu2
            @NotNull
            public final Integer invoke() {
                PlayerGuideAdPos playerGuideAdPos;
                playerGuideAdPos = StartDownloadAdViewModel.g;
                Integer c2 = h.c(m03.p(playerGuideAdPos), IPlayerGuideConfig.Key.INSTALLED_USER_AD_IMPRESSION_INTERVAL.getName());
                if (c2 == null) {
                    return 4;
                }
                return c2;
            }
        });
        j = kotlin.b.b(new tu2() { // from class: com.snaptube.plugin.extension.nonlifecycle.viewmodel.StartDownloadAdViewModel$preloadBlockPercentage$2
            @Override // o.tu2
            @NotNull
            public final Double invoke() {
                return Double.valueOf(ke.a(j78.a()).H());
            }
        });
        startDownloadAdViewModel.C();
    }

    public static final void A(String str) {
        cr3.f(str, "scene");
        B(null, str, 1, null);
    }

    public static /* synthetic */ void B(Bundle bundle, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            bundle = null;
        }
        z(bundle, str);
    }

    public static final boolean J(Context context, Bundle bundle) {
        cr3.f(context, "context");
        ProductionEnv.d("StartDownloadAdViewModel", "尝试展示下载后广告或导流");
        StartDownloadAdViewModel startDownloadAdViewModel = a;
        if (!startDownloadAdViewModel.w(bundle)) {
            ProductionEnv.d("StartDownloadAdViewModel", "下载后广告场景不符合");
            return false;
        }
        boolean a2 = t9.a.a();
        if (m03.b0().b(g)) {
            return startDownloadAdViewModel.K(context, bundle, 1, startDownloadAdViewModel.q());
        }
        eu4 p = startDownloadAdViewModel.p(a2);
        boolean K = startDownloadAdViewModel.K(context, bundle, p.a().b(), p.a().a());
        boolean L = startDownloadAdViewModel.L(bundle, K, p.b().b(), p.b().a());
        if (!K && !L) {
            return false;
        }
        return true;
    }

    public static final void y(Bundle bundle) {
        StartDownloadAdViewModel startDownloadAdViewModel = a;
        SharedPreferences genericSharedPrefs = GlobalConfig.getGenericSharedPrefs();
        cr3.e(genericSharedPrefs, "getGenericSharedPrefs()");
        int n = startDownloadAdViewModel.n(genericSharedPrefs);
        SharedPreferences genericSharedPrefs2 = GlobalConfig.getGenericSharedPrefs();
        cr3.e(genericSharedPrefs2, "getGenericSharedPrefs()");
        long r = startDownloadAdViewModel.r(genericSharedPrefs2);
        ProductionEnv.d("StartDownloadAdViewModel", "onDownload " + n + " " + r);
        startDownloadAdViewModel.D();
        SharedPreferences genericSharedPrefs3 = GlobalConfig.getGenericSharedPrefs();
        cr3.e(genericSharedPrefs3, "getGenericSharedPrefs()");
        startDownloadAdViewModel.G(genericSharedPrefs3, startDownloadAdViewModel.n(genericSharedPrefs3) + 1);
        if (startDownloadAdViewModel.w(bundle)) {
            ProductionEnv.d("StartDownloadAdViewModel", "下载次数+1");
        }
    }

    public static final void z(Bundle bundle, String str) {
        int k;
        cr3.f(str, "scene");
        StartDownloadAdViewModel startDownloadAdViewModel = a;
        if (startDownloadAdViewModel.w(bundle)) {
            eu2 eu2Var = eu2.a;
            AdsPos adsPos = b;
            String pos = adsPos.pos();
            cr3.e(pos, "adPos.pos()");
            if (eu2Var.e(pos, startDownloadAdViewModel.m(bundle))) {
                ProductionEnv.d("StartDownloadAdViewModel", "预加载下载后插屏广告位");
                String pos2 = adsPos.pos();
                cr3.e(pos2, "adPos.pos()");
                if (eu2Var.m(pos2, startDownloadAdViewModel.m(bundle))) {
                    String pos3 = adsPos.pos();
                    cr3.e(pos3, "adPos.pos()");
                    k = tb6.c(eu2Var.g(pos3), 0);
                } else {
                    int a2 = startDownloadAdViewModel.p(t9.a.a()).a().a();
                    SharedPreferences genericSharedPrefs = GlobalConfig.getGenericSharedPrefs();
                    cr3.e(genericSharedPrefs, "getGenericSharedPrefs()");
                    k = a2 - startDownloadAdViewModel.k(genericSharedPrefs);
                }
                tb F0 = ((com.snaptube.premium.app.a) fb1.a(PhoenixApplication.y())).F0();
                vb.a aVar = vb.e;
                String pos4 = adsPos.pos();
                cr3.e(pos4, "adPos.pos()");
                F0.c(aVar.a(pos4).a("ad_request_scene", str).a("available_download_count", Integer.valueOf(k)));
            }
        }
    }

    public final void C() {
        eu2 eu2Var = eu2.a;
        AdsPos adsPos = b;
        String pos = adsPos.pos();
        cr3.e(pos, "adPos.pos()");
        eu2Var.k(pos, new a());
        String pos2 = adsPos.pos();
        cr3.e(pos2, "adPos.pos()");
        eu2Var.l(pos2, new b());
    }

    public final void D() {
        SharedPreferences genericSharedPrefs = GlobalConfig.getGenericSharedPrefs();
        cr3.e(genericSharedPrefs, "getGenericSharedPrefs()");
        if (!DateUtils.isToday(r(genericSharedPrefs))) {
            ProductionEnv.d("StartDownloadAdViewModel", "上次执行不是今日，清空缓存信息");
            SharedPreferences genericSharedPrefs2 = GlobalConfig.getGenericSharedPrefs();
            StartDownloadAdViewModel startDownloadAdViewModel = a;
            cr3.e(genericSharedPrefs2, "resetCounterIfCrossedDay$lambda$4");
            startDownloadAdViewModel.H(genericSharedPrefs2, System.currentTimeMillis());
            t9.a aVar = t9.a;
            aVar.b(0L);
            aVar.c(0);
            startDownloadAdViewModel.G(genericSharedPrefs2, 0);
            startDownloadAdViewModel.E(genericSharedPrefs2, -1);
            startDownloadAdViewModel.F(genericSharedPrefs2, -1);
        }
    }

    public final void E(SharedPreferences sharedPreferences, int i2) {
        SharedPreferences.Editor edit = sharedPreferences.edit();
        cr3.e(edit, "editor");
        edit.putInt(e, i2);
        edit.apply();
    }

    public final void F(SharedPreferences sharedPreferences, int i2) {
        SharedPreferences.Editor edit = sharedPreferences.edit();
        cr3.e(edit, "editor");
        edit.putInt(f, i2);
        edit.apply();
    }

    public final void G(SharedPreferences sharedPreferences, int i2) {
        SharedPreferences.Editor edit = sharedPreferences.edit();
        cr3.e(edit, "editor");
        edit.putInt(c, i2);
        edit.apply();
    }

    public final void H(SharedPreferences sharedPreferences, long j2) {
        SharedPreferences.Editor edit = sharedPreferences.edit();
        cr3.e(edit, "editor");
        edit.putLong(d, j2);
        edit.apply();
    }

    public final void I() {
        ProductionEnv.d("StartDownloadAdViewModel", "跳转 gp");
        s().h(g, null, null);
    }

    public final boolean K(Context context, Bundle bundle, int i2, int i3) {
        Bundle u = u(i2, i3, bundle);
        eu2 eu2Var = eu2.a;
        AdsPos adsPos = b;
        String pos = adsPos.pos();
        cr3.e(pos, "adPos.pos()");
        eu2Var.h(pos, u);
        String pos2 = adsPos.pos();
        cr3.e(pos2, "adPos.pos()");
        uc b2 = eu2Var.b(pos2, u);
        if (!uc.c.a(b2)) {
            AdImpressionSceneTrack adImpressionSceneTrack = AdImpressionSceneTrack.a;
            String pos3 = adsPos.pos();
            cr3.e(pos3, "adPos.pos()");
            adImpressionSceneTrack.a(pos3, b2);
            return false;
        } else if (x()) {
            ProductionEnv.d("StartDownloadAdViewModel", "下载后广告场景有已加载广告，展示广告");
            SplashAdActivity.h1(context, true, "hot_launch", adsPos.pos(), false, null);
            SharedPreferences genericSharedPrefs = GlobalConfig.getGenericSharedPrefs();
            cr3.e(genericSharedPrefs, "getGenericSharedPrefs()");
            E(genericSharedPrefs, 0);
            t9.a aVar = t9.a;
            aVar.b(System.currentTimeMillis());
            aVar.c(2);
            return true;
        } else {
            AdImpressionSceneTrack adImpressionSceneTrack2 = AdImpressionSceneTrack.a;
            String pos4 = adsPos.pos();
            cr3.e(pos4, "adPos.pos()");
            adImpressionSceneTrack2.a(pos4, new uc.b("no cache", ""));
            ProductionEnv.d("StartDownloadAdViewModel", "下载后广告场景无加载广告，调用预加载");
            B(null, "no_cache", 1, null);
            return false;
        }
    }

    public final boolean L(Bundle bundle, boolean z, int i2, int i3) {
        uc.a aVar = uc.c;
        eu2 eu2Var = eu2.a;
        String pos = b.pos();
        cr3.e(pos, "adPos.pos()");
        return aVar.a(eu2Var.d(pos, o(z, i2, i3, bundle)));
    }

    public final int k(SharedPreferences sharedPreferences) {
        return sharedPreferences.getInt(e, -1);
    }

    public final int l(SharedPreferences sharedPreferences) {
        return sharedPreferences.getInt(f, -1);
    }

    public final Bundle m(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        vl5.a(bundle2, t9.a.a(), m03.b0().b(g));
        bundle2.putDouble("key_preload_block_percentage", a.t());
        bundle2.putString("frequency_host", cn0.h(bundle));
        return bundle2;
    }

    public final int n(SharedPreferences sharedPreferences) {
        return sharedPreferences.getInt(c, 0);
    }

    public final Bundle o(boolean z, int i2, int i3, Bundle bundle) {
        Bundle u = u(i2, i3, bundle);
        u.putBoolean("key_ad_shown", z);
        return u;
    }

    public final eu4 p(boolean z) {
        IPlayerGuideConfig.Key key;
        int i2;
        IPlayerGuideConfig.a p = m03.p(g);
        if (z) {
            key = IPlayerGuideConfig.Key.UNINSTALLED_NEW_USER_IMPRESSION_STRATEGY;
        } else {
            key = IPlayerGuideConfig.Key.UNINSTALLED_OLD_USER_IMPRESSION_STRATEGY;
        }
        String name = key.getName();
        if (z) {
            i2 = -1;
        } else {
            i2 = 4;
        }
        int i3 = 1;
        el3 el3Var = new el3(1, i2);
        if (!z) {
            i3 = 4;
        }
        return h.i(p, name, new eu4(el3Var, new el3(i3, 4)));
    }

    public final int q() {
        return ((Number) i.getValue()).intValue();
    }

    public final long r(SharedPreferences sharedPreferences) {
        return sharedPreferences.getLong(d, 0L);
    }

    public final IPlayerGuide s() {
        Object value = h.getValue();
        cr3.e(value, "<get-playerGuide>(...)");
        return (IPlayerGuide) value;
    }

    public final double t() {
        return ((Number) j.getValue()).doubleValue();
    }

    public final Bundle u(int i2, int i3, Bundle bundle) {
        Bundle m = m(bundle);
        m.putInt("key_start_count", i2);
        m.putInt("key_interval", i3);
        return m;
    }

    public final boolean v(double d2) {
        int a2;
        int b2;
        SharedPreferences genericSharedPrefs = GlobalConfig.getGenericSharedPrefs();
        boolean a3 = t9.a.a();
        boolean b3 = m03.b0().b(g);
        if (b3 && a3) {
            int floor = (int) Math.floor(q() * d2);
            cr3.e(genericSharedPrefs, "prefs");
            int l = l(genericSharedPrefs);
            if (l >= 0 && l < floor) {
                return false;
            }
        }
        eu4 p = p(a3);
        if (b3) {
            a2 = q();
        } else {
            a2 = p.a().a();
        }
        if (b3) {
            b2 = 1;
        } else {
            b2 = p.a().b();
        }
        if (a2 < 0 || b2 <= 0) {
            return false;
        }
        cr3.e(genericSharedPrefs, "prefs");
        if (n(genericSharedPrefs) < Math.floor(b2 * d2)) {
            return false;
        }
        int floor2 = (int) Math.floor(a2 * d2);
        int k = k(genericSharedPrefs);
        if (k >= 0 && k < floor2) {
            return false;
        }
        return true;
    }

    public final boolean w(Bundle bundle) {
        String str;
        boolean z;
        if (bundle != null) {
            str = cn0.j(bundle);
        } else {
            str = null;
        }
        if (z06.a(str)) {
            return false;
        }
        if (bundle != null) {
            z = cr3.a(cn0.p(bundle), Boolean.TRUE);
        } else {
            z = false;
        }
        if (z) {
            return false;
        }
        return true;
    }

    public final boolean x() {
        hc3 b2 = oh4.b("IAdsManager");
        cr3.d(b2, "null cannot be cast to non-null type com.snaptube.ads.manager.IAdsManager");
        return ((m83) b2).b().a(b.pos());
    }
}
