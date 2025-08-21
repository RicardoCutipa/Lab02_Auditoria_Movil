package com.bytedance.sdk.component.bTk.NP.EW;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class NP {
    private static volatile List<Object> EW = new ArrayList();

    public static void EW(EW ew, Context context) {
        Zd.EW.EW(ew, context);
        com.bytedance.sdk.component.bTk.NP.EW.lc.lc.EW("init end");
    }

    public static boolean NP() {
        if (dZO.oIF().Mw() != null && dZO.oIF().bTk() != null) {
            return false;
        }
        return true;
    }

    public static void Zd() {
        Zd.EW.NP();
    }

    public static void lc() {
        com.bytedance.sdk.component.bTk.NP.EW.lc.lc.EW("AppLogManager#start");
        EW(false);
        Zd.EW.EW();
    }

    public static void EW(boolean z) {
        Zd.EW.EW(z);
    }

    public static List<Object> EW() {
        return EW;
    }

    public static void EW(com.bytedance.sdk.component.bTk.NP.EW.Zd.EW ew) {
        Zd.EW.EW(ew);
    }
}
