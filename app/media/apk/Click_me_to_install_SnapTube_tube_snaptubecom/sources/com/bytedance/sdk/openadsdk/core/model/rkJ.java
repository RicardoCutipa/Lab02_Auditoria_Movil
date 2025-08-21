package com.bytedance.sdk.openadsdk.core.model;

import com.bytedance.sdk.openadsdk.utils.xW;
/* loaded from: classes.dex */
public class rkJ {
    private long AJB;
    public boolean EW;
    public long NP;
    private int YB;
    private long bTk;
    private long dZO;
    private long oA;
    private long oIF;
    private long seu;
    private xW lc = xW.NP();
    private xW Zd = xW.NP();

    public void EW(xW xWVar, xW xWVar2, int i, xW xWVar3) {
        this.oA = xWVar.EW(this.lc);
        this.bTk = xWVar2.EW(xWVar);
        this.oIF = i;
        this.dZO = xWVar3.EW(xWVar2);
    }

    public void NP(xW xWVar) {
        this.Zd = xWVar;
        this.seu = xWVar.EW(this.lc);
    }

    public long Zd() {
        return this.oIF;
    }

    public long bTk() {
        return this.seu;
    }

    public int dZO() {
        return this.YB;
    }

    public long lc() {
        return this.bTk;
    }

    public long oA() {
        return this.dZO;
    }

    public long oIF() {
        return this.AJB;
    }

    public long NP() {
        return this.oA;
    }

    public void EW(xW xWVar) {
        this.lc = xWVar;
    }

    public xW EW() {
        return this.lc;
    }

    public void EW(long j) {
        this.AJB = j;
    }

    public void EW(int i) {
        this.YB = i;
    }
}
