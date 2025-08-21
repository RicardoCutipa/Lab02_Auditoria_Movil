package com.bytedance.adsdk.NP.oIF;

import com.snaptube.ads.mraid.SnapAdConstants;
/* loaded from: classes.dex */
public class lc {
    private float EW;
    private float NP;

    public lc(float f, float f2) {
        this.EW = f;
        this.NP = f2;
    }

    public float EW() {
        return this.EW;
    }

    public float NP() {
        return this.NP;
    }

    public String toString() {
        return EW() + SnapAdConstants.KEY_X + NP();
    }

    public void EW(float f, float f2) {
        this.EW = f;
        this.NP = f2;
    }

    public boolean NP(float f, float f2) {
        return this.EW == f && this.NP == f2;
    }

    public lc() {
        this(1.0f, 1.0f);
    }
}
