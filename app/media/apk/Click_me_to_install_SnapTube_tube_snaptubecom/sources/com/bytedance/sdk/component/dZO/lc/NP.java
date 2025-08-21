package com.bytedance.sdk.component.dZO.lc;
/* loaded from: classes.dex */
public abstract class NP implements Comparable<NP>, Runnable {
    private int EW;
    private String NP;
    private long Zd;
    private long bTk;
    private Runnable lc;
    private long oA;

    public NP(String str) {
        this.EW = 5;
        this.NP = str;
    }

    public void EW(int i) {
        this.EW = i;
    }

    public String NP() {
        return this.NP;
    }

    public long Zd() {
        return this.oA;
    }

    public long bTk() {
        return this.oA - this.Zd;
    }

    public Runnable dZO() {
        return this.lc;
    }

    public long lc() {
        return this.Zd;
    }

    public long oA() {
        return this.bTk;
    }

    public long oIF() {
        return this.bTk - this.oA;
    }

    public int EW() {
        return this.EW;
    }

    public void NP(long j) {
        this.oA = j;
    }

    public void lc(long j) {
        this.bTk = j;
    }

    @Override // java.lang.Comparable
    /* renamed from: EW */
    public int compareTo(NP np) {
        if (EW() < np.EW()) {
            return 1;
        }
        return EW() >= np.EW() ? -1 : 0;
    }

    public NP(int i, String str) {
        this.EW = i;
        this.NP = str;
    }

    public void EW(long j) {
        this.Zd = j;
    }

    public NP(String str, Runnable runnable) {
        this.EW = 5;
        this.NP = str;
        this.lc = runnable;
    }
}
