package com.bytedance.adsdk.EW.NP.NP.EW;

import java.util.Map;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class NP extends PS {
    public NP() {
        super(com.bytedance.adsdk.EW.NP.Zd.lc.DOUBLE_AMP);
    }

    @Override // com.bytedance.adsdk.EW.NP.NP.EW
    public Object EW(Map<String, JSONObject> map) {
        boolean z;
        if (com.bytedance.adsdk.EW.NP.oA.NP.EW(this.EW.EW(map)) && com.bytedance.adsdk.EW.NP.oA.NP.EW(this.NP.EW(map))) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override // com.bytedance.adsdk.EW.NP.NP.EW.PS
    public String toString() {
        return NP();
    }
}
