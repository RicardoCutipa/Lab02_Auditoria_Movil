package com.bytedance.adsdk.NP.bTk;
/* loaded from: classes.dex */
public class Zd {
    private float EW;
    private int NP;

    public void EW(float f) {
        float f2 = this.EW + f;
        this.EW = f2;
        int i = this.NP + 1;
        this.NP = i;
        if (i == Integer.MAX_VALUE) {
            this.EW = f2 / 2.0f;
            this.NP = i / 2;
        }
    }
}
