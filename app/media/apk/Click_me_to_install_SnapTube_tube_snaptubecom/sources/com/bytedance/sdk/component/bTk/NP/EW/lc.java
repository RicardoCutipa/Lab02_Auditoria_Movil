package com.bytedance.sdk.component.bTk.NP.EW;
/* loaded from: classes.dex */
public class lc {
    public static void EW(Object obj, String str) {
        if (obj == null) {
            EW(str);
        }
    }

    public static void EW(String str) {
        throw new IllegalArgumentException(str);
    }
}
