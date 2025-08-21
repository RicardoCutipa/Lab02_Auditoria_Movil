package com.bytedance.sdk.openadsdk.Zd.NP;

import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class lc implements NP {
    NP EW;

    @Override // com.bytedance.sdk.openadsdk.Zd.NP.NP
    public void EW(JSONObject jSONObject, long j) throws JSONException {
        NP np = this.EW;
        if (np != null) {
            np.EW(jSONObject, j);
        }
        if (j <= 0) {
            j = System.currentTimeMillis();
        }
        jSONObject.put("event_ts", j);
    }
}
