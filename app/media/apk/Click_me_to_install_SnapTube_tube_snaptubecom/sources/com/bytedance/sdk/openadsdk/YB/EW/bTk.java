package com.bytedance.sdk.openadsdk.YB.EW;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.component.EW.PS;
import com.bytedance.sdk.openadsdk.core.DF;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class bTk extends com.bytedance.sdk.component.EW.oA<JSONObject, JSONObject> {
    private final String EW;
    private final DF NP;

    public bTk(String str, DF df) {
        this.NP = df;
        this.EW = str;
    }

    public static void EW(PS ps, DF df) {
        ps.EW("appInfo", new bTk("appInfo", df));
        ps.EW("adInfo", new bTk("adInfo", df));
        ps.EW("sendLog", new bTk("sendLog", df));
        ps.EW("playable_style", new bTk("playable_style", df));
        ps.EW("getTemplateInfo", new bTk("getTemplateInfo", df));
        ps.EW("getTeMaiAds", new bTk("getTeMaiAds", df));
        ps.EW("isViewable", new bTk("isViewable", df));
        ps.EW("getScreenSize", new bTk("getScreenSize", df));
        ps.EW("getCloseButtonInfo", new bTk("getCloseButtonInfo", df));
        ps.EW("getVolume", new bTk("getVolume", df));
        ps.EW("removeLoading", new bTk("removeLoading", df));
        ps.EW("sendReward", new bTk("sendReward", df));
        ps.EW("subscribe_app_ad", new bTk("subscribe_app_ad", df));
        ps.EW("download_app_ad", new bTk("download_app_ad", df));
        ps.EW("cancel_download_app_ad", new bTk("cancel_download_app_ad", df));
        ps.EW("unsubscribe_app_ad", new bTk("unsubscribe_app_ad", df));
        ps.EW("landscape_click", new bTk("landscape_click", df));
        ps.EW("clickEvent", new bTk("clickEvent", df));
        ps.EW("renderDidFinish", new bTk("renderDidFinish", df));
        ps.EW("dynamicTrack", new bTk("dynamicTrack", df));
        ps.EW("skipVideo", new bTk("skipVideo", df));
        ps.EW("muteVideo", new bTk("muteVideo", df));
        ps.EW("changeVideoState", new bTk("changeVideoState", df));
        ps.EW("getCurrentVideoState", new bTk("getCurrentVideoState", df));
        ps.EW("send_temai_product_ids", new bTk("send_temai_product_ids", df));
        ps.EW("getMaterialMeta", new bTk("getMaterialMeta", df));
        ps.EW("endcard_load", new bTk("endcard_load", df));
        ps.EW("pauseWebView", new bTk("pauseWebView", df));
        ps.EW("pauseWebViewTimers", new bTk("pauseWebViewTimers", df));
        ps.EW("webview_time_track", new bTk("webview_time_track", df));
        ps.EW("openPrivacy", new bTk("openPrivacy", df));
        ps.EW("openAdLandPageLinks", new bTk("openAdLandPageLinks", df));
        ps.EW("getNativeSiteCustomData", new bTk("getNativeSiteCustomData", df));
        ps.EW("close", new bTk("close", df));
    }

    @Override // com.bytedance.sdk.component.EW.oA
    @Nullable
    public JSONObject EW(@NonNull JSONObject jSONObject, @NonNull com.bytedance.sdk.component.EW.bTk btk) throws Exception {
        DF.NP np = new DF.NP();
        np.EW = NotificationCompat.CATEGORY_CALL;
        np.lc = this.EW;
        np.Zd = jSONObject;
        return this.NP.EW(np, 3);
    }
}
