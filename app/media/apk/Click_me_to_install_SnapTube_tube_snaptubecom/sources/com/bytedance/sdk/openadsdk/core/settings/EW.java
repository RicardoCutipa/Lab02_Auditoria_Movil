package com.bytedance.sdk.openadsdk.core.settings;

import com.bytedance.sdk.openadsdk.core.settings.oA;
import com.bytedance.sdk.openadsdk.core.settings.ypP;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class EW extends ypP {
    public EW() {
        super("tt_set_apm.prop", new ypP.EW() { // from class: com.bytedance.sdk.openadsdk.core.settings.EW.1
            @Override // com.bytedance.sdk.openadsdk.core.settings.ypP.EW
            public void EW() {
            }

            @Override // com.bytedance.sdk.openadsdk.core.settings.ypP.EW
            public void NP() {
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.oA
    public void EW(JSONObject jSONObject) {
        oA.EW EW = EW();
        if (jSONObject.has("apm_url")) {
            EW.EW("apm_url", jSONObject.optString("apm_url"));
        }
        if (jSONObject.has("perf_con")) {
            try {
                JSONObject optJSONObject = jSONObject.optJSONObject("perf_con");
                if (optJSONObject != null && optJSONObject.has("perf_con_apm")) {
                    EW.EW("perf_con_apm", optJSONObject.optInt("perf_con_apm"));
                }
            } catch (Exception unused) {
            }
        }
        EW.EW();
        Zd();
    }
}
