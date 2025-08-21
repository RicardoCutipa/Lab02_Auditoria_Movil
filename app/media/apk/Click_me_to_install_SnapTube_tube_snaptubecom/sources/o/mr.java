package o;

import android.text.TextUtils;
import com.snaptube.ads_log_v2.AdEventLocalRecorder;
import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.plugin.extension.DownloadEventLocalRecorder;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.log.AppStartRecorder;
import com.snaptube.premium.notification.STNotification;
import com.snaptube.premium.utils.WindowPlayUtils;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class mr implements zg3 {
    public static SimpleDateFormat a;

    public static SimpleDateFormat a() {
        if (a == null) {
            a = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss", Locale.US);
        }
        return a;
    }

    public final JSONObject b() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("phone_setting_config", y57.c());
            jSONObject.put("app_setting_config", y57.b());
            ir0.D(jSONObject);
            jSONObject.put("plus_type", "unlimited_downloads_plus");
            jSONObject.put("is_open_cleaner_notification", ac5.g());
            jSONObject.put("is_open_system_notification_auth", ac5.m());
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public final boolean c() {
        try {
            int i = WindowPlayUtils.a;
            return ((Boolean) WindowPlayUtils.class.getMethod("getUserSwitch", null).invoke(WindowPlayUtils.class, null)).booleanValue();
        } catch (Exception e) {
            ProductionEnv.errorLog("AppStartEventInterceptor", e);
            return false;
        }
    }

    public final boolean d() {
        try {
            int i = WindowPlayUtils.a;
            return ((Boolean) WindowPlayUtils.class.getMethod("hasWindowPlayPermission", null).invoke(WindowPlayUtils.class, null)).booleanValue();
        } catch (Exception e) {
            ProductionEnv.errorLog("AppStartEventInterceptor", e);
            return false;
        }
    }

    public final void e(String str, String str2, JSONObject jSONObject) {
        try {
            if (!"action_send".equals(str) && !"deep_link_start".equals(str) && !"action_send".equals(str2) && !"deep_link_start".equals(str2)) {
                return;
            }
            if (AppStartRecorder.e() != null) {
                jSONObject.put("arg3", AppStartRecorder.e());
            }
            String d = AppStartRecorder.d();
            if (d != null) {
                jSONObject.put("full_url", d);
                jSONObject.put(SiteExtractLog.INFO_HOST, og8.j(d));
            }
        } catch (JSONException e) {
            ProductionEnv.throwExceptForDebugging(new RuntimeException(e));
        }
    }

    public final void f(JSONObject jSONObject) {
        Object T;
        try {
            String A = fm.A(PhoenixApplication.y());
            jSONObject.put("st_utm_source", A);
            jSONObject.put("st_utm_campaign", fm.D(PhoenixApplication.y()));
            if (!TextUtils.equals(A, "Other") && !TextUtils.equals(A, "{\"source_type\":\"AppShare\",\"mark\":\"NewLink\"}")) {
                T = fm.H(PhoenixApplication.y());
                jSONObject.put("st_utm_medium", T);
                jSONObject.put("st_utm_term", fm.K(PhoenixApplication.y()));
                jSONObject.put("st_utm_content", fm.F(PhoenixApplication.y()));
                jSONObject.put("landing_id", fm.o(PhoenixApplication.y()));
                jSONObject.put("landing_time", fm.r(PhoenixApplication.y()));
                jSONObject.put("ga_test_id", fm.m(PhoenixApplication.y()));
                jSONObject.put("custom_test_id", fm.k(PhoenixApplication.y()));
                jSONObject.put("is_huawei", fm.n(PhoenixApplication.y()));
            }
            T = Config.T();
            jSONObject.put("st_utm_medium", T);
            jSONObject.put("st_utm_term", fm.K(PhoenixApplication.y()));
            jSONObject.put("st_utm_content", fm.F(PhoenixApplication.y()));
            jSONObject.put("landing_id", fm.o(PhoenixApplication.y()));
            jSONObject.put("landing_time", fm.r(PhoenixApplication.y()));
            jSONObject.put("ga_test_id", fm.m(PhoenixApplication.y()));
            jSONObject.put("custom_test_id", fm.k(PhoenixApplication.y()));
            jSONObject.put("is_huawei", fm.n(PhoenixApplication.y()));
        } catch (JSONException e) {
            ProductionEnv.errorLog("ParseJsonException", e);
        }
    }

    public final void g(JSONObject jSONObject) {
        try {
            jSONObject.put("previous_upgrade_time", a().format((Date) new java.sql.Date(Config.r1())));
            jSONObject.put("previous_version_code", Config.s1());
        } catch (JSONException e) {
            ProductionEnv.errorLog("AppStartEventInterceptor", e);
        }
    }

    public final void h(JSONObject jSONObject) {
        try {
            jSONObject.put("recommend_content_permission", STNotification.PUSH.isChannelEnabled());
            jSONObject.put("local_push_permission", fa5.b(GlobalConfig.getAppContext(), "plugin_local_push"));
        } catch (JSONException e) {
            ProductionEnv.errorLog("ParseJsonException", e);
        }
    }

    public final void i(JSONObject jSONObject) {
        go6.k(b(), jSONObject);
    }

    public final void j(JSONObject jSONObject) {
        try {
            jSONObject.putOpt("share_type", fm.w(PhoenixApplication.y()));
            jSONObject.putOpt("share_position_source", fm.v(PhoenixApplication.y()));
            jSONObject.putOpt("share_arg3", fm.t(PhoenixApplication.y()));
            jSONObject.putOpt("share_apk_from", fm.s(PhoenixApplication.y()));
        } catch (JSONException e) {
            ProductionEnv.errorLog("AppStartEventInterceptor", e);
        }
    }

    public final void k(JSONObject jSONObject) {
        try {
            jSONObject.put("support_abi", Arrays.toString(vv7.h()));
        } catch (JSONException e) {
            ProductionEnv.errorLog("AppStartEventInterceptor", e);
        }
    }

    public final void l(JSONObject jSONObject) {
        try {
            jSONObject.put("utm_source2", fm.J(PhoenixApplication.y()));
            jSONObject.put("utm_term2", fm.L(PhoenixApplication.y()));
            jSONObject.put("utm_content2", fm.G(PhoenixApplication.y()));
            jSONObject.put("utm_medium2", fm.I(PhoenixApplication.y()));
            jSONObject.put("utm_campaign2", fm.E(PhoenixApplication.y()));
        } catch (JSONException e) {
            ProductionEnv.errorLog("AppStartEventInterceptor", e);
        }
    }

    @Override // o.zg3
    public void onTrackEvent(String str, JSONObject jSONObject) {
        if ("$AppStart".equals(str)) {
            try {
                String a2 = AppStartRecorder.a();
                jSONObject.put("app_start_pos", a2);
                String c = AppStartRecorder.c();
                jSONObject.put("app_start_pos_new", c);
                jSONObject.put("is_sys_float_windows_play_auth", d());
                jSONObject.put("is_app_float_windows_play_auth", c());
                jSONObject.put("setting_config", "music_background_playlist_bubble_auth:" + no5.f());
                jSONObject.put(Format.Fields.ORIGIN_TAG, fm.M(PhoenixApplication.y()));
                jSONObject.put("is_read_applist_auth", no5.l());
                jSONObject.put("is_in_whitelist", hb9.p(PhoenixApplication.y()));
                jSONObject.put("is_use_vpn", z35.F(PhoenixApplication.y()));
                jSONObject.put("network_operator_name", z35.r(PhoenixApplication.y()));
                jSONObject.put("ad_impression_info", AdEventLocalRecorder.a.b().toString());
                jSONObject.put("all_download_info", DownloadEventLocalRecorder.a.d().toString());
                e(a2, c, jSONObject);
                g(jSONObject);
                k(jSONObject);
                j(jSONObject);
                l(jSONObject);
                f(jSONObject);
                i(jSONObject);
                zf6.f();
                h(jSONObject);
            } catch (JSONException e) {
                ProductionEnv.throwExceptForDebugging(new RuntimeException(e));
            }
            n03.e();
        }
    }
}
