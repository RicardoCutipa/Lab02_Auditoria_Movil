package com.bytedance.adsdk.EW.NP.NP.EW;

import java.util.Map;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class fg implements com.bytedance.adsdk.EW.NP.NP.EW {
    private final String EW;

    public fg(String str) {
        this.EW = str;
    }

    @Override // com.bytedance.adsdk.EW.NP.NP.EW
    public Object EW(Map<String, JSONObject> map) {
        return this.EW;
    }

    @Override // com.bytedance.adsdk.EW.NP.NP.EW
    public String NP() {
        return "'" + this.EW + "'";
    }

    public String toString() {
        return NP();
    }

    @Override // com.bytedance.adsdk.EW.NP.NP.EW
    public com.bytedance.adsdk.EW.NP.Zd.oA EW() {
        return com.bytedance.adsdk.EW.NP.Zd.bTk.STRING;
    }
}
