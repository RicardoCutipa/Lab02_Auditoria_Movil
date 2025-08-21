package com.bytedance.adsdk.NP.EW.NP;

import android.graphics.Path;
import android.graphics.PointF;
/* loaded from: classes.dex */
public class seu extends com.bytedance.adsdk.NP.oIF.EW<PointF> {
    private Path AJB;
    private final com.bytedance.adsdk.NP.oIF.EW<PointF> YB;

    public seu(com.bytedance.adsdk.NP.oIF oif, com.bytedance.adsdk.NP.oIF.EW<PointF> ew) {
        super(oif, ew.EW, ew.NP, ew.lc, ew.Zd, ew.oA, ew.bTk, ew.oIF);
        this.YB = ew;
        EW();
    }

    public void EW() {
        boolean z;
        T t;
        T t2;
        T t3 = this.NP;
        if (t3 != 0 && (t2 = this.EW) != 0 && ((PointF) t2).equals(((PointF) t3).x, ((PointF) t3).y)) {
            z = true;
        } else {
            z = false;
        }
        T t4 = this.EW;
        if (t4 != 0 && (t = this.NP) != 0 && !z) {
            com.bytedance.adsdk.NP.oIF.EW<PointF> ew = this.YB;
            this.AJB = com.bytedance.adsdk.NP.bTk.bTk.EW((PointF) t4, (PointF) t, ew.dZO, ew.seu);
        }
    }

    public Path NP() {
        return this.AJB;
    }
}
