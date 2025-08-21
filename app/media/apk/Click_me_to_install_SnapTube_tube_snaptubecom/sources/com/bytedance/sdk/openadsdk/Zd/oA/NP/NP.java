package com.bytedance.sdk.openadsdk.Zd.oA.NP;

import org.json.JSONObject;
/* loaded from: classes.dex */
public class NP implements lc {
    private long EW;
    private long NP;
    private int Zd;
    private int lc;

    public void EW(long j) {
        this.EW = j;
    }

    public void NP(long j) {
        this.NP = j;
    }

    public void EW(int i) {
        this.lc = i;
    }

    public void NP(int i) {
        this.Zd = i;
    }

    @Override // com.bytedance.sdk.openadsdk.Zd.oA.NP.lc
    public void EW(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("buffers_time", this.EW);
            jSONObject.put("total_duration", this.NP);
            jSONObject.put("vbtt_skip_type", this.lc);
            jSONObject.put("skip_reason", this.Zd);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.ypP.EW("EndcardSkipModel", th.getMessage());
        }
    }
}
