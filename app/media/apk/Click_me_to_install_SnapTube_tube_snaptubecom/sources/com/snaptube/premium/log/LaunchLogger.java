package com.snaptube.premium.log;

import android.app.Application;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.premium.api_service.response.CampaignTrackResult;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.performance.PerfReport;
import com.snaptube.premium.utils.WindowPlayUtils;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.utils.ThreadPool;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import o.bo6;
import o.cp;
import o.fb1;
import o.fm;
import o.j16;
import o.k04;
import o.nc;
import o.nf3;
import o.q18;
import o.r04;
import o.s04;
import o.un;
import o.vv7;
import o.w3;
import o.yh;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class LaunchLogger implements nc.a {
    public LogType b;
    public final r04 e;
    public final Handler f;
    public final s04 g;
    public final Map a = new HashMap(8);
    public boolean c = false;
    public boolean h = false;
    public volatile boolean i = false;
    public volatile boolean j = false;
    public boolean k = false;
    public final Set d = new HashSet();

    /* loaded from: classes4.dex */
    public enum LogType {
        FIRST,
        SECOND,
        OTHER
    }

    /* loaded from: classes4.dex */
    public class a implements Runnable {
        public final /* synthetic */ Long a;
        public final /* synthetic */ Long b;
        public final /* synthetic */ Long c;
        public final /* synthetic */ Long d;
        public final /* synthetic */ long e;

        public a(Long l, Long l2, Long l3, Long l4, long j) {
            this.a = l;
            this.b = l2;
            this.c = l3;
            this.d = l4;
            this.e = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (Log.isLoggable("LaunchLogger", 3)) {
                ProductionEnv.d("LaunchLogger", String.format("%s:%d %s:%d %s:%d %s:%d %s:%d", "app_onCreateMainProcess", this.a, "activity_onCreate", this.b, "activity_onStart", this.c, "activity_onResume", this.d, "sumMs", Long.valueOf(this.e)));
            }
        }
    }

    /* loaded from: classes4.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            LaunchLogger.this.O();
        }
    }

    /* loaded from: classes4.dex */
    public class c implements w3 {
        public c() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(CampaignTrackResult campaignTrackResult) {
            if (campaignTrackResult != null) {
                if (campaignTrackResult.isSuccess()) {
                    ReportPropertyBuilder.e().setEventName("TimeStatistics").setAction("track_campaign_extra").setProperty("success", Boolean.TRUE).reportEvent();
                    Config.k5();
                    return;
                }
                throw new RuntimeException(campaignTrackResult.getMessage());
            }
            throw new RuntimeException("Track campaign extra error: No result");
        }
    }

    /* loaded from: classes4.dex */
    public class d implements w3 {
        public d() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(Throwable th) {
            ReportPropertyBuilder.e().setEventName("TimeStatistics").setAction("track_campaign_extra").setProperty("success", Boolean.FALSE).setProperty("error", th.toString()).reportEvent();
        }
    }

    /* loaded from: classes4.dex */
    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            bo6.K().g(new ReportPropertyBuilder().setEventName("behavior").setAction("permission_sys_window").setProperty("arg1", Boolean.valueOf(WindowPlayUtils.e())));
        }
    }

    /* loaded from: classes4.dex */
    public static /* synthetic */ class f {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[LogType.values().length];
            a = iArr;
            try {
                iArr[LogType.FIRST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[LogType.SECOND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public LaunchLogger() {
        r04 r04Var = new r04();
        this.e = r04Var;
        this.f = PhoenixApplication.L();
        this.g = new s04(r04Var);
    }

    public static boolean J() {
        int i;
        try {
            i = PhoenixApplication.y().getSharedPreferences("pref.switches", 0).getInt("key.api_audit_launch_log_sample_rate", 1000);
        } catch (Throwable unused) {
            i = 0;
        }
        if (i <= 0 || new Random().nextInt(10000) >= i) {
            return false;
        }
        return true;
    }

    public static boolean u(String str) {
        return TextUtils.equals(str, Config.N0());
    }

    public static boolean v(String str) {
        return TextUtils.equals(str, Config.O0());
    }

    public final void A(String str, Map map) {
        nf3 property = new ReportPropertyBuilder().setEventName("TimeStatistics").setAction("ad_splash_timing").setProperty("node_name", str).setProperty(IntentUtil.DURATION, Long.valueOf(k(str))).setProperty("elapsed", Long.valueOf(m(str))).setProperty("activity_onCreate_duration", Long.valueOf(l(str))).setProperty("application_start_duration", Long.valueOf(n(str)));
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                property.setProperty((String) entry.getKey(), entry.getValue());
            }
        }
        bo6.K().g(property);
        if (TextUtils.equals(str, "ad_splash_ad_display")) {
            x(str);
        }
    }

    public void B() {
        if (this.h) {
            return;
        }
        k04.a("asyncReportLifecycle launcherStartDetector.isInvalidLaunch() = " + this.g.b());
        C("app_attach_base_context");
        C("app_onCreateMainProcess");
        C("activity_onCreate");
        C("activity_onStart");
        C("activity_onResume");
        this.h = true;
    }

    public void C(String str) {
        D(str, this.i, this.j, null);
    }

    public final void D(String str, boolean z, boolean z2, Map map) {
        Long h;
        if (this.g.b() || this.d.contains(str) || (h = h(str)) == null) {
            return;
        }
        String str2 = "feed_stream_one_rendering";
        if (TextUtils.equals(str, "feed_stream_one_rendering") || TextUtils.equals(str, "main_content_visible")) {
            if (!TextUtils.equals(str, "main_content_visible")) {
                str2 = "main_content_visible";
            }
            if (this.d.contains(str2)) {
                Map map2 = this.a;
                map2.put("feed_stream_content_visible", (Long[]) map2.get(str));
                C("feed_stream_content_visible");
                j16.a().d();
            }
        }
        nf3 property = ReportPropertyBuilder.e().setEventName("TimeStatistics").setAction("app_start").setProperty("elapsed", h).setProperty("node_name", q(str)).setProperty("back_to_background_count", Integer.valueOf(cp.a.c())).setProperty("activity_onCreate_duration", Long.valueOf(l(str))).setProperty("stay_duration_num", g(str)).setProperty("is_have_splash_ad", Boolean.valueOf(z)).setProperty("is_have_guide_badge", Boolean.valueOf(z2));
        if (map != null) {
            property.b(map);
        }
        property.reportEvent();
        this.d.add(str);
        if (TextUtils.equals("main_content_visible", str)) {
            x(str);
        }
    }

    public final void E(String str, Map map) {
        long n = n(str);
        nf3 property = new ReportPropertyBuilder().setEventName("TimeStatistics").setAction("external_download_timing").setProperty("node_name", str).setProperty("application_start_duration", Long.valueOf(n)).setProperty("stay_duration_num", e());
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                property.setProperty((String) entry.getKey(), entry.getValue());
            }
        }
        bo6.K().g(property);
    }

    public final void F(Long l, Long l2, Long l3, Long l4, long j, LogType logType) {
        if (logType == LogType.OTHER) {
            return;
        }
        if (!J()) {
            z(logType);
        } else {
            ThreadPool.b(new a(l, l2, l3, l4, j), ThreadPool.Priority.LOW);
        }
    }

    public final void G(Long l, Long l2, Long l3, Long l4, long j, LogType logType) {
        bo6.K().g(new ReportPropertyBuilder().setEventName("TimeStatistics").setAction("app_start").setProperty(IntentUtil.DURATION, Long.valueOf(j)).setProperty("application_start_duration", l).setProperty("activity_onCreate_duration", l2).setProperty("activity_onStart_duration", l3).setProperty("activity_onResume_duration", l4).setProperty("from", logType.name()));
    }

    public void H(boolean z) {
        this.i = z;
    }

    public void I(boolean z) {
        this.j = z;
    }

    public boolean K(String str) {
        Long[] lArr = (Long[]) this.a.get(str);
        if (lArr != null) {
            return false;
        }
        if (lArr == null) {
            lArr = new Long[2];
            this.a.put(str, lArr);
        }
        lArr[0] = Long.valueOf(SystemClock.elapsedRealtime());
        return true;
    }

    public void L(String str) {
        a(str, null);
    }

    public void M(String str) {
        if (!this.g.a() && K(str)) {
            E(str, null);
        }
    }

    public void N() {
        if (Config.c3()) {
            return;
        }
        q18.a.postDelayed(new b(), DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
    }

    public final void O() {
        JSONObject i;
        fm fmVar = fm.a;
        String j = fmVar.j();
        if (!TextUtils.isEmpty(j) && (i = fmVar.i()) != null && i.length() > 0) {
            HashMap hashMap = new HashMap(i.length());
            Iterator<String> keys = i.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                hashMap.put(next, i.optString(next));
            }
            ((un) fb1.a(PhoenixApplication.y())).h().a(j, hashMap).l0(2L).x0(q18.c).W(yh.c()).s0(new c(), new d());
        }
    }

    @Override // o.nc.a
    public void a(String str, Map map) {
        if (K(str)) {
            A(str, map);
        }
    }

    @Override // o.nc.a
    public void b(String str, long j) {
        bo6.K().g(new ReportPropertyBuilder().setEventName("TimeStatistics").setAction(str).setProperty(IntentUtil.DURATION, Long.valueOf(j)));
    }

    public void d() {
        if (this.c) {
            return;
        }
        Long h = h("app_onCreateMainProcess");
        Long h2 = h("activity_onCreate");
        Long h3 = h("activity_onStart");
        Long h4 = h("activity_onResume");
        if (h != null && h2 != null && h3 != null && h4 != null) {
            long longValue = ((Long[]) this.a.get("activity_onResume"))[1].longValue() - ((Long[]) this.a.get("app_onCreateMainProcess"))[0].longValue();
            LogType p = p();
            F(h, h2, h3, h4, longValue, p);
            G(h, h2, h3, h4, longValue, p);
            z(p);
            this.c = true;
        }
    }

    public final Long e() {
        Long[] lArr = (Long[]) this.a.get("app_attach_base_context");
        if (w(lArr)) {
            return 0L;
        }
        return Long.valueOf(SystemClock.elapsedRealtime() - lArr[0].longValue());
    }

    public final long f(String str, int i, String str2, int i2) {
        Long l;
        Long[] lArr = (Long[]) this.a.get(str);
        if (lArr != null && lArr[i] != null) {
            Long[] lArr2 = (Long[]) this.a.get(str2);
            if (lArr2 != null && (l = lArr2[i2]) != null) {
                long longValue = l.longValue() - lArr[i].longValue();
                if (longValue < 0) {
                    return -3L;
                }
                return longValue;
            }
            return -2L;
        }
        return -1L;
    }

    public final Long g(String str) {
        Long[] lArr = (Long[]) this.a.get("app_attach_base_context");
        Long[] lArr2 = (Long[]) this.a.get(str);
        if (!w(lArr) && !w(lArr2)) {
            return Long.valueOf(lArr2[1].longValue() - lArr[0].longValue());
        }
        return null;
    }

    public final Long h(String str) {
        Long l;
        Long[] lArr = (Long[]) this.a.get(str);
        if (lArr == null || lArr[0] == null || (l = lArr[1]) == null) {
            return null;
        }
        long longValue = l.longValue() - lArr[0].longValue();
        Long valueOf = Long.valueOf(longValue);
        if (longValue < 0) {
            return null;
        }
        return valueOf;
    }

    public final long i(String str, String str2) {
        return f(str, 0, str2, 0);
    }

    public void j(String str) {
        Long[] lArr = (Long[]) this.a.get(str);
        if (lArr != null && lArr[1] == null) {
            lArr[1] = Long.valueOf(SystemClock.elapsedRealtime());
        }
    }

    public final long k(String str) {
        str.hashCode();
        char c2 = 65535;
        switch (str.hashCode()) {
            case -1809715334:
                if (str.equals("ad_splash_ad_click_network_after_black_screen_start")) {
                    c2 = 0;
                    break;
                }
                break;
            case -1780921489:
                if (str.equals("ad_splash_ad_black_screen_start")) {
                    c2 = 1;
                    break;
                }
                break;
            case -1764278883:
                if (str.equals("ad_splash_ad_play_error")) {
                    c2 = 2;
                    break;
                }
                break;
            case -1751306249:
                if (str.equals("ad_splash_ad_play_start")) {
                    c2 = 3;
                    break;
                }
                break;
            case -1747447426:
                if (str.equals("ad_splash_ad_load_wtf_api_request_start")) {
                    c2 = 4;
                    break;
                }
                break;
            case -1739941156:
                if (str.equals("ad_splash_ad_skip_loading")) {
                    c2 = 5;
                    break;
                }
                break;
            case -1658486262:
                if (str.equals("ad_splash_ad_load_success")) {
                    c2 = 6;
                    break;
                }
                break;
            case -1469436393:
                if (str.equals("ad_splash_ad_click_network")) {
                    c2 = 7;
                    break;
                }
                break;
            case -1389857033:
                if (str.equals("ad_splash_ad_load_config_end")) {
                    c2 = '\b';
                    break;
                }
                break;
            case -1383286494:
                if (str.equals("ad_splash_add_ad_container_start")) {
                    c2 = '\t';
                    break;
                }
                break;
            case -1351586008:
                if (str.equals("ad_splash_ad_black_screen_end")) {
                    c2 = '\n';
                    break;
                }
                break;
            case -1145028129:
                if (str.equals("ad_splash_ad_viewable")) {
                    c2 = 11;
                    break;
                }
                break;
            case -1102054936:
                if (str.equals("ad_splash_activity_on_create")) {
                    c2 = '\f';
                    break;
                }
                break;
            case -1063420412:
                if (str.equals("ad_splash_activity_on_create_end")) {
                    c2 = '\r';
                    break;
                }
                break;
            case -579084323:
                if (str.equals("ad_splash_app_foreground")) {
                    c2 = 14;
                    break;
                }
                break;
            case -462170704:
                if (str.equals("ad_splash_ad_play_end")) {
                    c2 = 15;
                    break;
                }
                break;
            case -461787749:
                if (str.equals("ad_splash_add_ad_container_end")) {
                    c2 = 16;
                    break;
                }
                break;
            case -404128924:
                if (str.equals("ad_splash_ad_begin_to_render")) {
                    c2 = 17;
                    break;
                }
                break;
            case 65254943:
                if (str.equals("ad_splash_ad_load_wtf_api_request_success")) {
                    c2 = 18;
                    break;
                }
                break;
            case 77806435:
                if (str.equals("ad_splash_ad_load_wtf_request_start")) {
                    c2 = 19;
                    break;
                }
                break;
            case 95329150:
                if (str.equals("ad_splash_ad_load_config_start")) {
                    c2 = 20;
                    break;
                }
                break;
            case 124187417:
                if (str.equals("ad_splash_ad_close_after_black_screen_start")) {
                    c2 = 21;
                    break;
                }
                break;
            case 295303185:
                if (str.equals("ad_splash_ready_to_show_splash_activity")) {
                    c2 = 22;
                    break;
                }
                break;
            case 731638223:
                if (str.equals("ad_splash_ad_load_error")) {
                    c2 = 23;
                    break;
                }
                break;
            case 744610857:
                if (str.equals("ad_splash_ad_load_start")) {
                    c2 = 24;
                    break;
                }
                break;
            case 1055714712:
                if (str.equals("ad_splash_ad_close")) {
                    c2 = 25;
                    break;
                }
                break;
            case 1274210977:
                if (str.equals("ad_splash_ad_load_wtf_api_request_failed")) {
                    c2 = 26;
                    break;
                }
                break;
            case 1734787170:
                if (str.equals("ad_splash_ad_display")) {
                    c2 = 27;
                    break;
                }
                break;
            case 1787558596:
                if (str.equals("ad_splash_ad_load_wtf_request_success")) {
                    c2 = 28;
                    break;
                }
                break;
            case 2022505820:
                if (str.equals("ad_splash_ad_load_wtf_request_failed")) {
                    c2 = 29;
                    break;
                }
                break;
            case 2027563693:
                if (str.equals("ad_splash_activity_finish_after_click")) {
                    c2 = 30;
                    break;
                }
                break;
            case 2027569949:
                if (str.equals("ad_splash_activity_finish_after_close")) {
                    c2 = 31;
                    break;
                }
                break;
            case 2137556359:
                if (str.equals("ad_splash_activity_finish")) {
                    c2 = ' ';
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
            case '\n':
            case 21:
                return i("ad_splash_ad_black_screen_start", str);
            case 1:
            case 3:
            case 11:
            case 17:
            case 27:
                return i("ad_splash_ad_load_success", str);
            case 2:
            case 15:
                return i("ad_splash_ad_play_start", str);
            case 4:
            case 20:
            case 28:
            case 29:
                return i("ad_splash_ad_load_wtf_request_start", str);
            case 5:
            case 30:
                return i("ad_splash_ad_click_network", str);
            case 6:
            case 19:
            case 23:
                return i("ad_splash_ad_load_start", str);
            case 7:
            case 25:
                return i("ad_splash_ad_black_screen_end", str);
            case '\b':
                return i("ad_splash_ad_load_config_start", str);
            case '\t':
            case '\r':
            case ' ':
                return i("ad_splash_activity_on_create", str);
            case '\f':
                return i("ad_splash_ready_to_show_splash_activity", str);
            case 14:
                return f("activity_onStart", 1, str, 0);
            case 16:
            case 24:
                return i("ad_splash_add_ad_container_start", str);
            case 18:
            case 26:
                return i("ad_splash_ad_load_wtf_api_request_start", str);
            case 22:
                return i("ad_splash_app_foreground", str);
            case 31:
                return i("ad_splash_ad_close", str);
            default:
                return -1L;
        }
    }

    public final long l(String str) {
        return f("activity_onCreate", 0, str, 0);
    }

    public final long m(String str) {
        return f("activity_onStart", 0, str, 0);
    }

    public final long n(String str) {
        return f("app_onCreateMainProcess", 0, str, 0);
    }

    public final Long o(String str) {
        Long g = g(str);
        if (g == null) {
            return -1L;
        }
        return g;
    }

    public LogType p() {
        LogType logType;
        if (this.b == null) {
            String Q = vv7.Q(PhoenixApplication.y());
            if (!u(Q)) {
                logType = LogType.FIRST;
            } else if (!v(Q)) {
                logType = LogType.SECOND;
            } else {
                logType = LogType.OTHER;
            }
            this.b = logType;
        }
        return this.b;
    }

    public final String q(String str) {
        str.hashCode();
        char c2 = 65535;
        switch (str.hashCode()) {
            case -1972707812:
                if (str.equals("activity_onResume")) {
                    c2 = 0;
                    break;
                }
                break;
            case -693189923:
                if (str.equals("app_attach_base_context")) {
                    c2 = 1;
                    break;
                }
                break;
            case -477771619:
                if (str.equals("app_onCreateMainProcess")) {
                    c2 = 2;
                    break;
                }
                break;
            case -259420295:
                if (str.equals("homeTabRequest")) {
                    c2 = 3;
                    break;
                }
                break;
            case 76264595:
                if (str.equals("activity_onStart")) {
                    c2 = 4;
                    break;
                }
                break;
            case 1569695217:
                if (str.equals("feedStreamRequest")) {
                    c2 = 5;
                    break;
                }
                break;
            case 1783664728:
                if (str.equals("splash_ad_duration")) {
                    c2 = 6;
                    break;
                }
                break;
            case 1904391915:
                if (str.equals("activity_onCreate")) {
                    c2 = 7;
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
                return "activity_on_resume";
            case 1:
                return "attach_base_context";
            case 2:
                return "application_on_create";
            case 3:
                return "home_tab_request";
            case 4:
                return "activity_on_start";
            case 5:
                return "feed_stream_request";
            case 6:
                return "splash_ad_close";
            case 7:
                return "activity_on_create";
            default:
                return str;
        }
    }

    public Long[] r(String str) {
        return (Long[]) this.a.get(str);
    }

    public void s(Application application) {
        application.registerActivityLifecycleCallbacks(this.e);
        this.f.post(this.g);
    }

    public final boolean t(String str) {
        Long[] lArr = (Long[]) this.a.get(str);
        if (lArr != null && lArr[1] != null) {
            return true;
        }
        return false;
    }

    public final boolean w(Long[] lArr) {
        if (lArr == null || lArr[0] == null || lArr[1] == null) {
            return true;
        }
        return false;
    }

    public final void x(String str) {
        Long e2;
        if (!this.k) {
            this.k = true;
            if (t("splash_ad_duration")) {
                e2 = o("splash_ad_duration");
            } else {
                e2 = e();
            }
            Long o2 = o("main_content_drawn");
            PerfReport.a("app_cold_start").value(String.valueOf(o2)).a("app_attach_base_context", o("app_attach_base_context")).a("app_onCreateMainProcess", o("app_onCreateMainProcess")).a("activity_onCreate", o("activity_onCreate")).a("activity_onResume", o("activity_onResume")).a("main_content_drawn", o2).a("splash_ad_duration", e2).a("main_content_visible", o("main_content_visible")).a("report_phase", str).log("android_app_performance");
        }
    }

    public void y() {
        if (!Config.u4()) {
            return;
        }
        PhoenixApplication.L().postDelayed(new e(), 3000L);
    }

    public final void z(LogType logType) {
        int i = f.a[logType.ordinal()];
        if (i != 1) {
            if (i == 2) {
                Config.f6();
                return;
            }
            return;
        }
        Config.e6();
    }
}
