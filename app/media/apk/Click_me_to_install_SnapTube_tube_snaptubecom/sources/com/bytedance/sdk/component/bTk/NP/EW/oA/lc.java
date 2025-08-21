package com.bytedance.sdk.component.bTk.NP.EW.oA;

import java.util.UUID;
/* loaded from: classes.dex */
public abstract class lc implements Comparable<lc>, Runnable {
    private int EW = 5;
    private String NP = UUID.randomUUID().toString() + "-" + String.valueOf(System.nanoTime());
    private String lc;

    public lc(String str) {
        this.lc = str;
    }

    public int EW() {
        return this.EW;
    }

    @Override // java.lang.Comparable
    /* renamed from: EW */
    public int compareTo(lc lcVar) {
        if (EW() < lcVar.EW()) {
            return 1;
        }
        return EW() >= lcVar.EW() ? -1 : 0;
    }
}
