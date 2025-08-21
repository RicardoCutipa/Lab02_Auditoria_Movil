package com.bytedance.sdk.component.oA.Zd;

import java.util.Collection;
/* loaded from: classes.dex */
public class bTk extends EW {
    private byte[] NP(com.bytedance.sdk.component.oA.lc.lc lcVar, String str) {
        com.bytedance.sdk.component.oA.lc lc = lcVar.du().lc(lcVar.fg());
        if (lc == null) {
            return null;
        }
        return lc.EW((com.bytedance.sdk.component.oA.lc) str);
    }

    @Override // com.bytedance.sdk.component.oA.Zd.seu
    public void EW(com.bytedance.sdk.component.oA.lc.lc lcVar) {
        byte[] EW;
        String AJB = lcVar.AJB();
        if (!lcVar.phC() && !lcVar.fg().bTk()) {
            EW = NP(lcVar, AJB);
        } else {
            EW = EW(lcVar, AJB);
        }
        if (EW == null) {
            lcVar.EW(new YB());
            return;
        }
        lcVar.EW(new NP(EW, null));
        lcVar.du().NP(lcVar.fg()).EW(AJB, EW);
    }

    private byte[] EW(com.bytedance.sdk.component.oA.lc.lc lcVar, String str) {
        lcVar.du().lc(lcVar.fg());
        Collection<com.bytedance.sdk.component.oA.lc> lc = lcVar.du().lc();
        if (lc == null) {
            return null;
        }
        for (com.bytedance.sdk.component.oA.lc lcVar2 : lc) {
            byte[] EW = lcVar2.EW((com.bytedance.sdk.component.oA.lc) str);
            if (EW != null) {
                return EW;
            }
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.oA.Zd.seu
    public String EW() {
        return "disk_cache";
    }
}
