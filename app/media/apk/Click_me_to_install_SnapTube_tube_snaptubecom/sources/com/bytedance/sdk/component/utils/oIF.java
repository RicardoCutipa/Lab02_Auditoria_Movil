package com.bytedance.sdk.component.utils;

import android.os.Handler;
import android.os.Looper;
/* loaded from: classes.dex */
public class oIF {
    private static volatile Handler EW;

    public static Handler EW() {
        return com.bytedance.sdk.component.dZO.EW.EW.EW().NP();
    }

    public static Handler NP() {
        if (EW == null) {
            synchronized (oIF.class) {
                try {
                    if (EW == null) {
                        EW = new Handler(Looper.getMainLooper());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return EW;
    }
}
