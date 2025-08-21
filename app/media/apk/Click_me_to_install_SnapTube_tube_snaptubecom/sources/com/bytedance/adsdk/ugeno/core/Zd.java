package com.bytedance.adsdk.ugeno.core;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
/* loaded from: classes.dex */
public class Zd {
    private static Map<String, NP> EW = new HashMap();

    public static void EW(List<NP> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        for (NP np : list) {
            if (np != null) {
                EW.put(np.EW(), np);
            }
        }
    }

    public static NP EW(String str) {
        return EW.get(str);
    }
}
