package com.bytedance.sdk.openadsdk.mediation.Zd.bTk;
/* loaded from: classes.dex */
public class oA {
    private int EW;
    private long NP;
    private long Zd;
    private String lc;
    private int oA;

    public void EW(oA oAVar) {
        this.EW = oAVar.EW();
        this.NP = oAVar.NP();
        this.lc = oAVar.lc();
        this.Zd = oAVar.Zd();
        this.oA = oAVar.oA();
    }

    public long NP() {
        return this.NP;
    }

    public long Zd() {
        return this.Zd;
    }

    public String lc() {
        return this.lc;
    }

    public int oA() {
        return this.oA;
    }

    public void NP(long j) {
        this.Zd = j;
    }

    public void NP(int i) {
        this.oA = i;
    }

    public int EW() {
        return this.EW;
    }

    public void EW(int i) {
        this.EW = i;
    }

    public void EW(long j) {
        this.NP = j;
    }

    public void EW(String str) {
        this.lc = str;
    }
}
