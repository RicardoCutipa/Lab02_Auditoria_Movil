package o;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.sensorsdata.analytics.android.sdk.AopConstants;
import com.snaptube.ad.guardian.GuardianManager;
import com.snaptube.ads.base.AdsPos;
import com.snaptube.player.OnlineMediaQueueManager;
import com.snaptube.plugin.PluginId;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.log.EventSampleConfig;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.premium.log.StrictModeLogInterceptor;
import com.snaptube.premium.log.counter.EventCounterManager;
import com.snaptube.premium.utils.WindowPlayUtils;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.base.utils.RxBus;
import dagger.Lazy;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import javax.inject.Inject;
import net.pubnative.mediation.adapter.network.SnaptubeNetworkAdapter;
import o.bo6;
import o.hf;
import o.ih3;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class bo6 implements zf3 {
    public static volatile zf3 m = null;
    public static String n = "user_profile";

    /* renamed from: o  reason: collision with root package name */
    public static String f535o = "profile_update_time";
    public static String p = "user_info_profile";
    public SimpleDateFormat a;
    public final Application b;
    public boolean d;
    @Inject
    Lazy<ih3> h;
    public qu j;
    public boolean e = false;
    public volatile boolean f = false;
    public String g = "INVALID";
    public ia3 i = new l52();
    public volatile boolean k = false;
    public SharedPreferences.OnSharedPreferenceChangeListener l = new d();
    public final String c = String.valueOf(System.currentTimeMillis());

    /* loaded from: classes4.dex */
    public class a implements a76 {
        public final /* synthetic */ Application a;

        public a(Application application) {
            this.a = application;
        }

        @Override // o.a76
        /* renamed from: a */
        public ih3 get() {
            ((g) fb1.a(this.a)).L0(bo6.this);
            return (ih3) bo6.this.h.get();
        }
    }

    /* loaded from: classes4.dex */
    public class b implements w3 {
        public b() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(RxBus.d dVar) {
            bo6.this.l0();
        }
    }

    /* loaded from: classes4.dex */
    public class c implements w3 {
        public c() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(Throwable th) {
            ProductionEnv.throwExceptForDebugging(new IllegalStateException(th));
        }
    }

    /* loaded from: classes4.dex */
    public class d implements SharedPreferences.OnSharedPreferenceChangeListener {
        public d() {
        }

        public final /* synthetic */ void b() {
            bo6.this.q0();
        }

        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
        public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
            if ("key.sensor_sample".equals(str)) {
                fo6.a(new Runnable() { // from class: o.co6
                    @Override // java.lang.Runnable
                    public final void run() {
                        bo6.d.this.b();
                    }
                });
                sharedPreferences.unregisterOnSharedPreferenceChangeListener(bo6.this.l);
            }
        }
    }

    /* loaded from: classes4.dex */
    public class e implements zg3 {
        public e() {
        }

        @Override // o.zg3
        public void onTrackEvent(String str, JSONObject jSONObject) {
            try {
                if (vy1.h().getSuperProperties().length() == 0) {
                    ProductionEnv.debugLog("SATrackerManager", "put common properties");
                    bo6 bo6Var = bo6.this;
                    bo6Var.i0(bo6Var.b, jSONObject);
                }
            } catch (Exception e) {
                ProductionEnv.logException("SaTrackerException", e);
            }
        }
    }

    /* loaded from: classes4.dex */
    public class f extends hf.b {
        public f() {
        }

        @Override // o.hf.b
        public void b(String str) {
            if (TextUtils.isEmpty(str) || str.equals(GlobalConfig.getGAID())) {
                return;
            }
            GlobalConfig.setGAID(str);
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("gaid", str);
                vy1.h().profileSet(jSONObject);
                bo6.this.j0("gaid_change", jSONObject);
            } catch (Exception e) {
                ProductionEnv.errorLog("SATrackerManager", "updateGAID: " + e.getMessage());
            }
        }
    }

    /* loaded from: classes4.dex */
    public interface g {
        void L0(bo6 bo6Var);
    }

    public bo6(final Application application) {
        this.h = jp1.a(new a(application));
        this.b = application;
        this.j = new ig4(application);
        fo6.a(new Runnable() { // from class: o.sn6
            @Override // java.lang.Runnable
            public final void run() {
                bo6.this.V(application);
            }
        });
    }

    public static boolean H() {
        boolean a2 = v27.a("is_first_time_use_app", true);
        if (a2) {
            v27.g("is_first_time_use_app", false);
        }
        return a2;
    }

    public static zf3 K() {
        return P();
    }

    public static zf3 P() {
        if (m == null) {
            synchronized (bo6.class) {
                try {
                    if (m == null) {
                        m = new bo6(PhoenixApplication.B());
                    }
                } finally {
                }
            }
        }
        return m;
    }

    public static /* synthetic */ void W(String str, JSONObject jSONObject) {
        new ReportPropertyBuilder().setEventName("UserLogUpdate").setAction(str).setProperty("data_source", "android").addAllProperties(jSONObject).reportEvent();
    }

    public static void z(Context context) {
        String a2 = uf7.a(context);
        if (a2.equals(context.getPackageName()) && !a2.contains(":")) {
            vy1 h = vy1.h();
            final ug4 ug4Var = ug4.a;
            Objects.requireNonNull(ug4Var);
            h.n(new ma3() { // from class: o.vn6
                @Override // o.ma3
                public final SharedPreferences a(Context context2, String str, int i) {
                    return ug4.this.c(context2, str, i);
                }
            });
        }
    }

    public final void A(nf3 nf3Var) {
        Map propertyMap;
        Object obj;
        String eventName = nf3Var.getEventName();
        if (TextUtils.isEmpty(eventName) || (propertyMap = nf3Var.getPropertyMap()) == null) {
            return;
        }
        if ("ExtractVideoInfo".equals(eventName)) {
            obj = propertyMap.get("event_url");
        } else if ("Task".equals(eventName)) {
            obj = propertyMap.get("content_url");
        } else {
            obj = null;
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (!TextUtils.isEmpty(str)) {
                nf3Var.setProperty("is_logined", Boolean.valueOf(dd7.b(str)));
            }
        }
    }

    public final void B(nf3 nf3Var) {
        if (!TextUtils.equals(nf3Var.getEventName(), "VideoPlay")) {
            return;
        }
        if (nf3Var.getPropertyMap().containsKey("action_status")) {
            ProductionEnv.d("SATrackerManager", "action_status is not empty, so ignore update");
        } else {
            nf3Var.setProperty("action_status", e78.a());
        }
    }

    public final void C(nf3 nf3Var) {
        if (!TextUtils.equals(nf3Var.getEventName(), "VideoPlay")) {
            return;
        }
        nf3Var.setProperty("is_pip_supported", Boolean.valueOf(WindowPlayUtils.h()));
    }

    public final void D(nf3 nf3Var) {
        String L;
        if (!TextUtils.equals(nf3Var.getEventName(), "Ad")) {
            return;
        }
        long c2 = nf3Var.c();
        long j = 0;
        if (c2 <= 0) {
            return;
        }
        Object obj = nf3Var.getPropertyMap().get(SnaptubeNetworkAdapter.AD_POS);
        if (!(obj instanceof String)) {
            return;
        }
        Object obj2 = nf3Var.getPropertyMap().get("real_ad_pos");
        if ((obj2 instanceof String) && !TextUtils.isEmpty((CharSequence) obj2)) {
            L = L((String) obj2);
        } else {
            L = L((String) obj);
        }
        if (TextUtils.isEmpty(L)) {
            return;
        }
        long a2 = EventCounterManager.a(L).a();
        if (a2 > 0) {
            if (c2 > a2) {
                j = c2 - a2;
            }
        } else {
            j = -1;
        }
        nf3Var.setProperty("scene_elapse", Long.valueOf(j));
    }

    public final void E(nf3 nf3Var) {
        String eventName = nf3Var.getEventName();
        String action = nf3Var.getAction();
        if (("ExtractVideoInfo".equals(eventName) || "Task".equals(eventName)) && TextUtils.equals("fail", action)) {
            nf3Var.setProperty("is_use_vpn", Boolean.valueOf(z35.F(PhoenixApplication.y())));
        }
    }

    public final void F(nf3 nf3Var) {
        String eventName = nf3Var.getEventName();
        if ("VideoPlay".equals(eventName) || "Search".equals(eventName) || "ExtractVideoInfo".equals(eventName) || "Task".equals(eventName)) {
            nf3Var.setProperty("is_in_whitelist", Boolean.valueOf(hb9.p(PhoenixApplication.y())));
        }
    }

    public final void G(nf3 nf3Var) {
        if (TextUtils.equals(nf3Var.getEventName(), "Exposure") && nf3Var.getPropertyMap() == null) {
            ProductionEnv.throwExceptForDebugging(new IllegalArgumentException("event has no property: " + nf3Var.build().toString()));
        }
    }

    public final void I() {
        String N1;
        boolean a2 = v27.a("gandalf_tracker_debug", false);
        if (a2) {
            N1 = "https://debuger.snaptube.app/debug?project=default";
        } else {
            N1 = Config.N1(O());
        }
        vy1.h().i(this.b, N1, Config.M1(N()), ProductionEnv.isLoggable());
        if (a2) {
            vy1.h().g(true);
        }
        vy1.h().f(new xd1());
        vy1.h().f(new ww0(this.h, this.b));
        vy1.h().f(new mr());
        vy1.h().f(new vn());
        vy1.h().f(new e());
        vy1.h().f(new StrictModeLogInterceptor());
        vy1.h().f(new yd1());
        y();
        vy1.h().identify(eb8.g(this.b));
        R(this.b);
        q0();
    }

    public final void J() {
        vy1.h().flush();
    }

    public final String L(String str) {
        if (TextUtils.equals(str, AdsPos.INTERSTITIAL_LAUNCH.pos())) {
            return "cold_splash_ads";
        }
        if (TextUtils.equals(str, AdsPos.HOT_SPLASH.pos())) {
            return "hot_splash_ads";
        }
        if (!TextUtils.equals(str, AdsPos.START_DOWNLOAD_INTERSTITIAL.pos()) && !TextUtils.equals(str, AdsPos.DOWNLOAD_OUTSIDE_REWARD.pos()) && !TextUtils.equals(str, AdsPos.BATCH_DOWNLOAD_REWARD.pos())) {
            if (TextUtils.equals(str, AdsPos.CLEAN_INTERSTITIAL.pos())) {
                return "clean_junk";
            }
            if (TextUtils.equals(str, AdsPos.PHONE_BOOST_INTERSTITIAL.pos())) {
                return "phone_boost";
            }
            if (TextUtils.equals(str, AdsPos.BATTERY_SAVER_INTERSTITIAL.pos())) {
                return "battery_saver";
            }
            return null;
        }
        return "choose_format";
    }

    public final SimpleDateFormat M() {
        if (this.a == null) {
            this.a = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss.SSS", Locale.US);
        }
        return this.a;
    }

    public final String N() {
        return "http://a.gdfsnt.com/config/?project=default";
    }

    public final String O() {
        return "http://a.gdfsnt.com/sa?project=default";
    }

    public String Q() {
        boolean z;
        try {
            return vy1.h().getLastScreenUrl();
        } catch (NullPointerException unused) {
            StringBuilder sb = new StringBuilder();
            sb.append("Context is null ? : ");
            if (PhoenixApplication.y() == null) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            ProductionEnv.throwExceptForDebugging(new NullPointerException(sb.toString()));
            return null;
        }
    }

    public final void R(Context context) {
        JSONObject jSONObject;
        Object obj = null;
        try {
            jSONObject = new JSONObject();
        } catch (Exception e2) {
            e = e2;
        }
        try {
            i0(context, jSONObject);
            vy1.h().registerSuperProperties(jSONObject);
            ta6.e.d(jSONObject);
        } catch (Exception e3) {
            e = e3;
            obj = jSONObject;
            h0("initCommonProperty", obj, e);
        }
    }

    public final boolean S() {
        boolean z;
        Boolean a2 = ds.a.a();
        if (a2 == null) {
            if (Config.q0() != -1) {
                z = true;
            } else {
                z = false;
            }
            a2 = Boolean.valueOf(z);
        }
        boolean H = H();
        if (a2.booleanValue()) {
            return false;
        }
        return H;
    }

    public final void T() {
        if (!this.k) {
            I();
            this.k = true;
            m0(this.b);
        }
    }

    public final void U(ih3 ih3Var, JSONObject jSONObject) {
        ih3.b c2 = ih3Var.c();
        if (c2 == null) {
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("platform", t3.a(c2.b()));
        jSONObject2.put("user_name", c2.getName());
        String e2 = v27.e(p, null);
        if (TextUtils.equals(e2, jSONObject2.toString())) {
            return;
        }
        v27.i(p, jSONObject2.toString());
        go6.l(e2, jSONObject2);
        go6.k(jSONObject2, jSONObject);
    }

    public final /* synthetic */ void V(Application application) {
        this.d = S();
        application.getSharedPreferences(GlobalConfig.PREF_CONTENT_CONFIG, 0).registerOnSharedPreferenceChangeListener(this.l);
        RxBus.d().c(6, 7).W(yh.a(fo6.c())).s0(new b(), new c());
        ih3.b c2 = ((ih3) this.h.get()).c();
        if (c2 != null) {
            this.g = c2.getUserId();
        }
    }

    public final /* synthetic */ void X(nf3 nf3Var) {
        if (g0(nf3Var.getEventName())) {
            PluginId.attachPluginInfo(nf3Var);
        }
        A(nf3Var);
        if ("app_start".equals(nf3Var.getAction())) {
            long currentTimeMillis = System.currentTimeMillis();
            nf3Var.setProperty("arg_bool", Boolean.valueOf(vv7.f0()));
            ProductionEnv.debugLog("SATrackerManager", "isRooted costTime " + (System.currentTimeMillis() - currentTimeMillis));
        }
        B(nf3Var);
        C(nf3Var);
        F(nf3Var);
        D(nf3Var);
        E(nf3Var);
        if (!this.i.c(nf3Var)) {
            ProductionEnv.debugLog("sensor-tracker", "trackEvent sample not hit : " + nf3Var.toString());
        } else if (this.j.a(nf3Var)) {
            ProductionEnv.debugLog("sensor-tracker", "intercept : " + nf3Var.toString());
        } else {
            nf3Var.setProperty(AopConstants.SCREEN_NAME, Q());
            vy1.h().track(nf3Var.getEventName(), nf3Var.build());
            if (go6.j(nf3Var)) {
                J();
            }
        }
    }

    public final /* synthetic */ void Y(nf3 nf3Var, Long l) {
        nf3Var.setProperty("video_count", l);
        k0(nf3Var);
    }

    public final /* synthetic */ void Z(nf3 nf3Var, Throwable th) {
        k0(nf3Var);
    }

    public final /* synthetic */ void a0(final nf3 nf3Var) {
        T();
        G(nf3Var);
        if (TextUtils.isEmpty(nf3Var.getEventName())) {
            return;
        }
        if (o68.a(nf3Var)) {
            OnlineMediaQueueManager.a.B().g(gn6.d()).s0(new w3() { // from class: o.xn6
                @Override // o.w3
                public final void call(Object obj) {
                    bo6.this.Y(nf3Var, (Long) obj);
                }
            }, new w3() { // from class: o.yn6
                @Override // o.w3
                public final void call(Object obj) {
                    bo6.this.Z(nf3Var, (Throwable) obj);
                }
            });
        } else {
            k0(nf3Var);
        }
    }

    @Override // o.zf3
    public void b() {
        fo6.a(new Runnable() { // from class: o.un6
            @Override // java.lang.Runnable
            public final void run() {
                bo6.this.T();
            }
        });
    }

    public final /* synthetic */ void b0(String str, nf3 nf3Var) {
        JSONObject build;
        T();
        com.dywx.dyapm.a.d().g(str);
        if (ProductionEnv.isLoggable()) {
            String str2 = "url: " + str;
            if (nf3Var != null && nf3Var.getPropertyMap() != null) {
                str2 = str2 + ", full_url: " + nf3Var.getPropertyMap().get("full_url");
            }
            ProductionEnv.d("sensor-tracker", "event: $AppViewScreen, " + str2);
            ProductionEnv.d("AppViewScreen", str2);
        }
        if (!this.i.a(str)) {
            ProductionEnv.debugLog("sensor-tracker", "trackScreenView sample not hit : " + str);
            return;
        }
        vy1 h = vy1.h();
        if (nf3Var == null) {
            build = null;
        } else {
            build = nf3Var.build();
        }
        h.trackViewScreen(str, build);
    }

    @Override // o.zf3
    public void c(final String str) {
        fo6.a(new Runnable() { // from class: o.tn6
            @Override // java.lang.Runnable
            public final void run() {
                bo6.this.e0(str);
            }
        });
    }

    public final /* synthetic */ void c0(String str) {
        if (str != null) {
            try {
                if (str.equals(GlobalConfig.getFcmToken())) {
                    return;
                }
            } catch (Exception e2) {
                ProductionEnv.errorLog("SATrackerManager", "updateFcmTokenProfile: " + e2.getMessage());
                return;
            }
        }
        GlobalConfig.setFcmToken(str);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("fcm_token", str);
        vy1.h().profileSet(jSONObject);
        j0("fcm_token_change", jSONObject);
    }

    @Override // o.zf3
    public void d(final String str) {
        fo6.a(new Runnable() { // from class: o.zn6
            @Override // java.lang.Runnable
            public final void run() {
                bo6.this.c0(str);
            }
        });
    }

    public final /* synthetic */ void d0(String str) {
        if (str != null) {
            try {
                if (str.equals(Config.m0())) {
                    return;
                }
            } catch (Exception e2) {
                ProductionEnv.errorLog("SATrackerManager", "updateLangProfile: " + e2.getMessage());
                return;
            }
        }
        Config.G5(str);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(GuardianManager.LANG, str);
        vy1.h().profileSet(jSONObject);
        j0("lang_change", jSONObject);
    }

    @Override // o.zf3
    public void e(final String str) {
        fo6.a(new Runnable() { // from class: o.rn6
            @Override // java.lang.Runnable
            public final void run() {
                bo6.this.d0(str);
            }
        });
    }

    public final /* synthetic */ void e0(String str) {
        if (str != null) {
            try {
                if (str.equals(Config.C())) {
                    return;
                }
            } catch (Exception e2) {
                ProductionEnv.errorLog("SATrackerManager", "updateRegionProfile: " + e2.getMessage());
                return;
            }
        }
        Config.p5(str);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("region", str);
        vy1.h().profileSet(jSONObject);
        j0("region_change", jSONObject);
    }

    @Override // o.zf3
    public void f(boolean z) {
        this.e = z;
    }

    public final /* synthetic */ void f0() {
        try {
            JSONObject jSONObject = new JSONObject();
            U((ih3) this.h.get(), jSONObject);
            vy1.h().profileSet(jSONObject);
            j0("user_info_change", jSONObject);
        } catch (Exception unused) {
        }
    }

    @Override // o.zf3
    public void g(final nf3 nf3Var) {
        fo6.a(new Runnable() { // from class: o.wn6
            @Override // java.lang.Runnable
            public final void run() {
                bo6.this.a0(nf3Var);
            }
        });
    }

    public final boolean g0(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (!"VideoPlay".equals(str) && !"Search".equals(str) && !"AppError".equals(str) && !"ExtractVideoInfo".equals(str) && !"YouTubeWebviewPlaylist".equals(str) && !"Api".equals(str) && !"Task".equals(str) && !"Analysis".equals(str) && !"SignatureScriptUrlFetcher".equals(str) && !"Publish".equals(str)) {
            return false;
        }
        return true;
    }

    @Override // o.zf3
    public void h(final String str, final nf3 nf3Var) {
        fo6.a(new Runnable() { // from class: o.on6
            @Override // java.lang.Runnable
            public final void run() {
                bo6.this.b0(str, nf3Var);
            }
        });
    }

    public final void h0(String str, Object obj, Exception exc) {
        ProductionEnv.d("SATrackerManager", "onTrackError:" + str);
    }

    public final void i0(Context context, JSONObject jSONObject) {
        String str;
        if (!PhoenixApplication.S(context)) {
            str = "hook_";
        } else {
            str = "";
        }
        jSONObject.put("version_code", vv7.P(context));
        jSONObject.put("$utm_source", v27.b());
        jSONObject.put(CampaignEx.JSON_KEY_PACKAGE_NAME, context.getPackageName());
        jSONObject.put("device_id", eb8.g(context));
        jSONObject.put("signature", str + uf7.b(context, true));
        jSONObject.put("unique_id", vv7.O(context));
        jSONObject.put("android_sdk_int", Build.VERSION.SDK_INT);
        jSONObject.put("session_id", this.c);
        jSONObject.put("is_first_time", this.d);
    }

    @Override // o.zf3
    public boolean isInitialized() {
        return this.k;
    }

    public void j0(final String str, final JSONObject jSONObject) {
        fo6.a(new Runnable() { // from class: o.ao6
            @Override // java.lang.Runnable
            public final void run() {
                bo6.W(str, jSONObject);
            }
        });
    }

    public final void k0(final nf3 nf3Var) {
        fo6.a(new Runnable() { // from class: o.qn6
            @Override // java.lang.Runnable
            public final void run() {
                bo6.this.X(nf3Var);
            }
        });
    }

    public final void l0() {
        if ("INVALID".equals(this.g)) {
            this.g = vy1.h().getLoginId();
        }
        ih3.b c2 = ((ih3) this.h.get()).c();
        if (c2 == null && TextUtils.isEmpty(this.g)) {
            return;
        }
        if (c2 != null && TextUtils.equals(this.g, c2.getUserId())) {
            return;
        }
        if (c2 == null) {
            this.g = null;
            vy1.h().logout();
        } else {
            this.g = c2.getUserId();
            vy1.h().login(this.g);
            r0();
        }
        ea7.a();
        J();
    }

    public final void m0(Context context) {
        n0(context);
        p0(context, false);
        ea7.b(context, (ih3) this.h.get());
    }

    public final void n0(Context context) {
        JSONObject jSONObject;
        Exception e2;
        try {
            jSONObject = new JSONObject();
        } catch (Exception e3) {
            jSONObject = null;
            e2 = e3;
        }
        try {
            jSONObject.put("$utm_source", v27.b());
            jSONObject.put("first_use_time", M().format(new Date()));
            jSONObject.put("landing_id", fm.o(PhoenixApplication.y()));
            jSONObject.put("landing_time", fm.r(PhoenixApplication.y()));
            vy1.h().trackInstallation("AppInstall", jSONObject);
        } catch (Exception e4) {
            e2 = e4;
            h0("trackInstall", jSONObject, e2);
        }
    }

    public final void o0() {
        hf.a(this.b, new f());
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00da A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x01b4 A[Catch: AssertionError -> 0x01c4, Exception -> 0x01c7, TryCatch #0 {Exception -> 0x01c7, blocks: (B:21:0x00e0, B:23:0x01b4, B:28:0x01cb, B:30:0x01f3, B:32:0x01fa, B:33:0x01ff, B:36:0x0211, B:40:0x023b), top: B:47:0x00e0 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x01f3 A[Catch: AssertionError -> 0x01c4, Exception -> 0x01c7, TryCatch #0 {Exception -> 0x01c7, blocks: (B:21:0x00e0, B:23:0x01b4, B:28:0x01cb, B:30:0x01f3, B:32:0x01fa, B:33:0x01ff, B:36:0x0211, B:40:0x023b), top: B:47:0x00e0 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x01fa A[Catch: AssertionError -> 0x01c4, Exception -> 0x01c7, TryCatch #0 {Exception -> 0x01c7, blocks: (B:21:0x00e0, B:23:0x01b4, B:28:0x01cb, B:30:0x01f3, B:32:0x01fa, B:33:0x01ff, B:36:0x0211, B:40:0x023b), top: B:47:0x00e0 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0210 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0211 A[Catch: AssertionError -> 0x01c4, Exception -> 0x01c7, TryCatch #0 {Exception -> 0x01c7, blocks: (B:21:0x00e0, B:23:0x01b4, B:28:0x01cb, B:30:0x01f3, B:32:0x01fa, B:33:0x01ff, B:36:0x0211, B:40:0x023b), top: B:47:0x00e0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void p0(android.content.Context r21, boolean r22) {
        /*
            Method dump skipped, instructions count: 592
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o.bo6.p0(android.content.Context, boolean):void");
    }

    public final void q0() {
        EventSampleConfig eventSampleConfig;
        String L1 = Config.L1();
        if (!TextUtils.isEmpty(L1)) {
            try {
                eventSampleConfig = (EventSampleConfig) d03.b(L1, EventSampleConfig.class);
            } catch (Exception e2) {
                ProductionEnv.throwExceptForDebugging(e2);
            }
            this.i.b(eventSampleConfig);
        }
        eventSampleConfig = null;
        this.i.b(eventSampleConfig);
    }

    public void r0() {
        fo6.a(new Runnable() { // from class: o.pn6
            @Override // java.lang.Runnable
            public final void run() {
                bo6.this.f0();
            }
        });
    }

    public final void y() {
        ta6 ta6Var = ta6.e;
        if (v27.a("key.qa_log_inspector_enable", false)) {
            ta6Var.e(true);
            vy1.h().f(ta6Var.a());
        }
    }
}
