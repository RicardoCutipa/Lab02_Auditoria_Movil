package com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.NP.EW;

import android.text.TextUtils;
/* loaded from: classes.dex */
public class EW {
    private final String EW;
    private final String NP;
    private final String Zd;
    private final String lc;
    private final String oA;

    public EW() {
        this.lc = "";
        this.EW = "";
        this.NP = "";
        this.Zd = "";
        this.oA = "";
    }

    public String EW() {
        return this.lc;
    }

    public String NP() {
        return this.Zd;
    }

    public boolean lc() {
        return TextUtils.equals(this.oA, "1");
    }

    public String toString() {
        return "GMCustomInitConfig{mAppId='" + this.EW + "', mAppKey='" + this.NP + "', mADNName='" + this.lc + "', mAdnInitClassName='" + this.Zd + "'}";
    }

    public EW(String str, String str2, String str3, String str4, String str5) {
        this.lc = str;
        this.EW = str2;
        this.NP = str3;
        this.Zd = str4;
        this.oA = str5;
    }
}
