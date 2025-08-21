package com.bytedance.adsdk.NP.EW.NP;

import java.util.List;
/* loaded from: classes.dex */
public class ypP extends oIF<com.bytedance.adsdk.NP.oIF.lc> {
    private final com.bytedance.adsdk.NP.oIF.lc Zd;

    public ypP(List<com.bytedance.adsdk.NP.oIF.EW<com.bytedance.adsdk.NP.oIF.lc>> list) {
        super(list);
        this.Zd = new com.bytedance.adsdk.NP.oIF.lc();
    }

    @Override // com.bytedance.adsdk.NP.EW.NP.EW
    /* renamed from: NP */
    public com.bytedance.adsdk.NP.oIF.lc EW(com.bytedance.adsdk.NP.oIF.EW<com.bytedance.adsdk.NP.oIF.lc> ew, float f) {
        com.bytedance.adsdk.NP.oIF.lc lcVar;
        com.bytedance.adsdk.NP.oIF.lc lcVar2 = ew.EW;
        if (lcVar2 != null && (lcVar = ew.NP) != null) {
            com.bytedance.adsdk.NP.oIF.lc lcVar3 = lcVar2;
            com.bytedance.adsdk.NP.oIF.lc lcVar4 = lcVar;
            if (this.lc == null) {
                this.Zd.EW(com.bytedance.adsdk.NP.bTk.oA.EW(lcVar3.EW(), lcVar4.EW(), f), com.bytedance.adsdk.NP.bTk.oA.EW(lcVar3.NP(), lcVar4.NP(), f));
                return this.Zd;
            }
            ew.oIF.floatValue();
            Zd();
            dZO();
            throw null;
        }
        throw new IllegalStateException("Missing values for keyframe.");
    }
}
