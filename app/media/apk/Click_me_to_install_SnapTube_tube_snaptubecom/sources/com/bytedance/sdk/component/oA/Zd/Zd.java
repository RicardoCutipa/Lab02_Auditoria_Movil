package com.bytedance.sdk.component.oA.Zd;
/* loaded from: classes.dex */
public class Zd extends EW {
    @Override // com.bytedance.sdk.component.oA.Zd.seu
    public void EW(com.bytedance.sdk.component.oA.lc.lc lcVar) {
        com.bytedance.sdk.component.oA.NP fg = lcVar.fg();
        if (fg != null) {
            if (fg.lc()) {
                lcVar.EW(new AJB());
                return;
            } else if (fg.Zd()) {
                lcVar.EW(new bTk());
                return;
            }
        }
        lcVar.EW(new YB());
    }

    @Override // com.bytedance.sdk.component.oA.Zd.seu
    public String EW() {
        return "cache_policy";
    }
}
