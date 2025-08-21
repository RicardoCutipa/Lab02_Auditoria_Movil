package com.bytedance.adsdk.NP.lc.NP;

import java.util.Arrays;
/* loaded from: classes.dex */
public class Zd {
    private final float[] EW;
    private final int[] NP;

    public Zd(float[] fArr, int[] iArr) {
        this.EW = fArr;
        this.NP = iArr;
    }

    public float[] EW() {
        return this.EW;
    }

    public int[] NP() {
        return this.NP;
    }

    public int lc() {
        return this.NP.length;
    }

    public void EW(Zd zd, Zd zd2, float f) {
        if (zd.NP.length == zd2.NP.length) {
            for (int i = 0; i < zd.NP.length; i++) {
                this.EW[i] = com.bytedance.adsdk.NP.bTk.oA.EW(zd.EW[i], zd2.EW[i], f);
                this.NP[i] = com.bytedance.adsdk.NP.bTk.NP.EW(f, zd.NP[i], zd2.NP[i]);
            }
            return;
        }
        throw new IllegalArgumentException("Cannot interpolate between gradients. Lengths vary (" + zd.NP.length + " vs " + zd2.NP.length + ")");
    }

    public Zd EW(float[] fArr) {
        int[] iArr = new int[fArr.length];
        for (int i = 0; i < fArr.length; i++) {
            iArr[i] = EW(fArr[i]);
        }
        return new Zd(fArr, iArr);
    }

    private int EW(float f) {
        int binarySearch = Arrays.binarySearch(this.EW, f);
        if (binarySearch >= 0) {
            return this.NP[binarySearch];
        }
        int i = -(binarySearch + 1);
        if (i == 0) {
            return this.NP[0];
        }
        int[] iArr = this.NP;
        if (i == iArr.length - 1) {
            return iArr[iArr.length - 1];
        }
        float[] fArr = this.EW;
        int i2 = i - 1;
        float f2 = fArr[i2];
        return com.bytedance.adsdk.NP.bTk.NP.EW((f - f2) / (fArr[i] - f2), iArr[i2], iArr[i]);
    }
}
