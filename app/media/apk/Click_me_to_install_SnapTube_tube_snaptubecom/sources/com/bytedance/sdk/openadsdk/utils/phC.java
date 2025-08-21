package com.bytedance.sdk.openadsdk.utils;

import android.content.Context;
/* loaded from: classes2.dex */
public class phC {
    public static String EW(Context context) {
        int EW = com.bytedance.sdk.component.utils.rHn.EW(context, 0L);
        if (EW != 2) {
            if (EW != 3) {
                if (EW != 4) {
                    if (EW != 5) {
                        if (EW != 6) {
                            return "mobile";
                        }
                        return "5g";
                    }
                    return "4g";
                }
                return "wifi";
            }
            return "3g";
        }
        return "2g";
    }
}
