package com.bytedance.adsdk.EW.NP.NP.EW;

import java.util.Map;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class du implements com.bytedance.adsdk.EW.NP.NP.NP {
    private com.bytedance.adsdk.EW.NP.NP.EW EW;
    private com.bytedance.adsdk.EW.NP.NP.EW NP;
    private com.bytedance.adsdk.EW.NP.NP.EW lc;

    @Override // com.bytedance.adsdk.EW.NP.NP.EW
    public Object EW(Map<String, JSONObject> map) {
        Object EW = this.EW.EW(map);
        if (EW == null) {
            return null;
        }
        if (((Boolean) EW).booleanValue()) {
            return this.NP.EW(map);
        }
        return this.lc.EW(map);
    }

    @Override // com.bytedance.adsdk.EW.NP.NP.NP
    public void NP(com.bytedance.adsdk.EW.NP.NP.EW ew) {
        this.NP = ew;
    }

    @Override // com.bytedance.adsdk.EW.NP.NP.NP
    public void lc(com.bytedance.adsdk.EW.NP.NP.EW ew) {
        this.lc = ew;
    }

    public String toString() {
        return NP();
    }

    @Override // com.bytedance.adsdk.EW.NP.NP.EW
    public String NP() {
        return this.EW.NP() + "?" + this.NP.NP() + ":" + this.lc.NP();
    }

    @Override // com.bytedance.adsdk.EW.NP.NP.EW
    public com.bytedance.adsdk.EW.NP.Zd.oA EW() {
        return com.bytedance.adsdk.EW.NP.Zd.bTk.OPERATOR_RESULT;
    }

    @Override // com.bytedance.adsdk.EW.NP.NP.NP
    public void EW(com.bytedance.adsdk.EW.NP.NP.EW ew) {
        this.EW = ew;
    }
}
