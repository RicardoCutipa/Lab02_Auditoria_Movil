package com.bytedance.sdk.openadsdk.YB.EW;

import com.bytedance.sdk.component.EW.PS;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class Zd extends com.bytedance.sdk.component.EW.oA<JSONObject, JSONObject> {
    private JSONObject EW;

    public Zd(JSONObject jSONObject) {
        this.EW = jSONObject;
    }

    public static void EW(PS ps, JSONObject jSONObject) {
        ps.EW("getData", new Zd(jSONObject));
    }

    @Override // com.bytedance.sdk.component.EW.oA
    public JSONObject EW(JSONObject jSONObject, com.bytedance.sdk.component.EW.bTk btk) throws Exception {
        return com.bytedance.sdk.openadsdk.core.seu.EW.NP.EW(this.EW, jSONObject);
    }
}
