package com.bytedance.adsdk.NP.lc.EW;

import android.graphics.PointF;
import java.util.List;
/* loaded from: classes.dex */
public class seu implements dms<PointF, PointF> {
    private final NP EW;
    private final NP NP;

    public seu(NP np, NP np2) {
        this.EW = np;
        this.NP = np2;
    }

    @Override // com.bytedance.adsdk.NP.lc.EW.dms
    public com.bytedance.adsdk.NP.EW.NP.EW<PointF, PointF> EW() {
        return new com.bytedance.adsdk.NP.EW.NP.Wd(this.EW.EW(), this.NP.EW());
    }

    @Override // com.bytedance.adsdk.NP.lc.EW.dms
    public boolean NP() {
        if (this.EW.NP() && this.NP.NP()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.adsdk.NP.lc.EW.dms
    public List<com.bytedance.adsdk.NP.oIF.EW<PointF>> lc() {
        throw new UnsupportedOperationException("Cannot call getKeyframes on AnimatableSplitDimensionPathValue.");
    }
}
