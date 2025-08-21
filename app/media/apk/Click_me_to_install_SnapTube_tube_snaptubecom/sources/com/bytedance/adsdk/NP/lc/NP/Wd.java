package com.bytedance.adsdk.NP.lc.NP;

import android.graphics.PointF;
import com.bytedance.component.sdk.annotation.FloatRange;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class Wd {
    private final List<com.bytedance.adsdk.NP.lc.EW> EW;
    private PointF NP;
    private boolean lc;

    public Wd(PointF pointF, boolean z, List<com.bytedance.adsdk.NP.lc.EW> list) {
        this.NP = pointF;
        this.lc = z;
        this.EW = new ArrayList(list);
    }

    public void EW(float f, float f2) {
        if (this.NP == null) {
            this.NP = new PointF();
        }
        this.NP.set(f, f2);
    }

    public boolean NP() {
        return this.lc;
    }

    public List<com.bytedance.adsdk.NP.lc.EW> lc() {
        return this.EW;
    }

    public String toString() {
        return "ShapeData{numCurves=" + this.EW.size() + "closed=" + this.lc + '}';
    }

    public PointF EW() {
        return this.NP;
    }

    public Wd() {
        this.EW = new ArrayList();
    }

    public void EW(boolean z) {
        this.lc = z;
    }

    public void EW(Wd wd, Wd wd2, @FloatRange(from = 0.0d, to = 1.0d) float f) {
        if (this.NP == null) {
            this.NP = new PointF();
        }
        this.lc = wd.NP() || wd2.NP();
        if (wd.lc().size() != wd2.lc().size()) {
            wd.lc().size();
            wd2.lc().size();
        }
        int min = Math.min(wd.lc().size(), wd2.lc().size());
        if (this.EW.size() < min) {
            for (int size = this.EW.size(); size < min; size++) {
                this.EW.add(new com.bytedance.adsdk.NP.lc.EW());
            }
        } else if (this.EW.size() > min) {
            for (int size2 = this.EW.size() - 1; size2 >= min; size2--) {
                List<com.bytedance.adsdk.NP.lc.EW> list = this.EW;
                list.remove(list.size() - 1);
            }
        }
        PointF EW = wd.EW();
        PointF EW2 = wd2.EW();
        EW(com.bytedance.adsdk.NP.bTk.oA.EW(EW.x, EW2.x, f), com.bytedance.adsdk.NP.bTk.oA.EW(EW.y, EW2.y, f));
        for (int size3 = this.EW.size() - 1; size3 >= 0; size3--) {
            com.bytedance.adsdk.NP.lc.EW ew = wd.lc().get(size3);
            com.bytedance.adsdk.NP.lc.EW ew2 = wd2.lc().get(size3);
            PointF EW3 = ew.EW();
            PointF NP = ew.NP();
            PointF lc = ew.lc();
            PointF EW4 = ew2.EW();
            PointF NP2 = ew2.NP();
            PointF lc2 = ew2.lc();
            this.EW.get(size3).EW(com.bytedance.adsdk.NP.bTk.oA.EW(EW3.x, EW4.x, f), com.bytedance.adsdk.NP.bTk.oA.EW(EW3.y, EW4.y, f));
            this.EW.get(size3).NP(com.bytedance.adsdk.NP.bTk.oA.EW(NP.x, NP2.x, f), com.bytedance.adsdk.NP.bTk.oA.EW(NP.y, NP2.y, f));
            this.EW.get(size3).lc(com.bytedance.adsdk.NP.bTk.oA.EW(lc.x, lc2.x, f), com.bytedance.adsdk.NP.bTk.oA.EW(lc.y, lc2.y, f));
        }
    }
}
