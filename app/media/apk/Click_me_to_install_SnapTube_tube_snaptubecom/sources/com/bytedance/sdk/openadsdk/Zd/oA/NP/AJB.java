package com.bytedance.sdk.openadsdk.Zd.oA.NP;

import org.json.JSONObject;
/* loaded from: classes.dex */
public class AJB implements lc {
    private String EW;
    private long NP;
    private int Zd;
    private String bTk;
    private long lc;
    private String oA;

    public void EW(String str) {
        this.EW = str;
    }

    public void NP(long j) {
        this.lc = j;
    }

    public void lc(String str) {
        this.bTk = str;
    }

    public void EW(long j) {
        this.NP = j;
    }

    public void NP(String str) {
        this.oA = str;
    }

    public void EW(int i) {
        this.Zd = i;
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
            jSONObject.put("error_code", this.Zd);
            jSONObject.put("error_message", this.oA);
            jSONObject.put("error_message_server", this.bTk);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.ypP.EW("LoadVideoErrorModel", th.getMessage());
        }
    }
}
