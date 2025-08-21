package com.bytedance.sdk.component.bTk.NP.EW.EW.EW;

import com.bytedance.sdk.component.bTk.NP.EW.dZO;
/* loaded from: classes.dex */
public class oIF {
    public static String EW = "com.bytedance.openadsdk";
    public static String NP = "content://" + EW + ".TTMultiProvider";

    static {
        EW();
    }

    public static void EW() {
        if (dZO.oIF().bTk() != null) {
            EW = dZO.oIF().bTk().getPackageName();
            NP = "content://" + EW + ".TTMultiProvider";
        }
    }
}
