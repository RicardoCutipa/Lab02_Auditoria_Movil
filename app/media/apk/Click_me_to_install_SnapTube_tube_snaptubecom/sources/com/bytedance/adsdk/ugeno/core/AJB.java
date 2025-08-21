package com.bytedance.adsdk.ugeno.core;

import org.json.JSONObject;
/* loaded from: classes.dex */
public class AJB {
    private com.bytedance.adsdk.ugeno.NP.lc EW;
    private int NP;
    private AJB Zd;
    private JSONObject lc;
    private AJB oA;

    public com.bytedance.adsdk.ugeno.NP.lc EW() {
        return this.EW;
    }

    public int NP() {
        return this.NP;
    }

    public AJB Zd() {
        return this.Zd;
    }

    public JSONObject lc() {
        return this.lc;
    }

    public String toString() {
        return "UGenEvent{mWidget=" + this.EW + ", mEventType=" + this.NP + ", mEvent=" + this.lc + '}';
    }

    public void EW(com.bytedance.adsdk.ugeno.NP.lc lcVar) {
        this.EW = lcVar;
    }

    public void NP(AJB ajb) {
        this.oA = ajb;
    }

    public void EW(int i) {
        this.NP = i;
    }

    public void EW(JSONObject jSONObject) {
        this.lc = jSONObject;
    }

    public void EW(AJB ajb) {
        this.Zd = ajb;
    }
}
