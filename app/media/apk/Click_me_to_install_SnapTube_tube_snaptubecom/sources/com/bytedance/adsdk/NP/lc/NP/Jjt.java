package com.bytedance.adsdk.NP.lc.NP;

import android.graphics.Path;
/* loaded from: classes.dex */
public class Jjt implements lc {
    private final boolean EW;
    private final Path.FillType NP;
    private final com.bytedance.adsdk.NP.lc.EW.EW Zd;
    private final boolean bTk;
    private final String lc;
    private final com.bytedance.adsdk.NP.lc.EW.Zd oA;

    public Jjt(String str, boolean z, Path.FillType fillType, com.bytedance.adsdk.NP.lc.EW.EW ew, com.bytedance.adsdk.NP.lc.EW.Zd zd, boolean z2) {
        this.lc = str;
        this.EW = z;
        this.NP = fillType;
        this.Zd = ew;
        this.oA = zd;
        this.bTk = z2;
    }

    public String EW() {
        return this.lc;
    }

    public com.bytedance.adsdk.NP.lc.EW.EW NP() {
        return this.Zd;
    }

    public Path.FillType Zd() {
        return this.NP;
    }

    public com.bytedance.adsdk.NP.lc.EW.Zd lc() {
        return this.oA;
    }

    public boolean oA() {
        return this.bTk;
    }

    public String toString() {
        return "ShapeFill{color=, fillEnabled=" + this.EW + '}';
    }

    @Override // com.bytedance.adsdk.NP.lc.NP.lc
    public com.bytedance.adsdk.NP.EW.EW.lc EW(com.bytedance.adsdk.NP.seu seuVar, com.bytedance.adsdk.NP.oIF oif, com.bytedance.adsdk.NP.lc.lc.EW ew) {
        return new com.bytedance.adsdk.NP.EW.EW.oIF(seuVar, ew, this);
    }
}
