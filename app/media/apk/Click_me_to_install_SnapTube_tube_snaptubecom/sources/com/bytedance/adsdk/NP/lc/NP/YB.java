package com.bytedance.adsdk.NP.lc.NP;

import android.graphics.PointF;
/* loaded from: classes.dex */
public class YB implements lc {
    private final String EW;
    private final com.bytedance.adsdk.NP.lc.EW.dms<PointF, PointF> NP;
    private final com.bytedance.adsdk.NP.lc.EW.NP Zd;
    private final com.bytedance.adsdk.NP.lc.EW.dms<PointF, PointF> lc;
    private final boolean oA;

    public YB(String str, com.bytedance.adsdk.NP.lc.EW.dms<PointF, PointF> dmsVar, com.bytedance.adsdk.NP.lc.EW.dms<PointF, PointF> dmsVar2, com.bytedance.adsdk.NP.lc.EW.NP np, boolean z) {
        this.EW = str;
        this.NP = dmsVar;
        this.lc = dmsVar2;
        this.Zd = np;
        this.oA = z;
    }

    public String EW() {
        return this.EW;
    }

    public com.bytedance.adsdk.NP.lc.EW.NP NP() {
        return this.Zd;
    }

    public com.bytedance.adsdk.NP.lc.EW.dms<PointF, PointF> Zd() {
        return this.NP;
    }

    public com.bytedance.adsdk.NP.lc.EW.dms<PointF, PointF> lc() {
        return this.lc;
    }

    public boolean oA() {
        return this.oA;
    }

    public String toString() {
        return "RectangleShape{position=" + this.NP + ", size=" + this.lc + '}';
    }

    @Override // com.bytedance.adsdk.NP.lc.NP.lc
    public com.bytedance.adsdk.NP.EW.EW.lc EW(com.bytedance.adsdk.NP.seu seuVar, com.bytedance.adsdk.NP.oIF oif, com.bytedance.adsdk.NP.lc.lc.EW ew) {
        return new com.bytedance.adsdk.NP.EW.EW.Jjt(seuVar, ew, this);
    }
}
