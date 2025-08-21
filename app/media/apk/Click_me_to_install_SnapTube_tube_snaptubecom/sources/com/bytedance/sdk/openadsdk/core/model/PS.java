package com.bytedance.sdk.openadsdk.core.model;
/* loaded from: classes.dex */
public class PS {
    private long EW = 10000;
    private long NP = 10000;
    private long lc = 10;
    private long Zd = 20;
    private String oA = "";

    public long EW() {
        return this.EW;
    }

    public long NP() {
        return this.NP;
    }

    public long Zd() {
        return this.Zd;
    }

    public long lc() {
        return this.lc;
    }

    public String oA() {
        return this.oA;
    }

    public void EW(long j) {
        if (j <= 0) {
            this.EW = 10L;
        } else {
            this.EW = j;
        }
    }

    public void NP(long j) {
        if (j < 0) {
            this.NP = 20L;
        } else {
            this.NP = j;
        }
    }

    public void Zd(long j) {
        if (j < 0) {
            this.Zd = 20L;
        } else {
            this.Zd = j;
        }
    }

    public void lc(long j) {
        if (j <= 0) {
            this.lc = 10L;
        } else {
            this.lc = j;
        }
    }

    public void EW(String str) {
        this.oA = str;
    }
}
