package com.bytedance.sdk.openadsdk.mediation.dZO.NP;
/* loaded from: classes.dex */
public class NP {
    public static volatile EW EW;
    public static int NP;

    public static void EW() {
        if (EW == null) {
            synchronized (NP.class) {
                try {
                    if (EW == null) {
                        if (com.bytedance.sdk.openadsdk.mediation.oA.EW.EW().NP().Wd()) {
                            EW = new lc();
                        } else {
                            EW = new Zd();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static void NP() {
        if (EW == null) {
            EW();
        }
        EW.EW();
    }

    public static void EW(int i, int i2) {
        NP = i;
        if (EW == null) {
            EW();
        }
        EW.EW(i, i2);
    }

    public static void EW(com.bytedance.sdk.openadsdk.mediation.oA.EW.Zd zd) {
        if (EW == null) {
            EW();
        }
        EW.EW(zd);
    }
}
