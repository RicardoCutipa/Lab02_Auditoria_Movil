package com.bytedance.sdk.openadsdk.core.ypP.bTk;

import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class EW {
    private String EW;
    private String NP;
    private String Zd;
    private String lc;
    private String oA;

    public String EW() {
        return this.EW;
    }

    public String NP() {
        return this.NP;
    }

    public String Zd() {
        return this.Zd;
    }

    public String lc() {
        return this.lc;
    }

    public String oA() {
        return this.oA;
    }

    public EW EW(String str) {
        this.EW = str;
        return this;
    }

    public EW NP(String str) {
        this.NP = str;
        return this;
    }

    public EW Zd(String str) {
        this.Zd = str;
        return this;
    }

    public EW lc(String str) {
        this.lc = str;
        return this;
    }

    public EW oA(String str) {
        this.oA = str;
        return this;
    }

    public JSONObject EW(EW ew) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("id", this.EW);
            jSONObject.put("md5", this.NP);
            jSONObject.put("url", this.lc);
            if (ew != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("id", ew.EW());
                jSONObject2.put("md5", ew.NP());
                jSONObject2.put("url", ew.lc());
                jSONObject.put("overlay", jSONObject2);
            }
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }
}
