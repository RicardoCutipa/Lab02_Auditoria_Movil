package com.bytedance.sdk.openadsdk.mediation.Zd.oIF;

import androidx.annotation.NonNull;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class lc {
    JSONObject EW;
    JSONObject NP;

    private lc(@NonNull JSONObject jSONObject) {
        this.EW = null;
        this.NP = null;
        this.NP = jSONObject.optJSONObject("communal");
        this.EW = jSONObject.optJSONObject("banner");
    }

    public static lc EW(JSONObject jSONObject) {
        if (jSONObject != null) {
            return new lc(jSONObject);
        }
        return null;
    }

    public JSONObject NP() {
        return this.NP;
    }

    public JSONObject EW() {
        return this.EW;
    }
}
