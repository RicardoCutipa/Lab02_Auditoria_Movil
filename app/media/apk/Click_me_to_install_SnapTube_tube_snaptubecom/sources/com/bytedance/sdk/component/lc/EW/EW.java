package com.bytedance.sdk.component.lc.EW;

import android.os.SystemClock;
/* loaded from: classes.dex */
public class EW {
    long EW = SystemClock.elapsedRealtime();
    long NP;
    long Zd;
    long bTk;
    long dZO;
    long lc;
    long oA;
    long oIF;

    public long AJB() {
        return this.oIF;
    }

    public void EW() {
        this.lc = SystemClock.elapsedRealtime();
    }

    public void Jjt() {
        this.NP = SystemClock.elapsedRealtime();
    }

    public void NP() {
        this.Zd = SystemClock.elapsedRealtime();
    }

    public long Wd() {
        return this.NP;
    }

    public void YB() {
        this.oIF = SystemClock.elapsedRealtime();
    }

    public long Zd() {
        return this.EW;
    }

    public long bTk() {
        return this.bTk;
    }

    public long dZO() {
        return this.Zd;
    }

    public void dms() {
        this.dZO = SystemClock.elapsedRealtime();
    }

    public void lc() {
        this.oA = SystemClock.elapsedRealtime();
    }

    public void oA() {
        this.bTk = SystemClock.elapsedRealtime();
    }

    public long oIF() {
        return this.lc;
    }

    public long seu() {
        return this.oA;
    }

    public String toString() {
        return "RequestHttpTime{requestBuildTs=" + this.EW + ", asyncCallExecTs=" + this.NP + ", requestStartExecTs=" + this.lc + ", requestConnectStartTs=" + this.Zd + ", requestConnectFinishTs=" + this.oA + ", reqCallServerStartTs=" + this.oIF + ", reqCallServerFinishTs=" + this.dZO + '}';
    }

    public long ypP() {
        return this.dZO;
    }
}
