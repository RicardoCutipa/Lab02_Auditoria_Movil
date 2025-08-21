package com.bytedance.adsdk.NP.EW.EW;

import com.bytedance.adsdk.NP.EW.NP.EW;
import com.bytedance.adsdk.NP.lc.NP.du;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class phC implements lc, EW.InterfaceC0083EW {
    private final String EW;
    private final boolean NP;
    private final du.EW Zd;
    private final com.bytedance.adsdk.NP.EW.NP.EW<?, Float> bTk;
    private final List<EW.InterfaceC0083EW> lc = new ArrayList();
    private final com.bytedance.adsdk.NP.EW.NP.EW<?, Float> oA;
    private final com.bytedance.adsdk.NP.EW.NP.EW<?, Float> oIF;

    public phC(com.bytedance.adsdk.NP.lc.lc.EW ew, com.bytedance.adsdk.NP.lc.NP.du duVar) {
        this.EW = duVar.EW();
        this.NP = duVar.bTk();
        this.Zd = duVar.NP();
        com.bytedance.adsdk.NP.EW.NP.EW<Float, Float> EW = duVar.Zd().EW();
        this.oA = EW;
        com.bytedance.adsdk.NP.EW.NP.EW<Float, Float> EW2 = duVar.lc().EW();
        this.bTk = EW2;
        com.bytedance.adsdk.NP.EW.NP.EW<Float, Float> EW3 = duVar.oA().EW();
        this.oIF = EW3;
        ew.EW(EW);
        ew.EW(EW2);
        ew.EW(EW3);
        EW.EW(this);
        EW2.EW(this);
        EW3.EW(this);
    }

    @Override // com.bytedance.adsdk.NP.EW.EW.lc
    public void EW(List<lc> list, List<lc> list2) {
    }

    public du.EW NP() {
        return this.Zd;
    }

    public com.bytedance.adsdk.NP.EW.NP.EW<?, Float> Zd() {
        return this.bTk;
    }

    public boolean bTk() {
        return this.NP;
    }

    public com.bytedance.adsdk.NP.EW.NP.EW<?, Float> lc() {
        return this.oA;
    }

    public com.bytedance.adsdk.NP.EW.NP.EW<?, Float> oA() {
        return this.oIF;
    }

    @Override // com.bytedance.adsdk.NP.EW.NP.EW.InterfaceC0083EW
    public void EW() {
        for (int i = 0; i < this.lc.size(); i++) {
            this.lc.get(i).EW();
        }
    }

    public void EW(EW.InterfaceC0083EW interfaceC0083EW) {
        this.lc.add(interfaceC0083EW);
    }
}
