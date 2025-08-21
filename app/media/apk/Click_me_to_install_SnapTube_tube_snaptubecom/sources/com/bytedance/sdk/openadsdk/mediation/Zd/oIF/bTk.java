package com.bytedance.sdk.openadsdk.mediation.Zd.oIF;
/* loaded from: classes.dex */
public class bTk {
    private int EW;
    private int NP;
    private int Zd;
    private String bTk;
    private String dZO;
    private int lc;
    private int oA;
    private String oIF;
    private boolean seu;

    public int AJB() {
        return this.oA;
    }

    public int EW() {
        return this.NP;
    }

    public int NP() {
        return this.EW;
    }

    public String YB() {
        return this.bTk;
    }

    public boolean Zd() {
        return this.lc == 1;
    }

    public boolean bTk() {
        if (this.lc == 100) {
            return true;
        }
        return false;
    }

    public int dZO() {
        return this.lc;
    }

    public String dms() {
        return this.dZO;
    }

    public boolean lc() {
        return this.lc == 2;
    }

    public boolean oA() {
        return this.lc == 3;
    }

    public boolean oIF() {
        if (this.lc == 0) {
            return true;
        }
        return false;
    }

    public int seu() {
        return this.Zd;
    }

    public String ypP() {
        return this.oIF;
    }

    public bTk EW(int i) {
        this.NP = i;
        return this;
    }

    public bTk NP(int i) {
        this.EW = i;
        return this;
    }

    public bTk Zd(int i) {
        this.Zd = i;
        return this;
    }

    public bTk lc(String str) {
        this.dZO = str;
        return this;
    }

    public bTk oA(int i) {
        this.oA = i;
        return this;
    }

    public bTk EW(String str) {
        this.oIF = str;
        return this;
    }

    public bTk NP(String str) {
        this.bTk = str;
        return this;
    }

    public bTk lc(int i) {
        this.lc = i;
        return this;
    }

    public bTk EW(boolean z) {
        this.seu = z;
        return this;
    }
}
