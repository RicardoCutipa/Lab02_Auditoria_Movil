package com.bytedance.sdk.openadsdk.YB.EW;

import com.bytedance.sdk.component.EW.PS;
import com.bytedance.sdk.openadsdk.core.DF;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class oIF extends com.bytedance.sdk.component.EW.oA<JSONObject, JSONObject> {
    private final DF EW;
    private final String NP;

    public oIF(DF df, String str) {
        this.EW = df;
        this.NP = str;
    }

    public static void EW(PS ps, DF df) {
        ps.EW("endcardDynamicCreatives", new oIF(df, "endcardDynamicCreatives"));
        ps.EW("multiOpenCovert", new oIF(df, "multiOpenCovert"));
        ps.EW("skipToNextAd", new oIF(df, "skipToNextAd"));
    }

    @Override // com.bytedance.sdk.component.EW.oA
    public JSONObject EW(JSONObject jSONObject, com.bytedance.sdk.component.EW.bTk btk) throws Exception {
        if ("endcardDynamicCreatives".equals(this.NP)) {
            return this.EW.bTk(jSONObject);
        }
        if ("multiOpenCovert".equals(this.NP)) {
            this.EW.oIF(jSONObject);
            return null;
        } else if ("skipToNextAd".equals(this.NP)) {
            this.EW.EW(jSONObject, this.NP);
            return null;
        } else {
            return null;
        }
    }
}
