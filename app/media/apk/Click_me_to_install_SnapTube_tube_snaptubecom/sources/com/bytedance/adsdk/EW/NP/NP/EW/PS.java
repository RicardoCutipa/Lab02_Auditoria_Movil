package com.bytedance.adsdk.EW.NP.NP.EW;
/* loaded from: classes.dex */
public abstract class PS implements com.bytedance.adsdk.EW.NP.NP.EW {
    protected com.bytedance.adsdk.EW.NP.NP.EW EW;
    protected com.bytedance.adsdk.EW.NP.NP.EW NP;
    protected com.bytedance.adsdk.EW.NP.Zd.lc lc;

    public PS(com.bytedance.adsdk.EW.NP.Zd.lc lcVar) {
        this.lc = lcVar;
    }

    public void EW(com.bytedance.adsdk.EW.NP.NP.EW ew) {
        this.EW = ew;
    }

    public void NP(com.bytedance.adsdk.EW.NP.NP.EW ew) {
        this.NP = ew;
    }

    public String toString() {
        return NP();
    }

    @Override // com.bytedance.adsdk.EW.NP.NP.EW
    public com.bytedance.adsdk.EW.NP.Zd.oA EW() {
        return com.bytedance.adsdk.EW.NP.Zd.bTk.OPERATOR_RESULT;
    }

    @Override // com.bytedance.adsdk.EW.NP.NP.EW
    public String NP() {
        return this.EW.NP() + this.lc.EW() + this.NP.NP();
    }
}
