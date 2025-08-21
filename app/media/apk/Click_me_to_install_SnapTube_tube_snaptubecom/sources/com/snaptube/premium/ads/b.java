package com.snaptube.premium.ads;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.ad.tracker.TrackManager;
import com.snaptube.adLog.AdLogDiskCache;
import com.snaptube.ads.base.AdsPos;
import com.snaptube.ads.base.network.DoHEnabledAdNetworkConfig;
import com.snaptube.ads.feedback.AdFeedbackDataManager;
import com.snaptube.ads.guardian.policy.AdGuardPolicy$WhiteListPolicy;
import com.snaptube.ads.selfbuild.ApkBroadCastReceiver;
import com.snaptube.ads_log_v2.AdLogAttributionCache;
import com.snaptube.ads_log_v2.AdLogV2Action;
import com.snaptube.ads_log_v2.AdLogV2Event;
import com.snaptube.plugin.extension.DownloadEventLocalRecorder;
import com.snaptube.premium.R;
import com.snaptube.premium.ads.splash.AdClickEventReceiver;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.utils.RxBus;
import com.wandoujia.base.utils.ThreadPool;
import dagger.Lazy;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import javax.inject.Named;
import net.pubnative.mediation.broadcast.MediationEventBus;
import net.pubnative.mediation.config.model.RequestTimeModel;
import net.pubnative.mediation.request.model.AdLogDataFromAdModel;
import net.pubnative.mediation.request.model.PubnativeAdModel;
import o.cj0;
import o.di6;
import o.ee5;
import o.f8;
import o.fb1;
import o.g6;
import o.gk6;
import o.h27;
import o.hb;
import o.ig0;
import o.kg0;
import o.n83;
import o.o18;
import o.pa;
import o.q54;
import o.qr7;
import o.un;
import o.ve7;
import o.w3;
/* loaded from: classes3.dex */
public class b implements n83, cj0.d {
    public static String g;
    public static final AdLogAttributionCache.c h = new a();
    public final Context a;
    public final SharedPreferences b;
    @Inject
    @Named(MBridgeConstans.DYNAMIC_VIEW_WX_APP)
    Lazy<ee5> c;
    public qr7 d;
    public final HashMap e;
    public final BroadcastReceiver f = new c();

    /* loaded from: classes3.dex */
    public class a implements AdLogAttributionCache.c {
        @Override // com.snaptube.ads_log_v2.AdLogAttributionCache.c
        public void onAppInstalled(String str, boolean z) {
            AdLogV2Event l = AdLogAttributionCache.j().l(str);
            if (l != null) {
                h27.d(l.getOriginalAdString());
            }
        }
    }

    /* renamed from: com.snaptube.premium.ads.b$b  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public class RunnableC0401b implements Runnable {
        public final /* synthetic */ PubnativeAdModel a;
        public final /* synthetic */ long b;

        public RunnableC0401b(PubnativeAdModel pubnativeAdModel, long j) {
            this.a = pubnativeAdModel;
            this.b = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.snaptube.ads_log_v2.b.g().j(AdLogV2Event.a.b(AdLogV2Action.AD_CLOSE).R(new AdLogDataFromAdModel(this.a)).v(this.b).a());
        }
    }

    /* loaded from: classes3.dex */
    public class c extends BroadcastReceiver {

        /* loaded from: classes3.dex */
        public class a implements kg0 {
            public final /* synthetic */ Uri a;

            public a(Uri uri) {
                this.a = uri;
            }

            @Override // o.kg0
            public void onFailure(ig0 ig0Var, IOException iOException) {
                ProductionEnv.d("AdsManager", "report failed. " + this.a);
            }

            @Override // o.kg0
            public void onResponse(ig0 ig0Var, gk6 gk6Var) {
                ProductionEnv.d("AdsManager", "report success. " + gk6Var.f() + ", uri: " + this.a);
            }
        }

        public c() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            String stringExtra = intent.getStringExtra("com.snaptube.premium.ad.analytics.extra.URL");
            if (!TextUtils.isEmpty(stringExtra) && TextUtils.equals("com.snaptube.premium.ad.analytics.REPORT", action)) {
                Uri parse = Uri.parse(stringExtra);
                String queryParameter = parse.getQueryParameter(MediationEventBus.PARAM_PROVIDER);
                String queryParameter2 = parse.getQueryParameter("action");
                AdGuardPolicy$WhiteListPolicy.a(context, parse.getQueryParameter("store_id"), queryParameter);
                if (!b.this.f0(queryParameter, queryParameter2)) {
                    return;
                }
                FirebasePerfOkHttpClient.enqueue(((ee5) b.this.c.get()).a(new di6.a().s(stringExtra).d().b()), new a(parse));
            }
        }
    }

    /* loaded from: classes3.dex */
    public static class d {
        public int a;
        public int b;
        public List c;
        public List d;
        public int e;
        public boolean f;
        public int g;
        public int h;
        public List i;
        public int j;
        public int k;

        public d(int i, int i2, String str, int i3, boolean z, int i4, String str2, int i5, String str3, int i6, int i7) {
            this.a = i;
            this.b = i2;
            this.e = i3;
            this.f = z;
            this.g = i4;
            this.c = b(str);
            this.d = a(str2);
            this.h = i5;
            this.i = b(str3);
            this.j = i6;
            this.k = i7;
        }

        public static List b(String str) {
            ArrayList arrayList = new ArrayList();
            if (!TextUtils.isEmpty(str)) {
                for (String str2 : str.split(RequestTimeModel.DELIMITER)) {
                    try {
                        arrayList.add(Integer.valueOf(Integer.parseInt(str2.trim())));
                    } catch (NumberFormatException unused) {
                    }
                }
            }
            return arrayList;
        }

        public final List a(String str) {
            ArrayList arrayList = new ArrayList();
            if (!TextUtils.isEmpty(str)) {
                try {
                    for (String str2 : str.split(RequestTimeModel.DELIMITER)) {
                        arrayList.add(Integer.valueOf(Integer.parseInt(str2.trim())));
                    }
                } catch (NumberFormatException unused) {
                }
            }
            return arrayList;
        }
    }

    public b(Context context) {
        this.a = context;
        ((com.snaptube.premium.app.a) fb1.a(context)).i0(this);
        this.b = context.getSharedPreferences(PubnativeAdModel.PREF_NAME, 0);
        this.e = new HashMap(8);
    }

    public static String a0() {
        return g;
    }

    public static /* synthetic */ void i0(Map.Entry entry) {
        ((un) fb1.a(PhoenixApplication.y())).i().b((String) entry.getKey());
    }

    public static /* synthetic */ void l0(Throwable th) {
        ProductionEnv.throwExceptForDebugging(new IllegalStateException(th));
    }

    public static void p0(String str) {
        g = str;
    }

    @Override // o.n83
    public Set A() {
        return this.b.getStringSet("/block_config/user_tags", Collections.emptySet());
    }

    @Override // o.n83
    public Set B() {
        return this.b.getStringSet("/vungle/block_normal_replacements", Collections.emptySet());
    }

    @Override // o.n83
    public Set C() {
        return this.b.getStringSet("/mintegral/meta_white_list", Collections.emptySet());
    }

    @Override // o.n83
    public int D() {
        return this.b.getInt("/tracker/ad_track_video_visibility_polling_interval", 200);
    }

    @Override // o.n83
    public Set E() {
        return this.b.getStringSet("/mintegral/meta_black_list", Collections.emptySet());
    }

    @Override // o.n83
    public int F(String str) {
        SharedPreferences sharedPreferences = this.b;
        return sharedPreferences.getInt("/impression_quota/" + str, 1);
    }

    @Override // o.n83
    public String G(String str) {
        SharedPreferences sharedPreferences = this.b;
        return sharedPreferences.getString("/" + str + "/ad_unit", str);
    }

    @Override // o.n83
    public double H() {
        try {
            return Double.parseDouble(this.b.getString("/start_download_interstitial/preload_block_percentage", MBridgeConstans.ENDCARD_URL_TYPE_PL));
        } catch (NumberFormatException unused) {
            return 0.0d;
        }
    }

    @Override // o.n83
    public int I(String str) {
        SharedPreferences sharedPreferences = this.b;
        return sharedPreferences.getInt("/max_stale/" + str, 3600000);
    }

    @Override // o.n83
    public boolean J() {
        return this.b.getBoolean("/vungle/catch_checkpoint0_url", false);
    }

    @Override // o.n83
    public Set K() {
        return this.b.getStringSet("/ad_client_bidding_strategy", Collections.emptySet());
    }

    @Override // o.n83
    public boolean L(String str) {
        SharedPreferences sharedPreferences = this.b;
        return sharedPreferences.getBoolean("/" + str + "/should_show_loading_on_web_click", true);
    }

    @Override // o.n83
    public boolean M() {
        return this.b.getBoolean("/impression_frequency_control_strategy/is_remove_cache", true);
    }

    @Override // o.n83
    public long N() {
        return this.b.getInt("/banner/auto_refresh_interval", 60) * TimeUnit.SECONDS.toMillis(1L);
    }

    @Override // o.n83
    public int O(String str) {
        SharedPreferences sharedPreferences = this.b;
        return sharedPreferences.getInt("/impression_timeout_quota/" + str, Y());
    }

    @Override // o.n83
    public int P() {
        return this.b.getInt("/tracker/ad_track_visibility_polling_interval", 100);
    }

    @Override // o.n83
    public boolean Q() {
        return this.b.getBoolean("/tracker/ad_track_enable_impression_realtime", true);
    }

    @Override // o.n83
    public Set R() {
        return this.b.getStringSet("/vungle/normal_replacements", Collections.emptySet());
    }

    public Boolean X(String str, boolean z) {
        return Boolean.valueOf(this.b.getBoolean(str, z));
    }

    public final int Y() {
        return this.b.getInt("/impression_timeout_quota/default", 1);
    }

    public d Z(String str) {
        d dVar = (d) this.e.get(str);
        if (dVar == null) {
            SharedPreferences sharedPreferences = this.b;
            int i = sharedPreferences.getInt("/" + str + "/start_pos", 0);
            SharedPreferences sharedPreferences2 = this.b;
            int i2 = sharedPreferences2.getInt("/" + str + "/step", 0);
            SharedPreferences sharedPreferences3 = this.b;
            String string = sharedPreferences3.getString("/" + str + "/steps", null);
            SharedPreferences sharedPreferences4 = this.b;
            int i3 = sharedPreferences4.getInt("/" + str + "/placements_num", 0);
            SharedPreferences sharedPreferences5 = this.b;
            boolean z = sharedPreferences5.getBoolean("/" + str + "/twice_confirm", false);
            SharedPreferences sharedPreferences6 = this.b;
            int i4 = sharedPreferences6.getInt("/" + str + "/sub_items_num", 0);
            SharedPreferences sharedPreferences7 = this.b;
            String string2 = sharedPreferences7.getString("/" + str + "/stagger_small_layouts", null);
            SharedPreferences sharedPreferences8 = this.b;
            int i5 = sharedPreferences8.getInt("/" + str + "/flavor", 0);
            SharedPreferences sharedPreferences9 = this.b;
            String string3 = sharedPreferences9.getString("/" + str + "/flavors", null);
            SharedPreferences sharedPreferences10 = this.b;
            int i6 = sharedPreferences10.getInt("/" + str + "/impression_gap", 5);
            SharedPreferences sharedPreferences11 = this.b;
            return new d(i, i2, string, i3, z, i4, string2, i5, string3, i6, sharedPreferences11.getInt("/" + str + "/display_interval", 4));
        }
        return dVar;
    }

    @Override // o.n83
    public boolean a() {
        return this.b.getBoolean("/infomobi1/enable", false);
    }

    @Override // o.n83
    public Set b() {
        return this.b.getStringSet("/vungle/vm_urls", Collections.emptySet());
    }

    public int b0(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        int intValue = ((Integer) d0(str, "small_screen_pixels", Integer.class)).intValue();
        DisplayMetrics displayMetrics = this.a.getResources().getDisplayMetrics();
        if (displayMetrics != null && intValue > 0 && Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels) <= intValue) {
            return ((Integer) d0(str, "small_screen_flavor", Integer.class)).intValue();
        }
        return ((Integer) d0(str, "flavor", Integer.class)).intValue();
    }

    @Override // o.n83
    public String c(String str, String str2) {
        SharedPreferences sharedPreferences = this.b;
        return sharedPreferences.getString("/" + str + "/ad_frequency_control_rules/" + str2, "");
    }

    public int c0(String str, int i) {
        return this.b.getInt(str, i);
    }

    @Override // o.n83
    public long d() {
        return this.b.getInt("/new_water_fall/banner_show_delay", 8) * TimeUnit.SECONDS.toMillis(1L);
    }

    public Object d0(String str, String str2, Class cls) {
        if (cls != Integer.class && cls != Integer.TYPE) {
            if (cls != Boolean.class && cls != Boolean.TYPE) {
                if (cls == String.class) {
                    SharedPreferences sharedPreferences = this.b;
                    return sharedPreferences.getString("/" + str + "/" + str2, "");
                }
                return null;
            }
            SharedPreferences sharedPreferences2 = this.b;
            return Boolean.valueOf(sharedPreferences2.getBoolean("/" + str + "/" + str2, false));
        }
        SharedPreferences sharedPreferences3 = this.b;
        return Integer.valueOf(sharedPreferences3.getInt("/" + str + "/" + str2, 0));
    }

    @Override // o.n83
    public long e(String str) {
        return DownloadEventLocalRecorder.a.g(str);
    }

    public final void e0() {
        this.e.put(AdsPos.NATIVE_YOUTUBE_FEEDSTREAM.pos(), new d(3, 4, null, 3, false, 0, null, 0, "26,26,26", 5, 4));
        this.e.put(AdsPos.NATIVE_YOUTUBE_DETAILS_BANNER.pos(), new d(3, 3, null, 3, false, 0, null, 0, "18,18,18", 5, 3));
        this.e.put(AdsPos.NATIVE_MYFILE_ALL_PLAY_LIST.pos(), new d(2, 8, null, 3, false, 0, null, 0, "25,25,25", 5, 8));
        this.e.put(AdsPos.SEARCH_VIDEO_RESULT.pos(), new d(2, 10, null, 3, false, 0, null, 0, null, 5, 10));
    }

    @Override // o.n83
    public boolean f() {
        return this.b.getBoolean("/ad_error_stack_log/enable", false);
    }

    public final boolean f0(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return false;
        }
        if (Config.x1() >= this.b.getInt("/ad_analytics_report/rate", 100)) {
            return false;
        }
        String string = this.b.getString("/ad_analytics_report/enabled", null);
        if (TextUtils.isEmpty(string)) {
            return false;
        }
        List asList = Arrays.asList(string.split(RequestTimeModel.DELIMITER));
        if (!asList.contains(str + "_" + str2)) {
            return false;
        }
        return true;
    }

    @Override // o.n83
    public Set g() {
        return this.b.getStringSet("/ad_cache_strategy", Collections.emptySet());
    }

    public boolean g0() {
        return this.b.getBoolean("/locker_music_player/enable", false);
    }

    @Override // o.n83
    public String h() {
        return this.b.getString("/tracker/ad_track_impression_mapping_field", null);
    }

    public boolean h0() {
        return this.b.getBoolean("/app_upload/enable", false);
    }

    @Override // o.n83
    public boolean i() {
        return this.b.getBoolean("/hot_splash/background_delayed_preload_enable", false);
    }

    @Override // o.n83
    public boolean j() {
        return this.b.getBoolean("/splash_ad_from_push/enable", true);
    }

    public final /* synthetic */ void j0() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.snaptube.premium.ad.analytics.REPORT");
        q54.b(this.a).c(this.f, intentFilter);
        q54.b(this.a).c(new AdClickEventReceiver(), new IntentFilter(MediationEventBus.EVENT_INTERNAL_AD_CLICK));
        IntentFilter intentFilter2 = new IntentFilter();
        intentFilter2.addAction("log.apk.downloaded");
        intentFilter2.addAction("log.apk.installed");
        intentFilter2.addAction("log.apk.start.download");
        ApkBroadCastReceiver apkBroadCastReceiver = new ApkBroadCastReceiver();
        apkBroadCastReceiver.a(new com.snaptube.ads.selfbuild.c());
        apkBroadCastReceiver.a(com.snaptube.ads.selfbuild.b.c());
        q54.b(this.a).c(apkBroadCastReceiver, intentFilter2);
    }

    @Override // o.n83
    public long k(String str) {
        SharedPreferences sharedPreferences = this.b;
        return sharedPreferences.getLong("/cumulative_show_timestamp_quota/" + str, 0L);
    }

    public final /* synthetic */ void k0(RxBus.d dVar) {
        Activity f;
        if (dVar.a == 1052 && (f = g6.f()) != null && !f.isFinishing()) {
            PubnativeAdModel pubnativeAdModel = (PubnativeAdModel) dVar.e;
            if (pubnativeAdModel != null) {
                m0(pubnativeAdModel);
            }
            ve7.b(f, R.string.ad_fb_thx_feedback, -1).f();
        }
    }

    @Override // o.n83
    public boolean l() {
        return this.b.getBoolean("/vungle/catch_all_normal_replacement", false);
    }

    @Override // o.n83
    public boolean m() {
        return this.b.getBoolean("/impression_frequency_control_strategy/is_cancel_request", true);
    }

    public final void m0(PubnativeAdModel pubnativeAdModel) {
        ThreadPool.a(new RunnableC0401b(pubnativeAdModel, SystemClock.elapsedRealtime()));
    }

    @Override // o.n83
    public long n() {
        return DownloadEventLocalRecorder.a.f();
    }

    public void n0() {
        for (final Map.Entry entry : Config.n1().entrySet()) {
            PhoenixApplication.L().postDelayed(new Runnable() { // from class: o.fe
                @Override // java.lang.Runnable
                public final void run() {
                    com.snaptube.premium.ads.b.i0(entry);
                }
            }, ((Integer) entry.getValue()).intValue());
        }
    }

    @Override // o.n83
    public boolean o(String str) {
        return hb.a.a(str);
    }

    public final void o0() {
        o18.h(new Runnable() { // from class: o.ie
            @Override // java.lang.Runnable
            public final void run() {
                com.snaptube.premium.ads.b.this.j0();
            }
        });
    }

    @Override // o.n83
    public long p() {
        return this.b.getInt("/banner/scroll_refresh_interval", 60) * TimeUnit.SECONDS.toMillis(1L);
    }

    @Override // o.n83
    public String q() {
        Set<String> stringSet = this.b.getStringSet("/fullscreen_joint_frequency_control", null);
        if (stringSet != null && !stringSet.isEmpty()) {
            return stringSet.iterator().next();
        }
        return "";
    }

    public void q0() {
        TrackManager.a.hashCode();
        if (this.a != null) {
            pa.a.c(new DoHEnabledAdNetworkConfig(this.a));
            cj0.k(this.a).f(this);
        }
        o0();
        r0();
        com.snaptube.ads_log_v2.b.g();
        f8.y().B(this);
        AdLogDiskCache.b();
        SplashAdManager.d0();
        AdLogAttributionCache.j().g(h);
        AdFeedbackDataManager.p().t(this.a);
        e0();
        DownloadedPackageNameCache.a.f();
    }

    @Override // o.n83
    public int r() {
        return this.b.getInt("/tracker/ad_track_attach_polling_interval", 50);
    }

    public final void r0() {
        qr7 qr7Var = this.d;
        if (qr7Var != null) {
            qr7Var.unsubscribe();
            this.d = null;
        }
        this.d = RxBus.d().c(1052).g(RxBus.f).s0(new w3() { // from class: o.ge
            @Override // o.w3
            public final void call(Object obj) {
                com.snaptube.premium.ads.b.this.k0((RxBus.d) obj);
            }
        }, new w3() { // from class: o.he
            @Override // o.w3
            public final void call(Object obj) {
                com.snaptube.premium.ads.b.l0((Throwable) obj);
            }
        });
    }

    @Override // o.n83
    public int s() {
        return this.b.getInt("/tracker/ad_track_video_viewable_min_duration", 2000);
    }

    public boolean s0(String str) {
        SharedPreferences sharedPreferences = this.b;
        return sharedPreferences.getBoolean("/" + str + "/show_cta_action", true);
    }

    @Override // o.n83
    public Set t() {
        return this.b.getStringSet("/block_config/user_ad_acceptances", Collections.emptySet());
    }

    @Override // o.n83
    public float u() {
        return this.b.getInt("/tracker/ad_track_viewable_area_percentage", 50) / 100.0f;
    }

    @Override // o.cj0.d
    public void v() {
        RxBus.d().i(new RxBus.d(3));
    }

    @Override // o.n83
    public int w(String str) {
        SharedPreferences sharedPreferences = this.b;
        return sharedPreferences.getInt("/" + str + "/max_age_to_refill_on_cache_expired", Integer.MAX_VALUE);
    }

    @Override // o.n83
    public Set x() {
        return this.b.getStringSet("/vungle/waterfall_bidding_block_adpos", Collections.emptySet());
    }

    @Override // o.n83
    public Set y() {
        return this.b.getStringSet("/block_config/block_rules", Collections.emptySet());
    }

    @Override // o.n83
    public int z() {
        return this.b.getInt("/tracker/ad_track_viewable_min_duration", 1000);
    }
}
