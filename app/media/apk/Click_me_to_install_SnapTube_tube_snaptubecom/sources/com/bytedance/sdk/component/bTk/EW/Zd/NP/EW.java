package com.bytedance.sdk.component.bTk.EW.Zd.NP;
/* loaded from: classes.dex */
public class EW {
    private int EW;
    private int NP;

    public EW(int i, int i2, long j) {
        if (i2 >= i) {
            this.EW = i;
            this.NP = i2;
            return;
        }
        throw new IllegalStateException("atMostBatchSendCount should meet a condition (atMostBatchSendCount >= maxCacheCount)");
    }

    public static EW Zd() {
        return new EW(1, 100, -1L);
    }

    public static EW lc() {
        return new EW(1, 100, 172800000L);
    }

    public static EW oA() {
        return new EW(3, 100, 172800000L);
    }

    public int EW() {
        return this.EW;
    }

    public int NP() {
        return this.NP;
    }

    public void EW(int i) {
        this.EW = i;
    }

    public void NP(int i) {
        this.NP = i;
    }

    public static EW EW(int i, int i2, long j) {
        return new EW(i, i2, j);
    }
}
