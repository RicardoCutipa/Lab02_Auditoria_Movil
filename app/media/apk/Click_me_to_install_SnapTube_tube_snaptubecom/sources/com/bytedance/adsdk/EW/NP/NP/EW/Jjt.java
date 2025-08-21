package com.bytedance.adsdk.EW.NP.NP.EW;

import java.util.Map;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class Jjt implements com.bytedance.adsdk.EW.NP.NP.EW {
    private Number EW;

    public Jjt(String str) {
        if (str.indexOf(46) >= 0) {
            Float valueOf = Float.valueOf(str);
            this.EW = valueOf;
            if (Float.isInfinite(valueOf.floatValue())) {
                this.EW = Double.valueOf(str);
                return;
            }
            return;
        }
        try {
            this.EW = Integer.valueOf(str);
        } catch (NumberFormatException unused) {
            this.EW = Long.valueOf(str);
        }
    }

    @Override // com.bytedance.adsdk.EW.NP.NP.EW
    public Object EW(Map<String, JSONObject> map) {
        return this.EW;
    }

    @Override // com.bytedance.adsdk.EW.NP.NP.EW
    public String NP() {
        return this.EW.toString();
    }

    public String toString() {
        return NP();
    }

    @Override // com.bytedance.adsdk.EW.NP.NP.EW
    public com.bytedance.adsdk.EW.NP.Zd.oA EW() {
        return com.bytedance.adsdk.EW.NP.Zd.bTk.NUMBER;
    }
}
