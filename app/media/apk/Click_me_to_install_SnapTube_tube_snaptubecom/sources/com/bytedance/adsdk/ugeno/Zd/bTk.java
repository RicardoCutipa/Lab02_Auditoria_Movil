package com.bytedance.adsdk.ugeno.Zd;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
/* loaded from: classes.dex */
public class bTk {
    private static Map<String, lc> EW = new HashMap();

    public static void EW(List<lc> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        for (lc lcVar : list) {
            if (lcVar != null) {
                EW.put(lcVar.EW(), lcVar);
            }
        }
    }

    public static lc EW(String str) {
        return EW.get(str);
    }
}
