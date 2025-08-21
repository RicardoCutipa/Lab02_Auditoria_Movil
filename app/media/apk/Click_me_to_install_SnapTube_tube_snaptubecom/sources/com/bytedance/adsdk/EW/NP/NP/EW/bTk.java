package com.bytedance.adsdk.EW.NP.NP.EW;

import java.util.Map;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class bTk extends PS {
    public bTk() {
        super(com.bytedance.adsdk.EW.NP.Zd.lc.GT);
    }

    @Override // com.bytedance.adsdk.EW.NP.NP.EW
    public Object EW(Map<String, JSONObject> map) {
        Object EW;
        Object EW2 = this.EW.EW(map);
        if (EW2 == null || (EW = this.NP.EW(map)) == null) {
            return null;
        }
        return com.bytedance.adsdk.EW.NP.oA.EW.lc.EW(EW2, (Number) EW);
    }
}
