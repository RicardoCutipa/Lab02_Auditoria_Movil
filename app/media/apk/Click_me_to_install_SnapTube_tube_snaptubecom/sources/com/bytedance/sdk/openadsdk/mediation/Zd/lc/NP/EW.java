package com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP;

import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class EW {
    private int EW;
    private int NP;
    private String Zd;
    private int bTk;
    private String lc;
    private int oA;
    private int oIF;

    public String EW() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("reason", this.EW);
            jSONObject.put("fill_error_code", this.NP);
            jSONObject.put("fill_error_msg", this.lc);
            jSONObject.put("mediation_rit", this.Zd);
            jSONObject.put("load_sort", this.oA);
            jSONObject.put("show_sort", this.bTk);
            jSONObject.put("has_shown", this.oIF);
            return jSONObject.toString();
        } catch (JSONException unused) {
            return "{\"name\": \"json err\"}";
        }
    }

    public void NP(int i) {
        this.EW = i;
    }

    public void Zd(int i) {
        this.oA = i;
    }

    public void lc(int i) {
        this.NP = i;
    }

    public void oA(int i) {
        this.bTk = i;
    }

    public void NP(String str) {
        this.Zd = str;
    }

    public void EW(int i) {
        this.oIF = i;
    }

    public void EW(String str) {
        this.lc = str;
    }
}
