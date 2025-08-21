package com.bytedance.sdk.openadsdk.Zd.oA.NP;

import org.json.JSONObject;
/* loaded from: classes.dex */
public class dZO implements lc {
    private long EW;
    private long NP;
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

    @Override // com.bytedance.sdk.openadsdk.Zd.oA.NP.lc
    public void EW(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("video_start_duration", this.EW);
            jSONObject.put("video_cache_size", this.NP);
            jSONObject.put("is_auto_play", this.lc);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.ypP.EW("FeedPlayModel", th.getMessage());
        }
    }
}
