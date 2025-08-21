package com.bytedance.sdk.openadsdk.component.oA;

import com.bytedance.sdk.openadsdk.core.model.UtC;
/* loaded from: classes.dex */
public class NP {
    private int EW;
    private int NP;
    private com.bytedance.sdk.openadsdk.core.model.EW Zd;
    private String bTk;
    private UtC lc;
    private int oA;
    private boolean oIF;

    public NP(int i, int i2, UtC utC, com.bytedance.sdk.openadsdk.core.model.EW ew) {
        this.EW = i;
        this.NP = i2;
        this.lc = utC;
        this.Zd = ew;
    }

    public com.bytedance.sdk.openadsdk.core.model.EW EW() {
        return this.Zd;
    }

    public boolean NP() {
        return this.oIF;
    }

    public int Zd() {
        return this.NP;
    }

    public int bTk() {
        return this.oA;
    }

    public int lc() {
        return this.EW;
    }

    public UtC oA() {
        return this.lc;
    }

    public String oIF() {
        return this.bTk;
    }

    public void EW(boolean z) {
        this.oIF = z;
    }

    public NP(int i, int i2, int i3, String str) {
        this.EW = i;
        this.NP = i2;
        this.oA = i3;
        this.bTk = str;
    }
}
