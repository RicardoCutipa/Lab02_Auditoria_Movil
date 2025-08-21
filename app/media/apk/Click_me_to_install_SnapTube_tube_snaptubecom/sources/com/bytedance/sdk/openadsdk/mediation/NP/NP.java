package com.bytedance.sdk.openadsdk.mediation.NP;
/* loaded from: classes.dex */
public class NP {
    private String EW;
    private String NP;
    private String Zd;
    private String bTk;
    private String lc;
    private int oA;

    public NP EW(String str) {
        this.Zd = str;
        return this;
    }

    public NP NP(String str) {
        this.EW = str;
        return this;
    }

    public NP Zd(String str) {
        this.lc = str;
        return this;
    }

    public NP lc(String str) {
        this.NP = str;
        return this;
    }

    public NP oA(String str) {
        this.bTk = str;
        return this;
    }

    public String toString() {
        return "{mediationRit='" + this.EW + "', adnName='" + this.NP + "', customAdnName='" + this.lc + "', adType='" + this.Zd + "', errCode=" + this.oA + ", errMsg=" + this.bTk + '}';
    }

    public NP EW(int i) {
        this.oA = i;
        return this;
    }
}
