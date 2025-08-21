package com.bytedance.adsdk.NP.lc.NP;
/* loaded from: classes.dex */
public class PS implements lc {
    private final String EW;
    private final int NP;
    private final boolean Zd;
    private final com.bytedance.adsdk.NP.lc.EW.dZO lc;

    public PS(String str, int i, com.bytedance.adsdk.NP.lc.EW.dZO dzo, boolean z) {
        this.EW = str;
        this.NP = i;
        this.lc = dzo;
        this.Zd = z;
    }

    public String EW() {
        return this.EW;
    }

    public com.bytedance.adsdk.NP.lc.EW.dZO NP() {
        return this.lc;
    }

    public boolean lc() {
        return this.Zd;
    }

    public String toString() {
        return "ShapePath{name=" + this.EW + ", index=" + this.NP + '}';
    }

    @Override // com.bytedance.adsdk.NP.lc.NP.lc
    public com.bytedance.adsdk.NP.EW.EW.lc EW(com.bytedance.adsdk.NP.seu seuVar, com.bytedance.adsdk.NP.oIF oif, com.bytedance.adsdk.NP.lc.lc.EW ew) {
        return new com.bytedance.adsdk.NP.EW.EW.UtC(seuVar, ew, this);
    }
}
