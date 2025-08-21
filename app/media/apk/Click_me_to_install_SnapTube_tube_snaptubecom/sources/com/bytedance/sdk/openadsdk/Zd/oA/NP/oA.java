package com.bytedance.sdk.openadsdk.Zd.oA.NP;

import org.json.JSONObject;
/* loaded from: classes.dex */
public class oA implements lc {
    private long EW;
    private long NP;

    public void EW(long j) {
        this.EW = j;
    }

    public void NP(long j) {
        this.NP = j;
    }

    @Override // com.bytedance.sdk.openadsdk.Zd.oA.NP.lc
    public void EW(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("buffers_time", this.EW);
            jSONObject.put("total_duration", this.NP);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.ypP.EW("FeedContinueModel", th.getMessage());
        }
    }
}
