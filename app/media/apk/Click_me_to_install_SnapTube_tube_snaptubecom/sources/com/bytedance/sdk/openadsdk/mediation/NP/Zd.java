package com.bytedance.sdk.openadsdk.mediation.NP;

import android.text.TextUtils;
/* loaded from: classes.dex */
public class Zd {
    private int EW;
    private String NP;
    private String Zd;
    private String bTk;
    private String dZO;
    private String lc;
    private String oA;
    private int oIF;
    private String seu;

    public void EW(String str) {
        this.NP = str;
    }

    public void NP(String str) {
        this.lc = str;
    }

    public void Zd(String str) {
        this.bTk = str;
    }

    public void bTk(String str) {
        this.dZO = str;
    }

    public void lc(String str) {
        this.Zd = str;
    }

    public void oA(String str) {
        this.oA = str;
    }

    public void oIF(String str) {
        this.seu = str;
    }

    public String toString() {
        return "{mSdkNum='" + this.EW + "', mSlotId='" + this.Zd + "', mLevelTag='" + this.oA + "', mEcpm=" + this.bTk + ", mReqBiddingType=" + this.oIF + "', mRequestId=" + this.seu + '}';
    }

    public void EW(int i) {
        this.EW = i;
    }

    public String NP() {
        return TextUtils.isEmpty(this.lc) ? this.NP : this.lc;
    }

    public int Zd() {
        return this.oIF;
    }

    public String lc() {
        return this.bTk;
    }

    public String EW() {
        return this.Zd;
    }

    public void NP(int i) {
        this.oIF = i;
    }
}
