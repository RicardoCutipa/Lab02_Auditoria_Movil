package com.bytedance.sdk.openadsdk.Wd.lc;

import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class lc {

    /* loaded from: classes.dex */
    public static class EW {
        public final String EW;
        public final JSONObject NP;

        public EW(String str, JSONObject jSONObject) {
            this.EW = str;
            this.NP = jSONObject;
            JSONObject optJSONObject = jSONObject.optJSONObject("device_info");
            if (optJSONObject != null) {
                try {
                    optJSONObject.put("gaid", com.bytedance.sdk.openadsdk.UtC.EW.NP.EW.EW().NP());
                    jSONObject.put("device_info", optJSONObject);
                } catch (JSONException unused) {
                }
            }
        }
    }

    public static NP EW() {
        return Zd.EW();
    }
}
