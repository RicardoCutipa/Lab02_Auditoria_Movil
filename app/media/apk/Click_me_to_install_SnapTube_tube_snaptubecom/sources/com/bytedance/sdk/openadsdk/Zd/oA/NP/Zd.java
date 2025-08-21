package com.bytedance.sdk.openadsdk.Zd.oA.NP;

import org.json.JSONObject;
/* loaded from: classes.dex */
public class Zd implements lc {
    public long EW;
    public long NP;
    public int Zd = 0;
    public int lc;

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
            jSONObject.put("total_duration", this.EW);
            jSONObject.put("buffers_time", this.NP);
            jSONObject.put("break_reason", this.lc);
            jSONObject.put("video_backup", this.Zd);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.ypP.EW("FeedBreakModel", th.getMessage());
        }
    }
}
