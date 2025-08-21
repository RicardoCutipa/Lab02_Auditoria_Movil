package com.bytedance.sdk.openadsdk.core.Wd.lc;

import com.bytedance.sdk.component.utils.ypP;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.core.model.rHn;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class NP {
    public static void EW(UtC utC) {
        if (rHn.NP(utC)) {
            com.bytedance.sdk.openadsdk.Zd.lc.NP(utC, "playable_preload", "preload_start", (JSONObject) null);
        }
    }

    public static void EW(UtC utC, long j, long j2) {
        if (utC != null) {
            if (rHn.lc(utC) || rHn.NP(utC)) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("loadzip_success_time", j);
                    jSONObject.put("unzip_success_time", j2);
                } catch (JSONException e) {
                    ypP.EW("PlayableEvent", "onSuccess json error", e);
                }
                com.bytedance.sdk.openadsdk.Zd.lc.NP(utC, "playable_preload", "preload_success", jSONObject);
            }
        }
    }

    public static void EW(UtC utC, int i, String str) {
        if (utC != null) {
            if (rHn.lc(utC) || rHn.NP(utC)) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("error_code", i);
                    jSONObject.put("error_reason", str);
                } catch (JSONException e) {
                    ypP.EW("PlayableEvent", "onFail json error", e);
                }
                com.bytedance.sdk.openadsdk.Zd.lc.NP(utC, "playable_preload", "preload_fail", jSONObject);
            }
        }
    }
}
