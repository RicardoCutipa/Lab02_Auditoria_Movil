package o;

import android.content.Context;
import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;
import com.wandoujia.base.config.GlobalConfig;
import java.util.HashMap;
import java.util.Map;
import net.pubnative.mediation.request.model.PubnativeAdModel;
/* loaded from: classes4.dex */
public class r77 {
    public static volatile r77 a;

    public static r77 b() {
        if (a == null) {
            synchronized (r77.class) {
                try {
                    if (a == null) {
                        a = new r77();
                    }
                } finally {
                }
            }
        }
        return a;
    }

    public void a(Context context) {
        try {
            ug4.a.d(context, c());
        } catch (Throwable unused) {
        }
    }

    public final Map c() {
        HashMap hashMap = new HashMap(32);
        hashMap.put(DbParams.DATABASE_NAME, 0);
        hashMap.put("com.sensorsdata.analytics.android.sdk.SensorsDataAPI", 0);
        hashMap.put("sensorsdata.exit", 0);
        hashMap.put("pref.feedback.feedbackDataList", 0);
        hashMap.put("pref.ad_resource_cache_loader", 0);
        hashMap.put(s26.e("day_times"), 0);
        hashMap.put(s26.e("pref_search_history"), 0);
        hashMap.put("pref.adlog_cache", 0);
        hashMap.put("pref_id_day_times", 0);
        hashMap.put("pref.switches", 0);
        hashMap.put(PubnativeAdModel.PREF_NAME, 0);
        hashMap.put(GlobalConfig.PREF_CONTENT_CONFIG, 0);
        hashMap.put("pref.player_guide", 0);
        hashMap.put("WebViewProfilePrefsDefault", 0);
        hashMap.put("pref.dy.apm", 0);
        hashMap.put("app_quick_start_pref", 0);
        hashMap.put("plugins_PACM", 0);
        hashMap.put(fk5.a, 0);
        hashMap.put("com.snaptube.licensing", 0);
        hashMap.put("ad.event.persistent", 0);
        hashMap.put("ad.joint.frequency.persistent", 0);
        hashMap.put("CookiePrefsFile", 0);
        return hashMap;
    }
}
