package com.bytedance.sdk.openadsdk.mediation.YB;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
/* loaded from: classes.dex */
public class Jjt {
    private static Map<Integer, Integer> EW = new ConcurrentHashMap();

    public static Integer EW(int i) {
        Integer num = EW.get(Integer.valueOf(i));
        if (num == null) {
            Integer valueOf = Integer.valueOf(i);
            EW.put(Integer.valueOf(i), valueOf);
            return valueOf;
        }
        return num;
    }
}
