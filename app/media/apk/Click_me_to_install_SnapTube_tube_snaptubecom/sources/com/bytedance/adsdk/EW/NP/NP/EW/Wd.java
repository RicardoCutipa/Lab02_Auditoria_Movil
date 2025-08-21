package com.bytedance.adsdk.EW.NP.NP.EW;

import java.util.Map;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class Wd extends PS {
    public Wd() {
        super(com.bytedance.adsdk.EW.NP.Zd.lc.NOT_EQ);
    }

    @Override // com.bytedance.adsdk.EW.NP.NP.EW
    public Object EW(Map<String, JSONObject> map) {
        Object EW = this.EW.EW(map);
        Object EW2 = this.NP.EW(map);
        if (EW == null && EW2 == null) {
            return Boolean.FALSE;
        }
        if (EW == null && EW2 != null) {
            return Boolean.TRUE;
        }
        if (EW != null && EW2 == null) {
            return Boolean.TRUE;
        }
        if ((EW instanceof Number) && (EW2 instanceof Number)) {
            return Boolean.valueOf(!com.bytedance.adsdk.EW.NP.oA.EW.NP.EW((Number) EW, (Number) EW2));
        }
        return Boolean.valueOf(!EW.equals(EW2));
    }
}
