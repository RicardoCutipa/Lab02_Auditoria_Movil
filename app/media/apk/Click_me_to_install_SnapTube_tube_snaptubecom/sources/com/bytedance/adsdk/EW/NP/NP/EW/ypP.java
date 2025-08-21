package com.bytedance.adsdk.EW.NP.NP.EW;

import java.util.Map;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class ypP extends PS {
    public ypP() {
        super(com.bytedance.adsdk.EW.NP.Zd.lc.MOD);
    }

    @Override // com.bytedance.adsdk.EW.NP.NP.EW
    public Object EW(Map<String, JSONObject> map) {
        Object EW;
        Object EW2 = this.EW.EW(map);
        if (EW2 == null || (EW = this.NP.EW(map)) == null) {
            return null;
        }
        return com.bytedance.adsdk.EW.NP.oA.EW.bTk.EW((Number) EW2, (Number) EW);
    }
}
