package com.bytedance.sdk.component.oA.Zd;
/* loaded from: classes.dex */
public class ypP extends EW {
    @Override // com.bytedance.sdk.component.oA.Zd.seu
    public void EW(com.bytedance.sdk.component.oA.lc.lc lcVar) {
        byte[] EW = lcVar.du().NP(lcVar.fg()).EW(lcVar.AJB());
        if (EW == null) {
            lcVar.EW(new bTk());
        } else {
            lcVar.EW(new NP(EW, null));
        }
    }

    @Override // com.bytedance.sdk.component.oA.Zd.seu
    public String EW() {
        return "raw_cache";
    }
}
