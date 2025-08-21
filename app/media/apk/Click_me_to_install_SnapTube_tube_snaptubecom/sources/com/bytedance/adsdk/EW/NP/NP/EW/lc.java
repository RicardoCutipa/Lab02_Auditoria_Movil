package com.bytedance.adsdk.EW.NP.NP.EW;

import java.util.Map;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class lc extends PS {
    public lc() {
        super(com.bytedance.adsdk.EW.NP.Zd.lc.DOUBLE_BAR);
    }

    @Override // com.bytedance.adsdk.EW.NP.NP.EW
    public Object EW(Map<String, JSONObject> map) {
        boolean z;
        if (!com.bytedance.adsdk.EW.NP.oA.NP.EW(this.EW.EW(map)) && !com.bytedance.adsdk.EW.NP.oA.NP.EW(this.NP.EW(map))) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    @Override // com.bytedance.adsdk.EW.NP.NP.EW.PS
    public String toString() {
        return NP();
    }
}
