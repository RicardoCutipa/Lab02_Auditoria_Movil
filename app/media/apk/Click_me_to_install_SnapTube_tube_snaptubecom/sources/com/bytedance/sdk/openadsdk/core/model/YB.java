package com.bytedance.sdk.openadsdk.core.model;

import androidx.annotation.Nullable;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class YB {
    private String EW;
    private String NP;
    private int lc;

    public String EW() {
        return this.EW;
    }

    public String NP() {
        return this.NP;
    }

    @Nullable
    public JSONObject Zd() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("u", this.EW);
            jSONObject.put("ft", this.lc);
            jSONObject.put("fu", this.NP);
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    public int lc() {
        return this.lc;
    }

    public void EW(String str) {
        this.EW = str;
    }

    public void NP(String str) {
        this.NP = str;
    }

    public void EW(int i) {
        this.lc = i;
    }
}
