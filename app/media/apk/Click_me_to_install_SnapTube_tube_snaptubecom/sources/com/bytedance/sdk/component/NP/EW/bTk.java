package com.bytedance.sdk.component.NP.EW;
/* loaded from: classes.dex */
public final class bTk {
    private final String[] EW;

    public bTk(String[] strArr) {
        this.EW = strArr;
    }

    public int EW() {
        return this.EW.length / 2;
    }

    public String NP(int i) {
        return this.EW[(i * 2) + 1];
    }

    public String EW(int i) {
        return this.EW[i * 2];
    }
}
