package o;

import android.os.Bundle;
import com.snaptube.ad.frequency.core.placement.UserPropertyCondition;
import com.snaptube.ads.base.AdsPos;
import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public abstract class cu2 {
    public static final JSONArray a = new JSONArray();
    public static final HashMap b = kotlin.collections.d.i(ca8.a(AdsPos.START_DOWNLOAD_INTERSTITIAL.pos(), Float.valueOf(0.2f)));

    public static final /* synthetic */ HashMap a() {
        return b;
    }

    public static final /* synthetic */ JSONArray b() {
        return a;
    }

    public static final /* synthetic */ Object c(JSONObject jSONObject, String str, Bundle bundle) {
        return e(jSONObject, str, bundle);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final o.bu2 d(java.lang.String r3) {
        /*
            java.lang.String r0 = "\n{\n\t\"enable\": true,\n\t\"splash\": {\n\t\t\"interstitial_launch\": {\n\t\t\t\"time_interval_in_adpos\": [{\n\t\t\t\t\t\"ad_pos\": [\"start_download_interstitial\", \"batch_download_reward\", \"download_outside_reward\"],\n\t\t\t\t\t\"min_interval_second\": 600\n\t\t\t\t},\n\t\t\t\t{\n\t\t\t\t\t\"ad_pos\": [\"interstitial_launch\", \"hot_splash\"],\n\t\t\t\t\t\"min_interval_second\": 150\n\t\t\t\t}\n\t\t\t]\n\t\t},\n\t\t\"hot_splash\": {\n\t\t\t\"time_interval_in_adpos\": [{\n\t\t\t\t\"ad_pos\": [\"start_download_interstitial\", \"batch_download_reward\", \"download_outside_reward\"],\n\t\t\t\t\"min_interval_second\": 600\n\t\t\t}],\n\t\t\t\"min_background_stay_second\": 60,\n\t\t\t\"min_imp_second_between_full_screen_ad\": 600\n\t\t}\n\t},\n\t\"download\": {\n\t\t\"min_waited_millis_reward_no_fill\": 500,\n\t\t\"min_total_amount_to_prepay\": -999,\n\t\t\"min_prepay_minute\": 720,\n\t\t\"reset_download_count_minute\": 720,\n\t\t\"time_interval_in_adpos\": [{\n\t\t\t\"ad_pos\": [\"start_download_interstitial\", \"batch_download_reward\", \"download_outside_reward\"],\n\t\t\t\"min_interval_second\": 120\n\t\t}],\n\t\t\"start_download_interstitial\": {\n\t\t\t\"interval_count\": 4,\n\t\t\t\"price\": 0.2,\n\t\t\t\"property_replacement\": [{\n\t\t\t\t\"key\": \"user_property\",\n\t\t\t\t\"condition\": [\"old_guide_user\"],\n\t\t\t\t\"interval_count\": 2,\n\t\t\t\t\"price\": 0.35\n\t\t\t}, {\n\t\t\t\t\"key\": \"user_property\",\n\t\t\t\t\"condition\": [\"new_guide_user\"],\n\t\t\t\t\"use_old_frequency\": false,\n\t\t\t\t\"time_interval_in_adpos\": [{\n\t\t\t\t\t\"ad_pos\": [\"start_download_interstitial\", \"batch_download_reward\", \"download_outside_reward\"],\n\t\t\t\t\t\"min_interval_second\": 0\n\t\t\t\t}]\n\t\t\t}]\n\t\t},\n\t\t\"batch_download_reward\": {\n\t\t\t\"min_total_download_count\": 1,\n\t\t\t\"interval_count\": 1,\n\t\t\t\"price\": 0.5,\n\t\t\t\"min_impression_seconds_for_reward\": 7\n\t\t},\n\t\t\"download_outside_reward\": {\n\t\t\t\"min_total_download_count\": 1,\n\t\t\t\"interval_count\": 1,\n\t\t\t\"price\": 0.5,\n\t\t\t\"min_impression_seconds_for_reward\": 7\n\t\t}\n\t}\n}\n"
            kotlin.Result$a r1 = kotlin.Result.Companion     // Catch: java.lang.Throwable -> L13
            if (r3 == 0) goto L15
            int r1 = r3.length()     // Catch: java.lang.Throwable -> L13
            if (r1 != 0) goto Ld
            goto L15
        Ld:
            o.bu2 r1 = new o.bu2     // Catch: java.lang.Throwable -> L13
            r1.<init>(r3)     // Catch: java.lang.Throwable -> L13
            goto L1a
        L13:
            r3 = move-exception
            goto L1f
        L15:
            o.bu2 r1 = new o.bu2     // Catch: java.lang.Throwable -> L13
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L13
        L1a:
            java.lang.Object r3 = kotlin.Result.m508constructorimpl(r1)     // Catch: java.lang.Throwable -> L13
            goto L29
        L1f:
            kotlin.Result$a r1 = kotlin.Result.Companion
            java.lang.Object r3 = kotlin.c.a(r3)
            java.lang.Object r3 = kotlin.Result.m508constructorimpl(r3)
        L29:
            java.lang.Throwable r1 = kotlin.Result.m511exceptionOrNullimpl(r3)
            if (r1 == 0) goto L34
            java.lang.String r2 = "ParseJsonException"
            com.snaptube.util.ProductionEnv.throwExceptForDebugging(r2, r1)
        L34:
            o.bu2 r1 = new o.bu2
            r1.<init>(r0)
            boolean r0 = kotlin.Result.m513isFailureimpl(r3)
            if (r0 == 0) goto L40
            r3 = r1
        L40:
            o.bu2 r3 = (o.bu2) r3
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: o.cu2.d(java.lang.String):o.bu2");
    }

    public static final Object e(JSONObject jSONObject, String str, Bundle bundle) {
        JSONArray optJSONArray;
        Object opt;
        Object obj = null;
        if (bundle == null || (optJSONArray = jSONObject.optJSONArray("property_replacement")) == null) {
            return null;
        }
        int length = optJSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject optJSONObject = optJSONArray.optJSONObject(i);
            cr3.e(optJSONObject, "jsonObject");
            if (f(optJSONObject, bundle) && (opt = optJSONObject.opt(str)) != null) {
                obj = opt;
            }
        }
        return obj;
    }

    public static final boolean f(JSONObject jSONObject, Bundle bundle) {
        oh6 oh6Var;
        JSONArray optJSONArray;
        Object opt = jSONObject.opt("key");
        if (cr3.a(opt, "user_property")) {
            oh6Var = UserPropertyCondition.a;
        } else if (cr3.a(opt, SiteExtractLog.INFO_HOST)) {
            oh6Var = j53.a;
        } else {
            oh6Var = null;
        }
        if (oh6Var == null || (optJSONArray = jSONObject.optJSONArray("condition")) == null) {
            return false;
        }
        return oh6Var.a(optJSONArray, bundle);
    }
}
