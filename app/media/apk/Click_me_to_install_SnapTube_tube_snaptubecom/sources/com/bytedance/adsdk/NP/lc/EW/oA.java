package com.bytedance.adsdk.NP.lc.EW;

import android.graphics.PointF;
import java.util.List;
/* loaded from: classes.dex */
public class oA implements dms<PointF, PointF> {
    private final List<com.bytedance.adsdk.NP.oIF.EW<PointF>> EW;

    public oA(List<com.bytedance.adsdk.NP.oIF.EW<PointF>> list) {
        this.EW = list;
    }

    @Override // com.bytedance.adsdk.NP.lc.EW.dms
    public com.bytedance.adsdk.NP.EW.NP.EW<PointF, PointF> EW() {
        if (this.EW.get(0).oA()) {
            return new com.bytedance.adsdk.NP.EW.NP.YB(this.EW);
        }
        return new com.bytedance.adsdk.NP.EW.NP.AJB(this.EW);
    }

    @Override // com.bytedance.adsdk.NP.lc.EW.dms
    public boolean NP() {
        if (this.EW.size() != 1 || !this.EW.get(0).oA()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.adsdk.NP.lc.EW.dms
    public List<com.bytedance.adsdk.NP.oIF.EW<PointF>> lc() {
        return this.EW;
    }
}
