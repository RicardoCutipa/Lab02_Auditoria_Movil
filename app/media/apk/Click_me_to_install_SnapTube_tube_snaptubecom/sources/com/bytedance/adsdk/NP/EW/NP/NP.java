package com.bytedance.adsdk.NP.EW.NP;

import java.util.List;
/* loaded from: classes.dex */
public class NP extends oIF<Integer> {
    public NP(List<com.bytedance.adsdk.NP.oIF.EW<Integer>> list) {
        super(list);
    }

    @Override // com.bytedance.adsdk.NP.EW.NP.EW
    /* renamed from: NP */
    public Integer EW(com.bytedance.adsdk.NP.oIF.EW<Integer> ew, float f) {
        return Integer.valueOf(lc(ew, f));
    }

    public int lc(com.bytedance.adsdk.NP.oIF.EW<Integer> ew, float f) {
        if (ew.EW != null && ew.NP != null) {
            if (this.lc == null) {
                return com.bytedance.adsdk.NP.bTk.NP.EW(com.bytedance.adsdk.NP.bTk.oA.NP(f, 0.0f, 1.0f), ew.EW.intValue(), ew.NP.intValue());
            }
            ew.oIF.floatValue();
            Zd();
            dZO();
            throw null;
        }
        throw new IllegalStateException("Missing values for keyframe.");
    }

    public int seu() {
        return lc(lc(), oA());
    }
}
