package com.snaptube.premium.ads;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.webkit.WebView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.j;
import com.dayuwuxian.clean.ui.base.AppUninstallPopupActivity;
import com.snaptube.ads.SplashScreenWrapper;
import com.snaptube.ads.activity.SplashAdActivity;
import com.snaptube.ads.base.AdsPos;
import com.snaptube.ads.selfbuild.tracking.SnaptubeTrackingManager;
import com.snaptube.ads_log_v2.AdImpressionSceneTrack;
import com.snaptube.base.BaseApplication;
import com.snaptube.premium.ClipMonitor.ClipMonitorService;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.activity.ActionSendDispatchActivity;
import com.snaptube.premium.activity.ChooseDownloadPathActivity;
import com.snaptube.premium.activity.ChooseFormatActivity;
import com.snaptube.premium.activity.ExploreActivity;
import com.snaptube.premium.activity.ExternalDownloadDialogWrapperActivity;
import com.snaptube.premium.activity.LockFromInsideActivity;
import com.snaptube.premium.activity.LockFromSendActivity;
import com.snaptube.premium.activity.PhoneBoostActivity;
import com.snaptube.premium.activity.PhoneBoostInsideActivity;
import com.snaptube.premium.activity.PhoneBoostJumpActivity;
import com.snaptube.premium.activity.VideoWebViewActivity;
import com.snaptube.premium.activity.YoutubeVideoWebViewActivity;
import com.snaptube.premium.ads.SplashAdManager;
import com.snaptube.premium.ads.splash.HotSplashAdManager;
import com.snaptube.premium.ads.splash.RewardSplashAdActivity;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.guide.launch.LaunchGuideActivity;
import com.snaptube.premium.log.AppStartRecorder;
import com.snaptube.premium.log.LaunchLogger;
import com.snaptube.premium.log.counter.EventCounterManager;
import com.snaptube.premium.web.WebViewExtKt;
import com.snaptube.util.ProductionEnv;
import com.vungle.ads.BuildConfig;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.base.utils.RxBus;
import com.wandoujia.base.utils.ThreadPool;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import net.pubnative.mediation.utils.NewUserProtectionUtils;
import o.aa;
import o.c10;
import o.du2;
import o.eu2;
import o.fb1;
import o.i14;
import o.j24;
import o.ke;
import o.m83;
import o.n03;
import o.o1;
import o.oh4;
import o.tc;
import o.uc;
import o.un;
import o.vb;
import o.vu0;
import o.wd;
import o.wz0;
import o.xj7;
import o.y5;
import o.ym7;
/* loaded from: classes3.dex */
public class SplashAdManager implements androidx.lifecycle.g {
    public static final long q;
    public static final long r;
    public static volatile SplashAdManager s;
    public static boolean t;
    public static final i14 u;
    public static final Set v;
    public static final List w;
    public static final Set x;
    public final Application a;
    public String b;
    public boolean c;
    public String d;
    public final Handler g;
    public long h;

    /* renamed from: o  reason: collision with root package name */
    public final Application.ActivityLifecycleCallbacks f419o;
    public final aa p;
    public boolean e = false;
    public boolean f = false;
    public long i = -1;
    public final m83 j = (m83) oh4.b("IAdsManager");
    public boolean k = false;
    public boolean l = true;
    public long m = -1;
    public final Runnable n = new Runnable() { // from class: o.yj7
        @Override // java.lang.Runnable
        public final void run() {
            SplashAdManager.this.q0();
        }
    };

    /* loaded from: classes3.dex */
    public class a implements i14 {
        public final Set a = new HashSet();

        @Override // o.i14
        /* renamed from: a */
        public Set getValue() {
            if (this.a.isEmpty()) {
                this.a.addAll(vu0.m(ExternalDownloadDialogWrapperActivity.class.getName(), RewardSplashAdActivity.class.getName(), ActionSendDispatchActivity.class.getName(), ChooseFormatActivity.class.getName(), ChooseDownloadPathActivity.class.getName(), PhoneBoostActivity.class.getName(), PhoneBoostInsideActivity.class.getName(), PhoneBoostJumpActivity.class.getName(), AppUninstallPopupActivity.class.getName(), LockFromSendActivity.class.getName(), LockFromInsideActivity.class.getName(), VideoWebViewActivity.class.getName(), YoutubeVideoWebViewActivity.class.getName(), LaunchGuideActivity.class.getName()));
            }
            return this.a;
        }
    }

    /* loaded from: classes3.dex */
    public class b extends Handler {
        public b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what == 0) {
                SplashAdManager.this.u0();
            }
        }
    }

    /* loaded from: classes3.dex */
    public class c implements Runnable {
        public final /* synthetic */ long a;

        public c(long j) {
            this.a = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            HashMap hashMap = new HashMap(16);
            hashMap.put("app_start_pos", AppStartRecorder.a());
            hashMap.put("activity_on_create", Long.valueOf(this.a));
            SplashAdActivity.f1(SplashAdManager.this.a, "cold_launch", AdsPos.INTERSTITIAL_LAUNCH.pos(), hashMap);
        }
    }

    /* loaded from: classes3.dex */
    public class d implements Application.ActivityLifecycleCallbacks {
        public final List a = new ArrayList();

        public d() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            SplashAdManager.this.h0();
            if (this.a.size() == 0) {
                SplashScreenWrapper splashScreenWrapper = SplashScreenWrapper.a;
                splashScreenWrapper.i(true, "SplashAdManager: first activity created");
                splashScreenWrapper.h(activity);
            }
            String name = activity.getClass().getName();
            Intent intent = activity.getIntent();
            if (intent != null) {
                SplashAdManager.this.d = intent.getAction();
            }
            ProductionEnv.debugLog("SplashAdManager", "onActivityCreated " + name);
            if (TextUtils.isEmpty(SplashAdManager.this.b)) {
                SplashAdManager.this.b = name;
                SplashAdManager.this.v0();
            }
            this.a.add(0, activity);
            SplashAdManager.this.c = xj7.b(activity.getIntent());
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            ProductionEnv.debugLog("SplashAdManager", "onActivityDestroyed " + activity.getClass().getName());
            this.a.remove(activity);
            if (SplashAdManager.i0(activity.getClass().getSimpleName(), activity.getClass().getName())) {
                SplashAdManager.this.k = false;
            }
            if (this.a.size() == 0) {
                SplashAdManager.this.f = false;
            }
            SplashScreenWrapper.a.d(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            ProductionEnv.debugLog("SplashAdManager", "onActivityPaused " + activity.getClass().getName());
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            String name = activity.getClass().getName();
            ProductionEnv.debugLog("SplashAdManager", "onActivityResumed " + name);
            SplashAdManager.this.b = name;
            this.a.remove(activity);
            this.a.add(0, activity);
            if (!SplashAdManager.i0(activity.getClass().getSimpleName(), activity.getClass().getName())) {
                SplashAdManager.this.k = false;
            }
            if (!SplashAdManager.this.f) {
                SplashScreenWrapper.a.i(false, "onAppForeground no called");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            ProductionEnv.debugLog("SplashAdManager", "onActivitySaveInstanceState " + activity.getClass().getName());
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            WebView a;
            String name = activity.getClass().getName();
            ProductionEnv.debugLog("SplashAdManager", "onActivityStarted " + name);
            SplashAdManager.this.b = name;
            if (!SplashAdManager.this.c) {
                SplashAdManager.this.c = xj7.b(activity.getIntent());
            }
            if (SplashAdManager.m0(name) && (a = y5.a(activity)) != null) {
                if (SplashAdManager.w.contains(name)) {
                    WebViewExtKt.c(a);
                }
                WebViewExtKt.f(a);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            ProductionEnv.debugLog("SplashAdManager", "onActivityStopped " + activity.getClass().getName());
            SplashAdManager.t = false;
            SplashAdManager.this.c = false;
            xj7.c(activity.getIntent());
            SplashAdManager.this.g.removeMessages(0);
        }
    }

    /* loaded from: classes3.dex */
    public class e extends c10 {
        public e() {
        }

        @Override // o.c10, o.aa
        public void onAdError(String str, Throwable th) {
        }

        @Override // o.c10, o.aa
        public void onAdFill(String str, String str2, String str3) {
        }

        @Override // o.c10, o.aa
        public void onAdImpression(String str, String str2, String str3) {
            if (TextUtils.equals(str, AdsPos.INTERSTITIAL_LAUNCH.pos())) {
                SplashAdManager.this.h = System.currentTimeMillis();
            }
            if (tc.d(str) || tc.e(str)) {
                SplashAdManager.this.i = System.currentTimeMillis();
            }
        }
    }

    /* loaded from: classes3.dex */
    public class f implements du2 {
        public f() {
        }

        @Override // o.du2
        public Bundle a(String str, Bundle bundle) {
            return null;
        }

        @Override // o.du2
        public uc b(String str, Bundle bundle) {
            String str2;
            ym7.b c = ym7.c(AdsPos.INTERSTITIAL_LAUNCH.pos());
            if (c != null && tc.h(c, o1.i, wz0.n, GlobalConfig.getAppMoveBackTimestamp())) {
                return uc.c.d;
            }
            if (c == null) {
                str2 = "strategy null";
            } else {
                str2 = "should show false";
            }
            return new uc.b("strategy fail", str2);
        }

        @Override // o.du2
        public uc c(String str, Bundle bundle) {
            return uc.c.d;
        }
    }

    /* loaded from: classes3.dex */
    public class g implements du2 {
        public g() {
        }

        @Override // o.du2
        public Bundle a(String str, Bundle bundle) {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("min_imp_second_between_full_screen_ad", wd.g(AdsPos.HOT_SPLASH.pos()));
            return bundle2;
        }

        @Override // o.du2
        public uc b(String str, Bundle bundle) {
            if (SplashAdManager.this.n0()) {
                return new uc.b("in min background stay interval", String.valueOf(System.currentTimeMillis() - SplashAdManager.this.m));
            }
            if (SplashAdManager.this.o0()) {
                return new uc.b("in min impression interval", String.valueOf(System.currentTimeMillis() - SplashAdManager.this.i));
            }
            return uc.c.d;
        }

        @Override // o.du2
        public uc c(String str, Bundle bundle) {
            if (SplashAdManager.this.o0()) {
                return new uc.b("in min impression interval", String.valueOf(System.currentTimeMillis() - SplashAdManager.this.i));
            }
            return uc.c.d;
        }
    }

    /* loaded from: classes3.dex */
    public static /* synthetic */ class h {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Lifecycle.Event.values().length];
            a = iArr;
            try {
                iArr[Lifecycle.Event.ON_STOP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[Lifecycle.Event.ON_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    static {
        TimeUnit timeUnit = TimeUnit.MINUTES;
        q = timeUnit.toMillis(1L);
        r = timeUnit.toMillis(1L);
        t = true;
        u = new a();
        v = new HashSet(Arrays.asList("com.snaptube.ads.activity.SplashAdActivity", BuildConfig.LIBRARY_PACKAGE_NAME, "com.applovin.adview", com.bytedance.sdk.openadsdk.BuildConfig.LIBRARY_PACKAGE_NAME, "com.mbridge.msdk", "com.huawei.openalliance.ad"));
        w = new ArrayList<String>() { // from class: com.snaptube.premium.ads.SplashAdManager.2
            {
                add("com.mbridge.msdk.reward.player.MBRewardVideoActivity");
                add("com.mbridge.msdk.activity.MBCommonActivity");
                add("com.mbridge.msdk.out.LoadingActivity");
            }
        };
        x = new HashSet(Arrays.asList("phoenix.intent.action.SEARCH_TOOLBAR"));
    }

    public SplashAdManager(Application application) {
        d dVar = new d();
        this.f419o = dVar;
        this.p = new e();
        this.a = application;
        this.g = new b(Looper.getMainLooper());
        w0();
        application.registerActivityLifecycleCallbacks(dVar);
    }

    public static SplashAdManager d0() {
        if (s == null) {
            synchronized (SplashAdManager.class) {
                try {
                    if (s == null) {
                        s = new SplashAdManager(BaseApplication.d());
                    }
                } finally {
                }
            }
        }
        return s;
    }

    public static boolean i0(String str, String str2) {
        if (m0(str2)) {
            return true;
        }
        List<String> adActivityNameList = GlobalConfig.getAdActivityNameList();
        if (adActivityNameList != null && adActivityNameList.size() > 0) {
            return adActivityNameList.contains(str);
        }
        return false;
    }

    public static boolean l0(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (!((Set) u.getValue()).contains(str) && !m0(str)) {
            return false;
        }
        return true;
    }

    public static boolean m0(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        for (String str2 : v) {
            if (str.contains(str2)) {
                return true;
            }
        }
        return false;
    }

    public void A0() {
    }

    public void B0() {
        int i;
        long currentTimeMillis = System.currentTimeMillis();
        SharedPreferences genericSharedPrefs = GlobalConfig.getGenericSharedPrefs();
        int i2 = genericSharedPrefs.getInt(GlobalConfig.KEY_SPLASH_AD_USED_DAYS, -1);
        long j = genericSharedPrefs.getLong(GlobalConfig.KEY_SPLASH_AD_LAST_USE_TIME_MILLIS, -1L);
        if (i2 < 0) {
            i = ((int) GlobalConfig.getFirstLaunchAppDay()) + 1;
        } else if (currentTimeMillis - j > TimeUnit.DAYS.toMillis(1L)) {
            i = i2 + 1;
        } else {
            i = i2;
        }
        if (i2 != i) {
            genericSharedPrefs.edit().putInt(GlobalConfig.KEY_SPLASH_AD_USED_DAYS, i).putLong(GlobalConfig.KEY_SPLASH_AD_LAST_USE_TIME_MILLIS, currentTimeMillis).apply();
        }
    }

    public boolean C0() {
        return TextUtils.equals(this.b, SplashAdActivity.class.getName());
    }

    public void X() {
        this.c = true;
    }

    public Bundle Z() {
        Bundle bundle = new Bundle();
        bundle.putLong("key_last_background_mills", this.m);
        bundle.putLong("key_full_screen_ad_imp_millis", this.i);
        return bundle;
    }

    public final uc b0() {
        if (!this.j.g()) {
            return new uc.b("disable", "isGlobalDisable");
        }
        uc e0 = e0();
        uc.a aVar = uc.c;
        if (!aVar.a(e0)) {
            return e0;
        }
        if (k0()) {
            return new uc.b("in exclude activities", "isCurrentAdActivity");
        }
        if (this.c) {
            return new uc.b("in exclude activities", "isExcludeLaunchAd");
        }
        if (!HotSplashAdManager.e()) {
            return new uc.b("disable", "isConfigDisable");
        }
        AdsPos adsPos = AdsPos.HOT_SPLASH;
        if (!wd.w(adsPos.pos())) {
            return new uc.b("disable", "isAdPosDisable");
        }
        uc b2 = eu2.a.b(adsPos.pos(), Z());
        if (!aVar.a(b2)) {
            return b2;
        }
        if (!((un) fb1.a(PhoenixApplication.y())).K().a(adsPos.pos()) && System.currentTimeMillis() - this.m < TimeUnit.HOURS.toMillis(1L)) {
            return new uc.b("no cache", "moreThanOneHour");
        }
        return uc.c.d;
    }

    public final uc e0() {
        if (!TextUtils.isEmpty(this.b) && !l0(this.b)) {
            if (System.currentTimeMillis() - Config.G0() <= q) {
                return new uc.b("in min notification click interval", String.valueOf(System.currentTimeMillis() - Config.G0()));
            }
            if (System.currentTimeMillis() - Config.J0() <= r) {
                return new uc.b("in min action send interval", String.valueOf(System.currentTimeMillis() - Config.J0()));
            }
            if (x.contains(this.d)) {
                return new uc.b("in exclude actions", this.d);
            }
            if (NewUserProtectionUtils.isInNewUserProtection()) {
                return new uc.b("new user protection", "InNewUserProtection");
            }
            return uc.c.d;
        }
        return new uc.b("in exclude activities", this.b);
    }

    public final uc f0() {
        uc e0 = e0();
        if (!uc.c.a(e0)) {
            return e0;
        }
        return eu2.a.b(AdsPos.INTERSTITIAL_LAUNCH.pos(), null);
    }

    public final Map g0() {
        HashMap hashMap = new HashMap();
        if (this.h > 0) {
            hashMap.put("previous_interstitial_impression_interval", Long.valueOf((System.currentTimeMillis() - this.h) / 1000));
        }
        return hashMap;
    }

    public void h0() {
        if (this.l) {
            this.l = false;
            ((un) fb1.a(this.a)).K().i(this.p);
            j.l().getLifecycle().a(this);
        }
    }

    public boolean j0() {
        return this.e;
    }

    public boolean k0() {
        return this.k;
    }

    public final boolean n0() {
        if (System.currentTimeMillis() - this.m <= TimeUnit.MINUTES.toMillis(1L)) {
            return true;
        }
        return false;
    }

    public final boolean o0() {
        if (this.i <= 0 || System.currentTimeMillis() - this.i > TimeUnit.SECONDS.toMillis(wd.g(AdsPos.HOT_SPLASH.pos()))) {
            return false;
        }
        return true;
    }

    @Override // androidx.lifecycle.g
    public void onStateChanged(j24 j24Var, Lifecycle.Event event) {
        int i = h.a[event.ordinal()];
        if (i != 1) {
            if (i == 2) {
                t0();
                return;
            }
            return;
        }
        r0();
    }

    public final boolean p0() {
        String a2 = AppStartRecorder.a();
        ProductionEnv.d("SplashAdManager", "launchFrom = " + a2);
        return "Push".equalsIgnoreCase(a2);
    }

    public final /* synthetic */ void q0() {
        if (this.j.g() && GlobalConfig.isPreloadInterstitialOnAppBackgroundEnable()) {
            SplashAdActivity.b1();
        }
    }

    public final void r0() {
        ProductionEnv.debugLog("SplashAdManager", "onAppBackground ON_STOP");
        HotSplashAdManager.a.f();
        SnaptubeTrackingManager.m();
        this.e = false;
        this.m = System.currentTimeMillis();
        ym7.b c2 = ym7.c(AdsPos.INTERSTITIAL_LAUNCH.pos());
        this.g.removeCallbacks(this.n);
        this.g.removeMessages(0);
        if (c2 == null) {
            return;
        }
        this.g.postDelayed(this.n, Math.max(c2.i, c2.h - (System.currentTimeMillis() - wz0.n)));
    }

    public final void s0() {
        long elapsedRealtime;
        B0();
        LaunchLogger launchLogger = PhoenixApplication.E;
        launchLogger.L("ad_splash_app_foreground");
        if (z0()) {
            launchLogger.I(true);
            NavigationManager.q1(PhoenixApplication.y(), new Intent(PhoenixApplication.y(), LaunchGuideActivity.class));
            Config.D5();
            AdImpressionSceneTrack.a.c(t, new uc.b("shown welcome protection", ""));
        } else if (Config.x3()) {
            AdImpressionSceneTrack.a.c(t, new uc.b("new user protection", "isFirstLaunch"));
            SplashScreenWrapper.a.i(false, "SplashAdManager:isFirstLaunch");
        } else {
            this.g.removeCallbacks(this.n);
            PhoenixApplication.B().x().n0();
            uc f0 = f0();
            if (uc.c.a(f0)) {
                try {
                    if (t && y0()) {
                        Long[] r2 = launchLogger.r("activity_onCreate");
                        if (r2 != null) {
                            elapsedRealtime = r2[0].longValue();
                        } else {
                            elapsedRealtime = SystemClock.elapsedRealtime();
                        }
                        launchLogger.H(true);
                        launchLogger.K("splash_ad_duration");
                        launchLogger.L("ad_splash_ready_to_show_splash_activity");
                        EventCounterManager.a("cold_splash_ads").b();
                        ThreadPool.a(new c(elapsedRealtime));
                        return;
                    }
                    AdImpressionSceneTrack.a.c(t, new uc.b("disable", "push disable"));
                    SplashScreenWrapper.a.i(false, "SplashAdManager:push disable");
                    return;
                } catch (Exception e2) {
                    AdImpressionSceneTrack.a.c(t, new uc.b("exception", e2.getMessage()));
                    ProductionEnv.throwExceptForDebugging("StartActivityException", e2);
                    RxBus.d().f(1096);
                    SplashScreenWrapper splashScreenWrapper = SplashScreenWrapper.a;
                    splashScreenWrapper.i(false, "SplashAdManager:" + e2.getMessage());
                    t = false;
                    return;
                }
            }
            AdImpressionSceneTrack.a.c(t, f0);
            RxBus.d().f(1096);
            SplashScreenWrapper splashScreenWrapper2 = SplashScreenWrapper.a;
            splashScreenWrapper2.i(false, "SplashAdManager:" + f0.a());
            t = false;
        }
    }

    public final void t0() {
        ProductionEnv.debugLog("SplashAdManager", "onAppForeground ON_START");
        this.e = true;
        HotSplashAdManager.a.h();
        this.f = true;
        n03.e();
        if (t) {
            s0();
            ClipMonitorService.i(PhoenixApplication.y());
        } else if (Build.VERSION.SDK_INT < 31) {
            this.g.removeMessages(0);
            this.g.sendEmptyMessage(0);
        } else {
            u0();
        }
    }

    public final void u0() {
        uc b0 = b0();
        if (uc.c.a(b0)) {
            EventCounterManager.a("hot_splash_ads").b();
            SplashAdActivity.g1(this.a, true, "hot_launch", AdsPos.HOT_SPLASH.pos(), g0());
            return;
        }
        AdImpressionSceneTrack.a.a(AdsPos.HOT_SPLASH.pos(), b0);
        SplashScreenWrapper splashScreenWrapper = SplashScreenWrapper.a;
        splashScreenWrapper.i(false, "SplashAdManager:" + b0.a());
    }

    public void v0() {
        if (t && x0() && !Config.x3() && !z0()) {
            eu2 eu2Var = eu2.a;
            AdsPos adsPos = AdsPos.INTERSTITIAL_LAUNCH;
            if (eu2Var.e(adsPos.pos(), null) && ym7.c(adsPos.pos()) != null) {
                ((com.snaptube.premium.app.a) fb1.a(PhoenixApplication.y())).F0().c(vb.e(adsPos.pos()).a("ad_request_scene", "application_launch"));
            }
        }
    }

    public final void w0() {
        eu2 eu2Var = eu2.a;
        eu2Var.k(AdsPos.INTERSTITIAL_LAUNCH.pos(), new f());
        eu2Var.k(AdsPos.HOT_SPLASH.pos(), new g());
    }

    public final boolean x0() {
        return uc.c.a(e0());
    }

    public final boolean y0() {
        if (p0()) {
            boolean j = ke.a(PhoenixApplication.y()).j();
            ProductionEnv.d("SplashAdManager", "splashAdEnable = " + j);
            return j;
        }
        return true;
    }

    public final boolean z0() {
        if (t && !Config.L2() && TextUtils.equals(this.b, ExploreActivity.class.getName()) && AppStartRecorder.g()) {
            return true;
        }
        return false;
    }
}
