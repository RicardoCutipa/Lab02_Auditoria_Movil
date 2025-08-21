package com.bytedance.sdk.openadsdk.Zd.EW;
/* loaded from: classes.dex */
class oIF implements com.bytedance.sdk.component.bTk.EW.oA.lc {
    private final com.bytedance.sdk.component.oIF.NP.NP EW;

    public oIF() {
        com.bytedance.sdk.component.oIF.NP.NP lc = com.bytedance.sdk.openadsdk.PS.lc.EW().NP().lc();
        this.EW = lc;
        lc.EW(7);
        lc.EW("track_url");
    }

    @Override // com.bytedance.sdk.component.bTk.EW.oA.lc
    public void EW(String str) {
        this.EW.NP(str);
    }

    @Override // com.bytedance.sdk.component.bTk.EW.oA.lc
    public void EW(String str, String str2) {
        this.EW.NP(str, str2);
    }

    @Override // com.bytedance.sdk.component.bTk.EW.oA.lc
    public com.bytedance.sdk.component.bTk.EW.oA.Zd EW() {
        return new AJB(this.EW.EW());
    }
}
