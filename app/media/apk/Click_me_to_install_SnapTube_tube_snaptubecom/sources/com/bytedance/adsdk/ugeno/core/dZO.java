package com.bytedance.adsdk.ugeno.core;

import android.content.Context;
import java.util.Map;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class dZO {
    private Context EW;
    private JSONObject NP;
    private Map<String, Object> Zd;
    private JSONObject lc;

    public void EW(Context context) {
        this.EW = context;
    }

    public void NP(JSONObject jSONObject) {
        this.lc = jSONObject;
    }

    public void EW(JSONObject jSONObject) {
        this.NP = jSONObject;
    }

    public Map<String, Object> NP() {
        return this.Zd;
    }

    public JSONObject EW() {
        return this.lc;
    }

    public void EW(Map<String, Object> map) {
        this.Zd = map;
    }
}
