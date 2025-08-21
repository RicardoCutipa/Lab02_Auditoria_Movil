package com.bytedance.adsdk.NP.lc.NP;
/* loaded from: classes.dex */
public class dZO {
    private final EW EW;
    private final com.bytedance.adsdk.NP.lc.EW.dZO NP;
    private final boolean Zd;
    private final com.bytedance.adsdk.NP.lc.EW.Zd lc;

    /* loaded from: classes.dex */
    public enum EW {
        MASK_MODE_ADD,
        MASK_MODE_SUBTRACT,
        MASK_MODE_INTERSECT,
        MASK_MODE_NONE
    }

    public dZO(EW ew, com.bytedance.adsdk.NP.lc.EW.dZO dzo, com.bytedance.adsdk.NP.lc.EW.Zd zd, boolean z) {
        this.EW = ew;
        this.NP = dzo;
        this.lc = zd;
        this.Zd = z;
    }

    public EW EW() {
        return this.EW;
    }

    public com.bytedance.adsdk.NP.lc.EW.dZO NP() {
        return this.NP;
    }

    public boolean Zd() {
        return this.Zd;
    }

    public com.bytedance.adsdk.NP.lc.EW.Zd lc() {
        return this.lc;
    }
}
