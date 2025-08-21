package com.bytedance.sdk.openadsdk.core.model;

import android.text.TextUtils;
/* loaded from: classes.dex */
public class Jjt {
    private String EW;
    private int NP;
    private double Zd;
    private String bTk;
    private int lc;
    private boolean oA;

    public String EW() {
        return this.EW;
    }

    public int NP() {
        return this.NP;
    }

    public double Zd() {
        return this.Zd;
    }

    public boolean bTk() {
        return this.oA;
    }

    public int lc() {
        return this.lc;
    }

    public boolean oA() {
        if (!TextUtils.isEmpty(this.EW) && this.NP > 0 && this.lc > 0) {
            return true;
        }
        return false;
    }

    public String oIF() {
        return this.bTk;
    }

    public void EW(String str) {
        this.EW = str;
    }

    public void NP(int i) {
        this.lc = i;
    }

    public void EW(int i) {
        this.NP = i;
    }

    public void NP(String str) {
        this.bTk = str;
    }

    public void EW(boolean z) {
        this.oA = z;
    }
}
