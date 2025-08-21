package com.bytedance.sdk.openadsdk.YB.EW;

import com.bytedance.sdk.component.EW.PS;
import java.lang.ref.WeakReference;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class seu extends com.bytedance.sdk.component.EW.oA<JSONObject, JSONObject> {
    private WeakReference<com.bytedance.sdk.component.seu.Zd> EW;

    public seu(com.bytedance.sdk.component.seu.Zd zd) {
        this.EW = new WeakReference<>(zd);
    }

    public static void EW(PS ps, com.bytedance.sdk.component.seu.Zd zd) {
        ps.EW("preventTouchEvent", new seu(zd));
    }

    @Override // com.bytedance.sdk.component.EW.oA
    public JSONObject EW(JSONObject jSONObject, com.bytedance.sdk.component.EW.bTk btk) throws Exception {
        JSONObject jSONObject2 = new JSONObject();
        try {
            boolean optBoolean = jSONObject.optBoolean("isPrevent", false);
            com.bytedance.sdk.component.seu.Zd zd = this.EW.get();
            if (zd != null) {
                zd.setIsPreventTouchEvent(optBoolean);
                jSONObject2.put("success", true);
            } else {
                jSONObject2.put("success", false);
            }
        } catch (Throwable unused) {
            jSONObject2.put("success", false);
        }
        return jSONObject2;
    }
}
