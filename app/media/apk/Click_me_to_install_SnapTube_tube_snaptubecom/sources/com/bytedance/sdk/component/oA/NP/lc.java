package com.bytedance.sdk.component.oA.NP;

import com.bytedance.sdk.component.oA.Wd;
/* loaded from: classes.dex */
public class lc implements com.bytedance.sdk.component.oA.oA {
    private String EW;
    private boolean NP;
    private Wd Zd;
    private boolean lc;

    public lc(String str, boolean z, boolean z2, Wd wd) {
        this.EW = str;
        this.NP = z;
        this.lc = z2;
        this.Zd = wd;
    }

    @Override // com.bytedance.sdk.component.oA.oA
    public String EW() {
        return this.EW;
    }

    @Override // com.bytedance.sdk.component.oA.oA
    public boolean NP() {
        return this.NP;
    }

    @Override // com.bytedance.sdk.component.oA.oA
    public boolean lc() {
        return this.lc;
    }
}
