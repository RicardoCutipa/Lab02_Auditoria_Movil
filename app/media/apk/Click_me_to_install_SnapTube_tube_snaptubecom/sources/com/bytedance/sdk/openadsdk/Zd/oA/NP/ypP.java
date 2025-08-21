package com.bytedance.sdk.openadsdk.Zd.oA.NP;

import org.json.JSONObject;
/* loaded from: classes.dex */
public class ypP implements lc {
    private String EW;
    private long NP;
    private long Zd;
    private long lc;

    public void EW(String str) {
        this.EW = str;
    }

    public void NP(long j) {
        this.lc = j;
    }

    public void lc(long j) {
        this.Zd = j;
    }

    public void EW(long j) {
        this.NP = j;
    }

    @Override // com.bytedance.sdk.openadsdk.Zd.oA.NP.lc
    public void EW(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("preload_url", this.EW);
            jSONObject.put("preload_size", this.NP);
            jSONObject.put("load_time", this.lc);
            jSONObject.put("local_cache", this.Zd);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.ypP.EW("LoadVideoSuccessModel", th.getMessage());
        }
    }
}
