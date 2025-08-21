package com.bytedance.adsdk.NP.EW.NP;

import java.util.List;
/* loaded from: classes.dex */
public class Jjt extends oIF<com.bytedance.adsdk.NP.lc.NP> {
    public Jjt(List<com.bytedance.adsdk.NP.oIF.EW<com.bytedance.adsdk.NP.lc.NP>> list) {
        super(list);
    }

    @Override // com.bytedance.adsdk.NP.EW.NP.EW
    /* renamed from: NP */
    public com.bytedance.adsdk.NP.lc.NP EW(com.bytedance.adsdk.NP.oIF.EW<com.bytedance.adsdk.NP.lc.NP> ew, float f) {
        com.bytedance.adsdk.NP.lc.NP np;
        if (this.lc != null) {
            Float f2 = ew.oIF;
            if (f2 != null) {
                f2.floatValue();
            }
            oA();
            dZO();
            throw null;
        } else if (f == 1.0f && (np = ew.NP) != null) {
            return np;
        } else {
            return ew.EW;
        }
    }
}
