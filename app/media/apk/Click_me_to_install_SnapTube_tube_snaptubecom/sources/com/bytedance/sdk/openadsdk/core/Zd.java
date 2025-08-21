package com.bytedance.sdk.openadsdk.core;

import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class Zd {
    public static void EW(com.bytedance.sdk.openadsdk.core.model.UtC utC, String str, int i, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put("type", i);
        } catch (JSONException unused) {
        }
        com.bytedance.sdk.openadsdk.Zd.lc.NP(utC, str, "convert_track", jSONObject);
    }
}
