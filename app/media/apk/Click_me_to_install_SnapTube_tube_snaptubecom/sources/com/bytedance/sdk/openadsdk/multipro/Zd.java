package com.bytedance.sdk.openadsdk.multipro;

import com.bytedance.sdk.openadsdk.core.PS;
/* loaded from: classes.dex */
public class Zd {
    public static String EW = "com.bytedance.openadsdk";
    public static String NP = "content://" + EW + ".TTMultiProvider";

    static {
        EW();
    }

    public static void EW() {
        if (PS.EW() != null) {
            EW = PS.EW().getPackageName();
            NP = "content://" + EW + ".TTMultiProvider";
        }
    }
}
