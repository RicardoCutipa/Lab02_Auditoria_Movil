package com.bytedance.sdk.openadsdk.rHn.EW;

import org.json.JSONObject;
/* loaded from: classes.dex */
public class EW {
    private final int EW;
    private final int NP;
    private final float lc;

    public EW(int i, int i2, float f) {
        this.EW = i;
        this.NP = i2;
        this.lc = f;
    }

    public static JSONObject EW(EW ew) throws Throwable {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("width", ew.EW);
        jSONObject.put("height", ew.NP);
        jSONObject.put("alpha", ew.lc);
        return jSONObject;
    }
}
