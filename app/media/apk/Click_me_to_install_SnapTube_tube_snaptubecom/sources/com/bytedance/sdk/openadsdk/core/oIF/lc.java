package com.bytedance.sdk.openadsdk.core.oIF;

import com.bytedance.sdk.component.oIF.NP.Zd;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.utils.WDI;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class lc {
    public static void EW(String str, long j) {
        JSONObject NP = NP(str, j);
        Zd NP2 = com.bytedance.sdk.openadsdk.PS.lc.EW().NP().NP();
        NP2.NP(WDI.Zd("/api/ad/union/sdk/stats/"));
        NP2.Zd(NP.toString());
        NP2.EW(6);
        NP2.EW("uploadFrequentEvent");
        NP2.EW(new com.bytedance.sdk.component.oIF.EW.EW() { // from class: com.bytedance.sdk.openadsdk.core.oIF.lc.1
            @Override // com.bytedance.sdk.component.oIF.EW.EW
            public void EW(com.bytedance.sdk.component.oIF.NP.lc lcVar, com.bytedance.sdk.component.oIF.NP np) {
            }

            @Override // com.bytedance.sdk.component.oIF.EW.EW
            public void EW(com.bytedance.sdk.component.oIF.NP.lc lcVar, IOException iOException) {
                iOException.getMessage();
            }
        });
    }

    private static JSONObject NP(String str, long j) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", "over_freq");
            jSONObject.put("rit", str);
            jSONObject.put("ad_sdk_version", BuildConfig.VERSION_NAME);
            jSONObject.put(CampaignEx.JSON_KEY_TIMESTAMP, j);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }
}
