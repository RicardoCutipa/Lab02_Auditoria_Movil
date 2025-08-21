package com.bytedance.adsdk.NP.lc.EW;

import java.util.Arrays;
import java.util.List;
/* loaded from: classes.dex */
public class lc extends Wd<com.bytedance.adsdk.NP.lc.NP.Zd, com.bytedance.adsdk.NP.lc.NP.Zd> {
    public lc(List<com.bytedance.adsdk.NP.oIF.EW<com.bytedance.adsdk.NP.lc.NP.Zd>> list) {
        super(EW(list));
    }

    private static List<com.bytedance.adsdk.NP.oIF.EW<com.bytedance.adsdk.NP.lc.NP.Zd>> EW(List<com.bytedance.adsdk.NP.oIF.EW<com.bytedance.adsdk.NP.lc.NP.Zd>> list) {
        for (int i = 0; i < list.size(); i++) {
            list.set(i, EW(list.get(i)));
        }
        return list;
    }

    @Override // com.bytedance.adsdk.NP.lc.EW.Wd, com.bytedance.adsdk.NP.lc.EW.dms
    public /* bridge */ /* synthetic */ boolean NP() {
        return super.NP();
    }

    @Override // com.bytedance.adsdk.NP.lc.EW.Wd, com.bytedance.adsdk.NP.lc.EW.dms
    public /* bridge */ /* synthetic */ List lc() {
        return super.lc();
    }

    @Override // com.bytedance.adsdk.NP.lc.EW.Wd
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    private static com.bytedance.adsdk.NP.oIF.EW<com.bytedance.adsdk.NP.lc.NP.Zd> EW(com.bytedance.adsdk.NP.oIF.EW<com.bytedance.adsdk.NP.lc.NP.Zd> ew) {
        com.bytedance.adsdk.NP.lc.NP.Zd zd = ew.EW;
        com.bytedance.adsdk.NP.lc.NP.Zd zd2 = ew.NP;
        if (zd == null || zd2 == null || zd.EW().length == zd2.EW().length) {
            return ew;
        }
        float[] EW = EW(zd.EW(), zd2.EW());
        return ew.EW(zd.EW(EW), zd2.EW(EW));
    }

    public static float[] EW(float[] fArr, float[] fArr2) {
        int length = fArr.length + fArr2.length;
        float[] fArr3 = new float[length];
        System.arraycopy(fArr, 0, fArr3, 0, fArr.length);
        System.arraycopy(fArr2, 0, fArr3, fArr.length, fArr2.length);
        Arrays.sort(fArr3);
        float f = Float.NaN;
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            float f2 = fArr3[i2];
            if (f2 != f) {
                fArr3[i] = f2;
                i++;
                f = fArr3[i2];
            }
        }
        return Arrays.copyOfRange(fArr3, 0, i);
    }

    @Override // com.bytedance.adsdk.NP.lc.EW.dms
    public com.bytedance.adsdk.NP.EW.NP.EW<com.bytedance.adsdk.NP.lc.NP.Zd, com.bytedance.adsdk.NP.lc.NP.Zd> EW() {
        return new com.bytedance.adsdk.NP.EW.NP.oA(this.EW);
    }
}
