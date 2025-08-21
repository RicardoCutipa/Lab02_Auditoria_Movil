package com.bytedance.adsdk.NP.lc.NP;

import android.graphics.Path;
/* loaded from: classes.dex */
public class oA implements lc {
    private final boolean AJB;
    private final oIF EW;
    private final Path.FillType NP;
    private final com.bytedance.adsdk.NP.lc.EW.Zd Zd;
    private final com.bytedance.adsdk.NP.lc.EW.bTk bTk;
    private final com.bytedance.adsdk.NP.lc.EW.NP dZO;
    private final com.bytedance.adsdk.NP.lc.EW.lc lc;
    private final com.bytedance.adsdk.NP.lc.EW.bTk oA;
    private final String oIF;
    private final com.bytedance.adsdk.NP.lc.EW.NP seu;

    public oA(String str, oIF oif, Path.FillType fillType, com.bytedance.adsdk.NP.lc.EW.lc lcVar, com.bytedance.adsdk.NP.lc.EW.Zd zd, com.bytedance.adsdk.NP.lc.EW.bTk btk, com.bytedance.adsdk.NP.lc.EW.bTk btk2, com.bytedance.adsdk.NP.lc.EW.NP np, com.bytedance.adsdk.NP.lc.EW.NP np2, boolean z) {
        this.EW = oif;
        this.NP = fillType;
        this.lc = lcVar;
        this.Zd = zd;
        this.oA = btk;
        this.bTk = btk2;
        this.oIF = str;
        this.dZO = np;
        this.seu = np2;
        this.AJB = z;
    }

    public String EW() {
        return this.oIF;
    }

    public oIF NP() {
        return this.EW;
    }

    public com.bytedance.adsdk.NP.lc.EW.lc Zd() {
        return this.lc;
    }

    public com.bytedance.adsdk.NP.lc.EW.bTk bTk() {
        return this.oA;
    }

    public boolean dZO() {
        return this.AJB;
    }

    public Path.FillType lc() {
        return this.NP;
    }

    public com.bytedance.adsdk.NP.lc.EW.Zd oA() {
        return this.Zd;
    }

    public com.bytedance.adsdk.NP.lc.EW.bTk oIF() {
        return this.bTk;
    }

    @Override // com.bytedance.adsdk.NP.lc.NP.lc
    public com.bytedance.adsdk.NP.EW.EW.lc EW(com.bytedance.adsdk.NP.seu seuVar, com.bytedance.adsdk.NP.oIF oif, com.bytedance.adsdk.NP.lc.lc.EW ew) {
        return new com.bytedance.adsdk.NP.EW.EW.dZO(seuVar, oif, ew, this);
    }
}
