package com.bytedance.sdk.openadsdk.Zd.oA.NP;

import org.json.JSONObject;
/* loaded from: classes.dex */
public class bTk implements lc {
    private long EW;
    private long NP;
    private int lc = 0;

    public void EW(long j) {
        this.EW = j;
    }

    public void NP(long j) {
        this.NP = j;
    }

    public void EW(int i) {
        this.lc = i;
    }

    @Override // com.bytedance.sdk.openadsdk.Zd.oA.NP.lc
    public void EW(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("total_duration", this.EW);
            jSONObject.put("buffers_time", this.NP);
            jSONObject.put("video_backup", this.lc);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.ypP.EW("FeedOverModel", th.getMessage());
        }
    }
}
