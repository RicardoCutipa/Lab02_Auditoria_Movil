package com.bytedance.sdk.openadsdk.Zd.oA.NP;

import o.i02;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class Wd implements lc {
    private long EW;
    private long NP;
    private final int Zd;
    private final int lc;
    private final String oA;

    public Wd(i02 i02Var) {
        this.lc = i02Var.a();
        this.Zd = i02Var.c();
        this.oA = i02Var.d();
    }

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
            jSONObject.put("error_code", this.lc);
            jSONObject.put("extra_error_code", this.Zd);
            jSONObject.put("error_message", this.oA);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.ypP.EW("PlayErrorModel", th.getMessage());
        }
    }
}
