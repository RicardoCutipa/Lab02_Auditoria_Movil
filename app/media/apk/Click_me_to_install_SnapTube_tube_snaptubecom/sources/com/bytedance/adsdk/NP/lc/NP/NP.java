package com.bytedance.adsdk.NP.lc.NP;

import android.graphics.PointF;
/* loaded from: classes.dex */
public class NP implements lc {
    private final String EW;
    private final com.bytedance.adsdk.NP.lc.EW.dms<PointF, PointF> NP;
    private final boolean Zd;
    private final com.bytedance.adsdk.NP.lc.EW.bTk lc;
    private final boolean oA;

    public NP(String str, com.bytedance.adsdk.NP.lc.EW.dms<PointF, PointF> dmsVar, com.bytedance.adsdk.NP.lc.EW.bTk btk, boolean z, boolean z2) {
        this.EW = str;
        this.NP = dmsVar;
        this.lc = btk;
        this.Zd = z;
        this.oA = z2;
    }

    @Override // com.bytedance.adsdk.NP.lc.NP.lc
    public com.bytedance.adsdk.NP.EW.EW.lc EW(com.bytedance.adsdk.NP.seu seuVar, com.bytedance.adsdk.NP.oIF oif, com.bytedance.adsdk.NP.lc.lc.EW ew) {
        return new com.bytedance.adsdk.NP.EW.EW.bTk(seuVar, ew, this);
    }

    public com.bytedance.adsdk.NP.lc.EW.dms<PointF, PointF> NP() {
        return this.NP;
    }

    public boolean Zd() {
        return this.Zd;
    }

    public com.bytedance.adsdk.NP.lc.EW.bTk lc() {
        return this.lc;
    }

    public boolean oA() {
        return this.oA;
    }

    public String EW() {
        return this.EW;
    }
}
