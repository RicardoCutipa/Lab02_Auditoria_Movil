package com.bytedance.sdk.openadsdk.Zd.oA.NP;

import org.json.JSONObject;
/* loaded from: classes.dex */
public class dms implements lc {
    public long EW;
    public int NP;
    public long lc;

    public void EW(long j) {
        this.EW = j;
    }

    public void NP(long j) {
        this.lc = j;
    }

    public void EW(int i) {
        this.NP = i;
    }

    @Override // com.bytedance.sdk.openadsdk.Zd.oA.NP.lc
    public void EW(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("buffers_time", this.EW);
            jSONObject.put("buffers_count", this.NP);
            jSONObject.put("total_duration", this.lc);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.ypP.EW("PlayBufferModel", th.getMessage());
        }
    }
}
