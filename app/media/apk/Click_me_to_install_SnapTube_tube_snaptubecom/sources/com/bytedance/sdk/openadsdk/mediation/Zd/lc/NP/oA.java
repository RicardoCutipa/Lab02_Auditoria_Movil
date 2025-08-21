package com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP;

import com.bytedance.sdk.openadsdk.mediation.Zd.oIF.bTk;
/* loaded from: classes.dex */
public class oA implements Comparable<oA> {
    public com.bytedance.sdk.openadsdk.mediation.lc.lc EW;
    public bTk NP;
    private boolean Zd = false;
    private long lc;
    private com.bytedance.sdk.openadsdk.mediation.NP.lc oA;

    public oA(com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar, bTk btk, long j, com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar2) {
        this.EW = lcVar;
        this.NP = btk;
        this.lc = j;
        this.oA = lcVar2;
    }

    @Override // java.lang.Comparable
    /* renamed from: EW */
    public int compareTo(oA oAVar) {
        return this.EW.compareTo(oAVar.EW);
    }

    public boolean NP() {
        return this.Zd;
    }

    public com.bytedance.sdk.openadsdk.mediation.NP.lc lc() {
        return this.oA;
    }

    public long EW() {
        return this.lc;
    }

    public void EW(boolean z) {
        this.Zd = z;
    }
}
