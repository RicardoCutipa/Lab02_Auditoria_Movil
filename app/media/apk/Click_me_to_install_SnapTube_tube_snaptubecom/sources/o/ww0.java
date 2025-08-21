package o;

import android.content.Context;
import com.snaptube.ad.guardian.GuardianManager;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.youtube.YtbLoginStatusHelper;
import com.snaptube.util.ProductionEnv;
import com.tencent.matrix.util.DeviceUtil;
import dagger.Lazy;
import java.util.Locale;
import java.util.UUID;
import net.pubnative.mediation.adapter.network.SnaptubeNetworkAdapter;
import net.pubnative.mediation.config.PubnativeConfigManager;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class ww0 implements zg3 {
    public final Lazy a;
    public final Context b;

    public ww0(Lazy lazy, Context context) {
        this.a = lazy;
        this.b = context;
    }

    @Override // o.zg3
    public void onTrackEvent(String str, JSONObject jSONObject) {
        boolean z;
        if (((ih3) this.a.get()).e() && !YtbLoginStatusHelper.a.m()) {
            z = true;
        } else {
            z = false;
        }
        try {
            jSONObject.putOpt("youtube_login_status", Boolean.valueOf(z));
            jSONObject.putOpt(GuardianManager.LANG, rz3.a());
            jSONObject.putOpt("os_lang", rz3.c());
            jSONObject.putOpt("region", i56.c(this.b));
            jSONObject.putOpt("locale", Locale.getDefault().toString());
            jSONObject.putOpt("network_country_iso", vv7.C(this.b));
            jSONObject.putOpt("local_time_string", rd1.f());
            jSONObject.putOpt("local_timezone", rd1.g());
            jSONObject.putOpt("random_id", Integer.valueOf(Config.x1()));
            jSONObject.putOpt("install_vc", Integer.valueOf(Config.h0()));
            jSONObject.putOpt("utm_campaign", Config.a2());
            jSONObject.putOpt("share_user", fm.x(this.b));
            jSONObject.putOpt("share_count", Integer.valueOf(fm.u(this.b)));
            jSONObject.putOpt("share_version_code", fm.z(this.b));
            jSONObject.putOpt("share_random_id", Integer.valueOf(fm.y(this.b)));
            if (Config.i()) {
                jSONObject.putOpt("is_night_mode", Boolean.valueOf(v45.b(PhoenixApplication.y())));
            }
            jSONObject.putOpt("trace_id", UUID.randomUUID().toString().replace("-", "") + "_" + System.currentTimeMillis());
            jSONObject.put("device_ram_message", py1.c(this.b));
            jSONObject.put("device_memory", DeviceUtil.f(this.b));
            jSONObject.put("device_grade", DeviceUtil.c(this.b).getValue());
            jSONObject.putOpt(GuardianManager.PPI, Integer.valueOf(this.b.getResources().getDisplayMetrics().densityDpi));
            jSONObject.put("is_installed_larkplayer", go3.c(this.b));
            jSONObject.put("is_installed_larkvideo", go3.a(this.b));
            jSONObject.put("network_type_name", z35.t());
            jSONObject.put("network_operator_name", z35.r(this.b));
            jSONObject.put("first_launch_time", Config.V());
            jSONObject.put(SnaptubeNetworkAdapter.SEGMENT, PubnativeConfigManager.getInstance(this.b).getSegmentJsonString(this.b));
            jSONObject.put("sim_card_country_iso", xv7.e(this.b));
        } catch (JSONException e) {
            ProductionEnv.throwExceptForDebugging(new RuntimeException(e));
        }
    }
}
