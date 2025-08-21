package net.pubnative.mediation.exception;

import android.util.Log;
import com.snaptube.ads_log_v2.AdLogV2Action;
import com.snaptube.ads_log_v2.AdLogV2Event;
import com.snaptube.ads_log_v2.b;
import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import com.wandoujia.base.config.GlobalConfig;
import java.util.HashMap;
import java.util.Map;
import net.pubnative.mediation.adapter.PubnativeNetworkAdapter;
import net.pubnative.mediation.request.model.AdLogDataFromAdModel;
import o.ke;
/* loaded from: classes5.dex */
public class AdErrorLogger {
    private static Boolean stackLogEnable;

    public static void buildAdErrorExtra(AdException adException, PubnativeNetworkAdapter pubnativeNetworkAdapter) {
        String str;
        adException.putExtra("ad_provider", pubnativeNetworkAdapter.getProvider());
        if (pubnativeNetworkAdapter.getAdForm() == null) {
            str = "";
        } else {
            str = pubnativeNetworkAdapter.getAdForm().name;
        }
        adException.putExtra("ad_form", str);
        adException.putExtra("ad_network", pubnativeNetworkAdapter.getNetworkName());
        adException.putExtra("ad_placement_id", pubnativeNetworkAdapter.getPlacementId());
        long j = 0;
        if (pubnativeNetworkAdapter.getRequestTimestamp() > 0) {
            j = System.currentTimeMillis() - pubnativeNetworkAdapter.getRequestTimestamp();
        }
        adException.putExtra("ad_elapse", Long.valueOf(j));
    }

    public static void logAdError(String str, AdException adException) {
        if (adException == null) {
            return;
        }
        Map<String, Object> extraMap = adException.getExtraMap();
        if (extraMap == null) {
            extraMap = new HashMap<>();
        }
        AdLogV2Action adLogV2Action = AdLogV2Action.AD_REQUEST_SINGLE_ERROR;
        if (adException instanceof AdPosRequestException) {
            adLogV2Action = AdLogV2Action.AD_REQUEST_POS_ERROR;
        }
        extraMap.put("error", adException.getMessage());
        extraMap.put("error_no", Integer.valueOf(adException.getCode()));
        if (stackLogEnable == null) {
            stackLogEnable = Boolean.valueOf(ke.a(GlobalConfig.getAppContext()).f());
        }
        if (stackLogEnable.booleanValue()) {
            extraMap.put(SiteExtractLog.INFO_EXCEPTION_STACK, Log.getStackTraceString(adException));
        }
        b.g().j(AdLogV2Event.a.b(adLogV2Action).k(str).l(AdLogDataFromAdModel.adPosToParent(str)).x(extraMap).a());
    }
}
