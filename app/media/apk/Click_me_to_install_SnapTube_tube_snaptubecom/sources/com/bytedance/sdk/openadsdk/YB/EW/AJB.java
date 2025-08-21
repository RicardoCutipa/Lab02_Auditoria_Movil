package com.bytedance.sdk.openadsdk.YB.EW;

import com.bytedance.sdk.component.EW.PS;
import com.bytedance.sdk.openadsdk.core.DF;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class AJB extends com.bytedance.sdk.component.EW.oA<JSONObject, JSONObject> {
    private final DF EW;

    public AJB(DF df) {
        this.EW = df;
    }

    public static void EW(PS ps, DF df) {
        ps.EW("commonConvert", new AJB(df));
    }

    @Override // com.bytedance.sdk.component.EW.oA
    public JSONObject EW(JSONObject jSONObject, com.bytedance.sdk.component.EW.bTk btk) throws Exception {
        this.EW.oA(jSONObject);
        return null;
    }
}
