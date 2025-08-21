package com.bytedance.sdk.component.bTk.EW.oA;

import java.util.UUID;
/* loaded from: classes.dex */
public abstract class oA implements Comparable<oA>, Runnable {
    private int EW = 5;
    private String NP = UUID.randomUUID().toString() + "-" + String.valueOf(System.nanoTime());
    private String lc;

    public oA(String str) {
        this.lc = str;
    }

    public void EW(int i) {
        this.EW = i;
    }

    public int EW() {
        return this.EW;
    }

    @Override // java.lang.Comparable
    /* renamed from: EW */
    public int compareTo(oA oAVar) {
        if (EW() < oAVar.EW()) {
            return 1;
        }
        return EW() >= oAVar.EW() ? -1 : 0;
    }
}
