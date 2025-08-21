package com.bytedance.sdk.component.bTk.EW;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
/* loaded from: classes.dex */
public class NP {
    private static volatile List<Object> EW = new ArrayList();

    public static void EW(EW ew, Context context) {
        Zd.EW.EW(ew, context);
    }

    public static boolean NP() {
        if (dZO.oIF().PS() != null && dZO.oIF().bTk() != null) {
            return false;
        }
        return true;
    }

    public static void Zd() {
        Zd.EW.NP();
    }

    public static void bTk() {
        Zd.EW.lc();
    }

    public static void lc() {
        EW(false);
        Zd.EW.EW();
    }

    public static void oA() {
        Zd zd = Zd.EW;
    }

    public static void EW(boolean z) {
        Zd.EW.EW(z);
    }

    public static List<Object> EW() {
        return EW;
    }

    public static void EW(String str, boolean z) {
        Zd.EW.EW(str, z);
    }

    public static void EW(String str, List<String> list, boolean z, int i, String str2) {
        EW(str, list, z, null, i, str2);
    }

    public static void EW(String str, List<String> list, boolean z, Map<String, String> map, int i, String str2) {
        Zd.EW.EW(str, list, z, map, i, str2);
    }

    public static void EW(com.bytedance.sdk.component.bTk.EW.Zd.EW ew) {
        Zd.EW.EW(ew);
    }
}
