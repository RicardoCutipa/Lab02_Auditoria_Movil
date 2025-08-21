package com.bytedance.adsdk.NP.EW.NP;

import java.util.List;
/* loaded from: classes.dex */
public class Zd extends oIF<Float> {
    public Zd(List<com.bytedance.adsdk.NP.oIF.EW<Float>> list) {
        super(list);
    }

    @Override // com.bytedance.adsdk.NP.EW.NP.EW
    /* renamed from: NP */
    public Float EW(com.bytedance.adsdk.NP.oIF.EW<Float> ew, float f) {
        return Float.valueOf(lc(ew, f));
    }

    public float lc(com.bytedance.adsdk.NP.oIF.EW<Float> ew, float f) {
        if (ew.EW != null && ew.NP != null) {
            if (this.lc == null) {
                return com.bytedance.adsdk.NP.bTk.oA.EW(ew.bTk(), ew.oIF(), f);
            }
            ew.oIF.floatValue();
            Zd();
            dZO();
            throw null;
        }
        throw new IllegalStateException("Missing values for keyframe.");
    }

    public float seu() {
        return lc(lc(), oA());
    }
}
