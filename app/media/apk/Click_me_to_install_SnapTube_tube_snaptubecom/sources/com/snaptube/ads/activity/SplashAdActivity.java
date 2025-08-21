package com.snaptube.ads.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import androidx.core.view.WindowInsetsCompat;
import com.snaptube.ad.tracker.activity.AdActivityTracker;
import com.snaptube.ad.tracker.activity.a;
import com.snaptube.ads.R$id;
import com.snaptube.ads.R$layout;
import com.snaptube.ads.R$style;
import com.snaptube.ads.SplashScreenWrapper;
import com.snaptube.ads.activity.SplashAdActivity;
import com.snaptube.ads.base.AdsPos;
import com.snaptube.ads.view.SplashAdView;
import com.snaptube.ads_log_v2.AdForm;
import com.snaptube.ads_log_v2.AdLogV2Action;
import com.snaptube.ads_log_v2.AdLogV2Event;
import com.snaptube.base.BaseActivity;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.premium.viewmodel.UiDarkConfig;
import com.snaptube.ui.library.R$color;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.utils.RxBus;
import com.wandoujia.base.utils.ThreadPool;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import net.pubnative.mediation.adapter.model.SnaptubeNativeAdModel;
import net.pubnative.mediation.request.model.AdLogDataFromAdModel;
import net.pubnative.mediation.request.model.PubnativeAdModel;
import o.bl3;
import o.cj8;
import o.dc3;
import o.fb1;
import o.io7;
import o.kg3;
import o.m83;
import o.o1;
import o.o7;
import o.oh4;
import o.p1;
import o.p7;
import o.qr7;
import o.tb;
import o.th7;
import o.u9;
import o.vf3;
import o.w3;
import o.wj7;
import o.wz0;
import o.ym7;
import o.zj7;
/* loaded from: classes3.dex */
public class SplashAdActivity extends BaseActivity implements bl3 {

    /* renamed from: o  reason: collision with root package name */
    public static final List f366o = Arrays.asList(AdForm.INTERSTITIAL, AdForm.REWARDED);
    public static String p = null;
    public static wj7 q;
    public wz0 b;
    @Inject
    vf3 c;
    @Inject
    o7 d;
    @Inject
    tb e;
    public qr7 f;
    public boolean g;
    public String h;
    public ym7.b i;
    public String j;
    public boolean k = false;
    public View l;
    public PubnativeAdModel m;
    public SplashImpressionSceneTracker n;

    /* loaded from: classes3.dex */
    public class a implements a.b {
        public a() {
        }

        @Override // com.snaptube.ad.tracker.activity.a.b
        public void onLifecycleLeave(Map map) {
            if (SplashAdActivity.this.l instanceof SplashAdView) {
                ((SplashAdView) SplashAdActivity.this.l).o2(map);
            }
        }

        @Override // com.snaptube.ad.tracker.activity.a.b
        public void onLifecycleNoTrack(Map map) {
        }

        @Override // com.snaptube.ad.tracker.activity.a.b
        public void onLifecycleStart() {
            if (SplashAdActivity.this.l instanceof SplashAdView) {
                ((SplashAdView) SplashAdActivity.this.l).p2();
            }
        }

        @Override // com.snaptube.ad.tracker.activity.a.b
        public void onLifecycleTrack(Map map) {
            if (SplashAdActivity.this.l instanceof SplashAdView) {
                ((SplashAdView) SplashAdActivity.this.l).q2(map);
            }
        }
    }

    /* loaded from: classes3.dex */
    public class b implements o1.b {
        public b() {
        }

        @Override // o.o1.b
        public void a() {
        }

        @Override // o.kk7
        public void b(boolean z) {
            wj7 wj7Var;
            PubnativeAdModel pubnativeAdModel;
            boolean z2 = false;
            SplashScreenWrapper.a.i(false, "SplashAdActivity:onAdClosed");
            ProductionEnv.debugLog("SplashAdActivity", "onAdClosed..." + z);
            RxBus.d().f(1096);
            ((dc3) oh4.b("ILoggerManager")).h();
            SplashAdActivity.this.c.c();
            SplashAdActivity splashAdActivity = SplashAdActivity.this;
            u9 a = splashAdActivity.d.a(splashAdActivity.j);
            if (a != null && (pubnativeAdModel = a.c) != null && pubnativeAdModel.getAdForm() == AdForm.REWARDED) {
                z2 = true;
            }
            SplashAdActivity.this.d1(zj7.a(z, z2));
            if (!z && (wj7Var = SplashAdActivity.q) != null) {
                wj7Var.a();
            }
        }

        @Override // o.kk7
        public void c() {
            ProductionEnv.debugLog("SplashAdActivity", "onAdReward...");
            if (SplashAdActivity.this.T0()) {
                SplashAdActivity.this.d1(3);
            }
        }

        @Override // o.o1.b
        public void i() {
            ProductionEnv.debugLog("SplashAdActivity", "onAdClick...");
            SplashAdActivity splashAdActivity = SplashAdActivity.this;
            u9 a = splashAdActivity.d.a(splashAdActivity.j);
            if (SplashAdActivity.this.T0() && (SplashAdActivity.this.g || a == null || !a.d().isValid() || SplashAdActivity.this.i == null)) {
                SplashAdActivity.this.d1(4);
            }
            wj7 wj7Var = SplashAdActivity.q;
            if (wj7Var != null) {
                wj7Var.a();
            }
        }

        @Override // o.o1.b
        public void j() {
            wj7 wj7Var = SplashAdActivity.q;
            if (wj7Var != null) {
                wj7Var.j();
            }
        }

        @Override // o.o1.b
        public /* synthetic */ void k() {
            p1.a(this);
        }
    }

    /* loaded from: classes3.dex */
    public interface c {
        void E(SplashAdActivity splashAdActivity);
    }

    public static String N0() {
        String str;
        if (TextUtils.isEmpty(p)) {
            ym7.b c2 = ym7.c(AdsPos.INTERSTITIAL_LAUNCH.pos());
            if (c2 != null) {
                str = c2.b;
            } else {
                str = null;
            }
            p = str;
        }
        return p;
    }

    private void Q0() {
        int i;
        UiDarkConfig c2 = UiDarkConfig.c();
        if (((Boolean) c2.g().invoke()).booleanValue()) {
            i = R$color.bg_dark;
        } else {
            i = R$color.bg_light;
        }
        io7.o(getWindow(), WindowInsetsCompat.Type.b());
        io7.h(this, ((Boolean) c2.g().invoke()).booleanValue(), !((Boolean) c2.f().invoke()).booleanValue(), 0, getResources().getColor(i), false, true);
    }

    public static /* synthetic */ void Z0(u9 u9Var) {
        SnaptubeNativeAdModel snaptubeNativeAdModel = (SnaptubeNativeAdModel) u9Var.c;
        long waitTimeStart = snaptubeNativeAdModel.getWaitTimeStart();
        AdLogV2Event.a R = AdLogV2Event.a.b(AdLogV2Action.AD_SKIP_LOADING).R(new AdLogDataFromAdModel(snaptubeNativeAdModel));
        HashMap hashMap = new HashMap();
        hashMap.put("wait_time", Long.valueOf(System.currentTimeMillis() - waitTimeStart));
        R.x(hashMap);
        com.snaptube.ads_log_v2.b.g().j(R.a());
    }

    public static void b1() {
        c1(N0());
    }

    public static void c1(String str) {
        m83 m83Var = (m83) oh4.b("IAdsManager");
        if (!m83Var.g()) {
            return;
        }
        m83Var.j(str);
    }

    public static boolean f1(Context context, String str, String str2, Map map) {
        return g1(context, false, str, str2, map);
    }

    public static boolean g1(Context context, boolean z, String str, String str2, Map map) {
        return h1(context, z, str, str2, true, map);
    }

    public static boolean h1(Context context, boolean z, String str, String str2, boolean z2, Map map) {
        return ((kg3) oh4.b("ISplashAdsManager")).d(context, z, str, str2, z2, map);
    }

    private void i1(String str) {
        if (!W0()) {
            return;
        }
        ((dc3) oh4.b("ILoggerManager")).i(str);
    }

    public static boolean j1(Context context, String str, String str2, Map map) {
        PubnativeAdModel pubnativeAdModel;
        m83 m83Var = (m83) oh4.b("IAdsManager");
        if (context == null || !m83Var.g() || !m83Var.b().a(str2)) {
            return false;
        }
        try {
            u9 a2 = p7.a(context).a(str2);
            if (a2 != null) {
                pubnativeAdModel = a2.c;
            } else {
                pubnativeAdModel = null;
            }
            if (pubnativeAdModel != null && f366o.contains(pubnativeAdModel.getAdForm())) {
                pubnativeAdModel.putExtras("trigger_tag", str);
                if (map != null) {
                    for (Map.Entry entry : map.entrySet()) {
                        pubnativeAdModel.putExtras((String) entry.getKey(), entry.getValue());
                    }
                }
                return true;
            }
        } catch (Exception unused) {
        }
        return g1(context, true, str, str2, map);
    }

    public static boolean l1(Context context, boolean z, String str, String str2) {
        return ((kg3) oh4.b("ISplashAdsManager")).c(context, z, str, str2, false);
    }

    public final PubnativeAdModel H0() {
        View view = this.l;
        if (view instanceof SplashAdView) {
            return ((SplashAdView) view).getAdData();
        }
        return null;
    }

    public final long L0(Intent intent) {
        if (intent != null && intent.getExtras() != null) {
            Object obj = intent.getExtras().get("extras");
            if (obj instanceof HashMap) {
                try {
                    return SystemClock.elapsedRealtime() - ((Long) ((HashMap) obj).get("activity_on_create")).longValue();
                } catch (Exception e) {
                    ProductionEnv.debugLog("SplashAdActivity", "ignore = " + e);
                }
            }
        }
        return 0L;
    }

    @Override // o.bl3
    /* renamed from: O0 */
    public SplashImpressionSceneTracker g() {
        return this.n;
    }

    public o1.b P0() {
        return new b();
    }

    public final boolean T0() {
        View view = this.l;
        if (view != null && (view instanceof SplashAdView) && ((SplashAdView) view).a2()) {
            return true;
        }
        return false;
    }

    public final boolean W0() {
        return TextUtils.equals(this.h, "cold_launch");
    }

    public final /* synthetic */ void X0(RxBus.d dVar) {
        Object obj;
        int i = dVar.a;
        if (i != 1052) {
            if (i != 1214) {
                if (i != 1211) {
                    if (i == 1212 && T0()) {
                        d1(1);
                    }
                } else if (T0()) {
                    d1(4);
                }
            } else if (T0() && ((obj = dVar.d) == null || !Boolean.parseBoolean(obj.toString()))) {
                d1(1);
            } else {
                this.k = true;
            }
        } else if (T0()) {
            d1(7);
        }
    }

    public final void a1() {
        int i = Build.VERSION.SDK_INT;
        if (i == 26 || i == 27) {
            try {
                Class<?> cls = Class.forName("android.os.SystemProperties");
                Class<?> cls2 = Integer.TYPE;
                if (1 == ((Integer) cls.getMethod("getInt", String.class, cls2).invoke(null, "ro.miui.notch", 0)).intValue()) {
                    Window.class.getMethod("addExtraFlags", cls2).invoke(getWindow(), 1792);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public final void d1(int i) {
        if (!isFinishing() && !isDestroyed()) {
            m1();
            try {
                finish();
                if (!T0()) {
                    RxBus.d().i(new RxBus.d(zj7.b(i), i, this.j, H0()));
                }
            } catch (Exception e) {
                ProductionEnv.logException("SplashAdActivity", e);
            }
            i1("ad_splash_activity_finish");
            i1("ad_splash_activity_finish_after_click");
            i1("ad_splash_activity_finish_after_close");
        }
    }

    @Override // com.snaptube.base.BaseActivity
    public boolean enableTransparentStatusBar() {
        return false;
    }

    public final void m1() {
        final u9 a2 = this.d.a(this.j);
        if (a2 != null && (a2.c instanceof SnaptubeNativeAdModel)) {
            ThreadPool.a(new Runnable() { // from class: o.uj7
                @Override // java.lang.Runnable
                public final void run() {
                    SplashAdActivity.Z0(u9.this);
                }
            });
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        PubnativeAdModel pubnativeAdModel;
        ym7.b bVar = this.i;
        if (bVar != null && bVar.y) {
            View view = this.l;
            if (view instanceof SplashAdView) {
                SplashAdView splashAdView = (SplashAdView) view;
                if (!splashAdView.e2()) {
                    u9 a2 = this.d.a(this.j);
                    if (a2 != null && (pubnativeAdModel = a2.c) != null) {
                        pubnativeAdModel.putExtras("back_pressed", Boolean.TRUE);
                        a2.c.putExtras("trigger_tag", "system_back");
                    }
                    splashAdView.L2(null);
                }
            }
        }
    }

    @Override // com.snaptube.base.BaseActivity, com.dywx.dyframework.base.DyAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        boolean z;
        PubnativeAdModel pubnativeAdModel;
        overridePendingTransition(0, 0);
        if (getWindow() != null) {
            getWindow().getDecorView().setSystemUiVisibility(4);
        }
        AdActivityTracker.g(this, new a());
        Intent intent = getIntent();
        this.g = TextUtils.equals(intent.getStringExtra("entrance"), "hot_launch");
        String stringExtra = intent.getStringExtra(IntentUtil.POS);
        this.j = stringExtra;
        this.n = new SplashImpressionSceneTracker(stringExtra);
        boolean booleanExtra = intent.getBooleanExtra("show_cover_bg", true);
        if (this.g || !booleanExtra) {
            cj8.a(this);
            setTheme(R$style.P4_Theme_AdSplashTransparent);
        }
        super.onCreate(bundle);
        this.h = intent.getStringExtra("entrance");
        i1("ad_splash_activity_on_create");
        if (AdsPos.INTERSTITIAL_LAUNCH.pos().equals(this.j) || AdsPos.HOT_SPLASH.pos().equals(this.j)) {
            SplashScreenWrapper.a.h(this);
        }
        setContentView(R$layout.activity_splash_ad);
        View findViewById = findViewById(R$id.ad_splash_cover);
        io7.u(findViewById.findViewById(R$id.splash_layout), th7.d(this), true, false, false);
        Q0();
        a1();
        ((c) fb1.a(getApplicationContext())).E(this);
        boolean booleanExtra2 = intent.getBooleanExtra("force_show", false);
        u9 a2 = this.d.a(this.j);
        if (this.g && a2 != null && (pubnativeAdModel = a2.c) != null && pubnativeAdModel.getAdForm() == AdForm.NATIVE) {
            z = true;
        } else {
            z = false;
        }
        if (!booleanExtra || z) {
            findViewById.setVisibility(4);
        }
        if (intent.getBooleanExtra("use_cache", false) && a2 != null) {
            this.m = a2.c;
        }
        this.i = ym7.c(this.j);
        this.f = RxBus.d().c(1212, 1211, 1214, 1052).r0(new w3() { // from class: o.vj7
            @Override // o.w3
            public final void call(Object obj) {
                SplashAdActivity.this.X0((RxBus.d) obj);
            }
        });
        wz0 wz0Var = new wz0(this, L0(intent));
        this.b = wz0Var;
        wz0Var.c(booleanExtra2);
        this.n.b(this.m);
        boolean k = this.b.k(this.j, this.m, P0());
        View findViewById2 = findViewById(R$id.container);
        this.l = findViewById2;
        if (findViewById2 instanceof SplashAdView) {
            ((SplashAdView) findViewById2).setWaterFallLoadTimeout(intent.getLongExtra("waterfall_load_time_out", -1L));
            if (z) {
                ((SplashAdView) this.l).setMinSplashDuration(1L);
            }
        }
        if (k) {
            this.c.a();
        } else {
            RxBus.d().f(1096);
            d1(1);
        }
        i1("ad_splash_activity_on_create_end");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        SplashScreenWrapper.a.i(false, "SplashAdActivity:onDestroy");
        this.n.a();
        this.c.c();
        qr7 qr7Var = this.f;
        if (qr7Var != null) {
            qr7Var.unsubscribe();
        }
        if (!TextUtils.isEmpty(this.j)) {
            this.d.c(this.j);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        try {
            super.onResume();
        } catch (Exception e) {
            ProductionEnv.logException("SplashAdActivity", e);
        }
        getWindow().getDecorView().setSystemUiVisibility(5380);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        if (this.k) {
            if (T0()) {
                d1(4);
                return;
            }
            wz0 wz0Var = this.b;
            if (wz0Var != null) {
                this.k = false;
                wz0Var.j();
            }
        }
    }
}
