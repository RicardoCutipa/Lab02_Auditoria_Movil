package com.bytedance.sdk.openadsdk.Mw;

import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.Wd;
import com.bytedance.sdk.openadsdk.core.seu;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class oA implements Zd {
    long EW = System.currentTimeMillis();
    private Zd NP;
    private int Zd;
    private int lc;
    private int oA;

    public oA(Zd zd, int i, int i2, int i3) {
        this.NP = zd;
        this.lc = i;
        this.Zd = i2;
        this.oA = i3;
    }

    @Override // com.bytedance.sdk.openadsdk.Mw.Zd
    public com.bytedance.sdk.openadsdk.Mw.NP.EW generatorModel() {
        com.bytedance.sdk.openadsdk.Mw.NP.EW generatorModel = this.NP.generatorModel();
        generatorModel.EW(BuildConfig.VERSION_NAME);
        generatorModel.EW(this.lc);
        generatorModel.NP(this.Zd);
        generatorModel.lc(this.oA);
        generatorModel.NP(this.EW);
        generatorModel.bTk(seu.NP().oA());
        generatorModel.Zd(Wd.Zd());
        return generatorModel;
    }
}
