package com.bytedance.adsdk.NP.EW.NP;

import java.util.List;
/* loaded from: classes.dex */
public class oA extends oIF<com.bytedance.adsdk.NP.lc.NP.Zd> {
    private final com.bytedance.adsdk.NP.lc.NP.Zd Zd;

    public oA(List<com.bytedance.adsdk.NP.oIF.EW<com.bytedance.adsdk.NP.lc.NP.Zd>> list) {
        super(list);
        com.bytedance.adsdk.NP.lc.NP.Zd zd = list.get(0).EW;
        int lc = zd != null ? zd.lc() : 0;
        this.Zd = new com.bytedance.adsdk.NP.lc.NP.Zd(new float[lc], new int[lc]);
    }

    @Override // com.bytedance.adsdk.NP.EW.NP.EW
    /* renamed from: NP */
    public com.bytedance.adsdk.NP.lc.NP.Zd EW(com.bytedance.adsdk.NP.oIF.EW<com.bytedance.adsdk.NP.lc.NP.Zd> ew, float f) {
        this.Zd.EW(ew.EW, ew.NP, f);
        return this.Zd;
    }
}
