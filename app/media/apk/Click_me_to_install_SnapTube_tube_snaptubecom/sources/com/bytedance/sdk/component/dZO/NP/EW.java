package com.bytedance.sdk.component.dZO.NP;

import org.json.JSONObject;
/* loaded from: classes.dex */
public class EW {
    public int EW;
    public int NP;
    public int Zd;
    public int lc;

    public EW(int i, int i2, int i3, int i4) {
        this.EW = i;
        this.NP = i2;
        this.lc = i3;
        this.Zd = i4;
    }

    public JSONObject EW() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("sdk_thread_num", this.EW);
            jSONObject.put("sdk_max_thread_num", this.NP);
            jSONObject.put("app_thread_num", this.lc);
            jSONObject.put("app_max_thread_num", this.Zd);
        } catch (Throwable unused) {
        }
        return jSONObject;
    }
}
